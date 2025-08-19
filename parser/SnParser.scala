package com.xlrit.gears.generator
package parser

import scala.util.parsing.input.Position

import fastparse._

import com.xlrit.gears.generator.Tags
import com.xlrit.gears.generator.sn._
import com.xlrit.gears.generator.util.IdGenerator

class SnParser extends SpecParser with Helpers with ProblemLogging {
  import JavaWhitespace._

  import Helpers._
  import SnParser._

  private implicit val pc: ProblemContext = new ProblemContext {
    override def description: String = "parser"
  }

  private var currentSource: Source = Source.none
  private val idGenerator = IdGenerator()

  // === Spec === //

  def parseSpec(source: Source): R[Spec] = {
    doParse(spec(_), source) match {
      case Parsed.Success(value, index) =>
        value
      case failure: Parsed.Failure =>
        error(failure.msg, Location(source, failure.index))
    }
  }

  def doParse[T](parser: P[_] => P[T], source: Source): Parsed[T] = {
    try {
      currentSource = source

      import JavaWhitespace._
      def parseIt[_: P]: P[T] = Start ~ parser(P.current) ~ End
      parse(source.contentAsString, parseIt(_), verboseFailures = true)
    }
    finally {
      currentSource = Source.none
    }
  }

  def spec[_: P]: P[Spec] = P( processResultSpec | reusableDefinitionsSpec )

  // === Process definition spec === //

  def processResultSpec[_: P]: P[ProcessSpec] = tagged(
    P( processResultDefinition ~ reusableDefinition.rep ) ^^
      { case (processDef, reusables) => ProcessSpec(currentSource, processDef, reusables.toList) }
  )

  def processResultDefinition[_: P]: P[ProcessDefinition] = tagged(
    P( kw("process") ~/ simpleText ~ processDetail.rep ~ processGoal ) ^^
      { case (name, details, goal) => makeProcessDefinition(name, goal, details.toList) }
  )

  def processDetail[_: P] = P(
    kw("with key")     ~/ namePath   ^^ ProcessDetailKey     |
    kw("with subject") ~/ expression ^^ ProcessDetailSubject |
    kw("startable by") ~/ name       ^^ ProcessDetailStarter |
    customTrait                      ^^ ProcessDetailTrait   |
    description                      ^^ ProcessDetailDescription
  )

  def processGoal[_: P]: P[ProcessResult] = tagged(
    P( kw("results in") ~/ ":" ~ expression ~ optWithClause) ^^
      { case (expr, defs) => ProcessResult(expr, defs) }
  )

  // === Reusable definition spec  === //

  def reusableDefinitionsSpec[_: P]: P[ReusableSpec] = tagged(
    P( kw("reusable definitions") ~/ reusableDefinition.rep ) ^^
      { defs => ReusableSpec(currentSource, defs.toList) }
  )

  // === Reusable definition === //

  def reusableDefinition[_: P]: P[ReusableDefinition] =
    P( sentenceDefinition | entityDefinition )

  // === Sentence definition and (def/ref) name === //

  def sentenceDefinition[_: P]: P[SentenceDefinition] = tagged(
    P( sentenceDefParts ~/ description.? ~ "=" ~/ expression ~ optWithClause ) ^^
      { case (parts, descr, expr, subDefs) => SentenceDefinition(parts, descr, expr, subDefs) }
  )

  // TODO with clause can only contain _inner_SentenceDefinition (i.e. sentence defs may only be nested 2 levels deep)
  def optWithClause[_: P]: P[List[SentenceDefinition]] =
    P( (withColon ~/ sentenceDefinition.rep).? ) ^^ optToList

  def withColon[_: P]: P[Unit] =
    P( kw("with") ~ ":" )

  // === Entity definition === //

  def entityDefinition[_: P]: P[EntityDefinition] = tagged(P(
    (name ~ kw("in") ~/ name ~ description.? ~ customTrait.rep ~ "=" ~ attributeDefinitions ~ optEntityConstraints) ^^ {
      case (entityName, collectionName, description, traits, attrs, constraints) => EntityDefinition(entityName, collectionName, description, traits.toList, attrs, constraints)
    }
  ))

  def attributeDefinitions[_: P]: P[List[AttributeDefinition]] = P(
    attributeDefinition.rep
  ) ^^ seqToList

  def attributeDefinition[_: P]: P[AttributeDefinition] = tagged(P(
    (name ~ ":" ~ typeRef ~ attributeTrait.rep) ^^ {
      case (name, typeRef, traits) => makeAttributeDefinition(name, typeRef, traits.toList)
    }
  ))

  def attributeTrait[_: P]: P[AttributeTrait] = P(
    kw("optional" , OptionalTrait)                           |
    kw("displayed", DisplayedTrait)                          |
    kw("unique",    CustomTrait("unique"))                   |
    kw("multiline", CustomTrait("multiline"))                |
    kw("action",    CustomTrait("action"))                   |
    kw("labeled") ~/ simpleText          ^^ LabelTrait       |
    description                          ^^ DescriptionTrait |
    kw("opposite of") ~/ name            ^^ OppositeOfTrait  |
    kw("autovalue")   ~/ basicExpression ^^ AutoValueTrait   |
    "="               ~/ basicExpression ^^ CalculatedTrait  |
    customTrait                          ^^ CustomTrait
  )

  def optEntityConstraints[_: P]: P[List[EntityConstraint]] = P(
    (withColon ~ entityConstraint.rep(1)).? ^^ optToList
  )

  def entityConstraint[_: P]: P[EntityConstraint] = tagged(P(
    basicExpression ~ kw("otherwise") ~/ simpleText ^^ {
      case (predicate, message) => EntityConstraint(predicate, message)
    }
  ))

  // === Type reference === //

  def typeRef[_: P]: P[TypeRef] = tagged {
    typeRepr ^^ { tr => TypeRef(tr) }
  }

  def typeRepr[_: P]: P[TypeRepr] = {
    P( kw("multiple").!.rep ~ singleTypeRepr ) ^^ {
      case (ms, tr) => ms.foldLeft(tr) { (a, _) => MultipleTypeRepr(a) }
    }
  }

  def singleTypeRepr[_: P]: P[TypeRepr] = P(
    basicType |
    name           ^^ { name => EntityTypeRepr(name) } |
    listExpression ^^ { values => makeEnumTypeRepr(values) } // TODO or require list of literal? currently allows for any expression inside the list.
  )

  def basicType[_: P]: P[TypeRepr] = P(
    kw("text") ~ "(" ~ integer ~ ")" ^^ { n => TextType(Some(n.toInt)) } |
    kw("text")     ^^^ { TextType(None) } |
    kw("number") ~ "(" ~ integer ~ "," ~ integer ~ ")" ^^ { case (n, m) => makeDecimalTypeRepr(n.toInt, m.toInt) } |
    kw("number") ~ "(" ~ integer ~ ")" ^^ { n => makeIntegerTypeRepr(n.toInt) } |
    kw("number")   ^^^ { IntegerType(None) } |
    kw("boolean")  ^^^ { BooleanType }       |
    kw("datetime") ^^^ { DateTimeType }      |
    kw("date")     ^^^ { DateType }          |
    kw("time")     ^^^ { TimeType }          |
    kw("period")   ^^^ { PeriodType }        |
    kw("file")     ^^^ { FileType }          |
    kw("tuple")    ^^^ { AnyTupleType }
  )

  def customTraits[_: P]: P[Seq[String]] = P(
    customTrait.rep
  )

  def customTrait[_: P]: P[String] = P(
    "#" ~~/ name
  )

  // === Expressions === //

  def expression[_: P]: P[Expression]               = P( otherwiseExpression )
  def otherwiseExpression[_: P]: P[Expression]      = binOpLeft(otherwiseOperator, basicExpression)
  def basicExpression[_: P]: P[Expression]          = P( orExpression )
  def orExpression[_: P]: P[Expression]             = P( binOpLeft(orOperator, andExpression) )
  def andExpression[_: P]: P[Expression]            = P( binOpLeft(andOperator, memberExpression) )
  def memberExpression[_: P]: P[Expression]         = P( binOpLeft(memberOperator, relationalExpression) )
  def relationalExpression[_: P]: P[Expression]     = P( binOpLeft(relationalOperator, equalityExpression) )
  def equalityExpression[_: P]: P[Expression]       = P( binOpLeft(equalityOperator, additiveExpression) )
  def additiveExpression[_: P]: P[Expression]       = P( binOpLeft(additiveOperator, multiplicativeExpression) )
  def multiplicativeExpression[_: P]: P[Expression] = P( binOpLeft(multiplicativeOperator, powerExpression) )
  def powerExpression[_: P]: P[Expression] =          P( binOpLeft(powerOperator, prefixExpression) )

  def prefixExpression[_: P]:  P[Expression]        = P( unaryOpPrefix(prefixOperator, existsExpression) )        //  9. prefix:  -, not
  def existsExpression[_: P]:  P[Expression]        = P( unaryOpPostfix(existsOperator, resultSuffixExpression) ) // 10. postfix: exists, does not exist
  def resultSuffixExpression[_: P]: P[Expression]   = P( postfixExpr(resultSuffix, theExpression) )               // 11. postfix: is/are updated/deleted

  // 12: prefix: the only/first/last
  def theExpression[_: P]: P[Expression] = P(
    tagged(theKind ~/ momentExpression ~ ("otherwise" ~ expression).? ^^ {
      case (k, e, oo) => TheExpression(k, e, oo)(_)
    }) |
    momentExpression
  )

  def momentExpression[_: P]: P[Expression] = P( unaryOpPrefix(momentOperator, suffixExpression) )           // 13. prefix: old/current
  def suffixExpression[_: P]: P[Expression] = P( postfixExpr(attributeOrUpdatedSuffix | filterSuffix | sortedSuffix, primaryExpression) ) // 14. postfix: .attribute, [ filter ], sorted by ..

  def primaryExpression[_: P]: P[Expression] = P(
    parenExpression   |
    literal           |
    stringExpression  |
    errorExpression   |
    sentenceReference |
    listExpression    |
    tupleExpression   |
    inputExpression   |
    ifExpression      |
    forEachExpression |
    forTheExpression  |
    forExpression     |
    createdResult     |
    subprocess         |
    identifierOrFunctionExpression
  )

  def parenExpression[_: P]: P[Expression] = tagged(
    P( "(" ~/ expression ~ ")" ) ^^ { e => Parens(e) }
  )

  def sentenceReference[_: P]: P[SentenceRef] = tagged(P(
    sentenceRefParts ^^ { makeSentenceRef }
  ))

  def stringExpression[_: P]: P[StringExpression] = tagged(P(
    stringParts ^^ { parts => StringExpression(parts) }
  ))

  def errorExpression[_: P]: P[Expression] = tagged(P(
    kw("error") ~/ stringExpression.? ^^ {
      msgOpt => makeErrorExpression(msgOpt)
    }
  ))

  def identifierOrFunctionExpression[_: P]: P[Expression] = tagged(P(
    name ~ ( "(" ~/ expression.rep(sep=","./) ~ ")" ).? ^^ {
      case (n, None)       => SymbolRef(n)
      case (n, Some(args)) => FunctionExpression(n, args.toList, None)
    }
  ))

  def listExpression[_: P]: P[ListExpression] = tagged(
    P( "[" ~/ expression.rep(sep = ",") ~ "]" ) ^^
      { elems => ListExpression(elems.toList) }
  )

  def tupleExpression[_: P]: P[TupleExpression] = tagged(
    P( "{" ~ keyValuePair.rep(sep = ",") ~ ",".? ~ "}" ) ^^
      { pairs => TupleExpression(pairs.toList) }
  )

  def keyValuePair[_: P]: P[(Option[String],Expression)] = P(
    (attributeName ~ ":").? ~ expression
  )

  def inputExpression[_: P]: P[Expression] = tagged(
    P( kw("optional").!.? ~ kw("input") ~/ kw("from") ~ basicExpression ~ inputClause.rep ) ^^ {
      case (k, e, clauses) => makeInputExpression(k.isDefined, e, clauses.toList)
    }
  )

  def inputClause[_: P]: P[InputClause] = P(
    kw("labeled")     ~ simpleText      ^^ { s => LabelInputClause(s)             } |
    kw("based on")    ~ basicExpression ^^ { e => BasedOnInputClause(e)           } |
    kw("chosen from") ~ basicExpression ^^ { e => ChosenFromInputClause(e, false) } |
    kw("default")     ~ basicExpression ^^ { e => DefaultInputClause(e, false)    } |
    kw("of type")     ~ typeRef         ^^ { t => OfTypeInputClause(t)            } |
    "#" ~~/ name                        ^^ { n => WithTraitInputClause(n)         }
  )

  def ifExpression[_: P]: P[Expression] = tagged(P(
    kw("if") ~/ expression ~ kwi("then") ~/ expression >> { case (cond, kwTh, trueExpr) =>
      sloc(kwi("else"), kwTh) ~/ expression ^^ {
        case (_, falseExpr) => IfExpression(cond, trueExpr, Some(falseExpr))(_)
      } |
      Pass(IfExpression(cond, trueExpr, None)(_))
    }
  ))

  def forEachExpression[_: P]: P[Expression] = tagged(P(
    kw("for") ~ kw("each") ~/ identifier ~ kw("in") ~ expression ~ kw("applies").!.? ~ ":" ~ expression ^^ {
      case (e, c, a, o) => ForEachExpression(e, c, a.isDefined, o)
    }
  ))

  def subprocess[_: P]: P[Expression] = tagged(P(
    kw("process") ~/ simpleText.? ~ (kw("with") ~ expression.rep(min = 1, sep = ",")).? ~ kw("results") ~ kw("in") ~ ":" ~ expression ^^ {
      case (name, Some(exprs), operand) => SubprocessResult(name, exprs.toList, operand)
      case (name, None       , operand) => SubprocessResult(name, Nil, operand)
    }
  ))

  def forTheExpression[_: P]: P[Expression] = tagged(P(
    kw("for") ~ theKind ~/ identifier ~ kw("in") ~ expression ~ kw("applies").!.? ~ ":" ~ expression ^^ {
      case (k, e, c, a, o) => ForTheExpression(k, e, c, a.isDefined, o)
    }
  ))

  def forExpression[_: P]: P[Expression] = tagged(P(
    (kw("for") | kw("with")) ~/ forAssignmentClause.rep(min = 1, sep = ",") ~ kw("applies").!.? ~ ":" ~ expression ^^ {
      case (clauses, applies, operand) => ForExpression(clauses.toList, applies.isDefined, operand)
    }
  ))

  def forAssignmentClause[_: P]: P[ForClause] = P(
    identifier ~ "=" ~ expression ^^ { case (a, b) => ForClause(a, b) }
  )

  def theKind[_: P]: P[TheKind] = P(
    kw("the only",  TheKind.Only)  |
    kw("the first", TheKind.First) |
    kw("the last",  TheKind.Last)
  )

  def identifier[_: P]: P[SymbolRef] = tagged(
    P( name ) ^^ { n => SymbolRef(n) }
  )

  // === Operators === //

  import Operator._

  // binary
  def otherwiseOperator[_: P]:      P[TaggedOperator] = P( OTHERWISE )
  def orOperator[_: P]:             P[TaggedOperator] = P( OR )
  def andOperator[_: P]:            P[TaggedOperator] = P( AND )
  def memberOperator[_: P]:         P[TaggedOperator] = P( op(IN) | CONTAINS | INTERSECTS )
  def relationalOperator[_: P]:     P[TaggedOperator] = P( op(LT) | LE | GT | GE )
  def equalityOperator[_: P]:       P[TaggedOperator] = P( op(EQEQ) | NEQ | LIKE )
  def additiveOperator[_:P]:        P[TaggedOperator] = P( op(PLUS) | MINUS )
  def multiplicativeOperator[_:P]:  P[TaggedOperator] = P( op(MULT) | DIV | MOD | EDIV )
  def powerOperator[_: P]:          P[TaggedOperator] = P( POW )

  // unary
  def prefixOperator[_: P]:         P[TaggedOperator] = P( op(MINUS) | NOT )
  def existsOperator[_: P]:         P[TaggedOperator] = P( op(EXISTS) | NEXISTS )
  def momentOperator[_: P]:         P[TaggedOperator] = P( op(OLD) | CURRENT | PUBLISHED )

  // Suffixes

  def attributeOrUpdatedSuffix[_: P]: P[Affix] = P(
    "." ~/ attributeName ~ ("=" ~ expression).? ^^ {
      case (name, None) =>
        origin => left => AttributeExpression(left, name)(origin)
      case (name, Some(value)) =>
        origin => left => UpdatedResult(left, name, value)(origin)
    }
  )

  def filterSuffix[_: P]: P[Affix] = P(
    "[" ~/ (name ~ ":").? ~ expression ~ "]" ^^ {
      case (nameOpt, filter) => origin => left => FilterExpression(left, nameOpt, filter)(origin)
    }
  )

  def sortedSuffix[_: P]: P[Affix] = P(
    kw("sorted by") ~/ sortClause.rep(sep=",", min=1) ^^ {
      clauses => origin => left => SortedExpression(left, None, clauses.toList)(origin)
    }
  )

  def sortClause[_: P]: P[SortClause] = P(
    expression ~ (kw("ascending", SortDirection.Ascending) | kw("descending", SortDirection.Descending)).? ^^ {
      case (e, d) => SortClause(e, d.getOrElse(SortDirection.Ascending))
    }
  )

  def resultSuffix[_: P]: P[Affix] = P(
    deletedSuffix
  )

  def deletedSuffix[_: P]: P[Affix] = P(
    (kw("is deleted", DeletedKind.Is) | kw("are deleted", DeletedKind.Are)) ~/ optFromClause ^^ {
      case (kind, fromPath) => origin => left => DeletedResult(kind,  left, fromPath)(origin)
    }
  )
  def optFromClause[_: P]: P[List[String]] = P(
    (kw("from") ~ namePath).? ^^ {
      _.getOrElse(Nil)
    }
  )

  // === Results === //

  // TODO support createResults without "with:"
  def createdResult[_: P]: P[ResultExpr] = P(
    singleCreatedResult | multipleCreatedOrUpdatedResult
  )

  def singleCreatedResult[_: P]: P[ResultExpr] = tagged(P(
    kw("one") ~/ identifier ~ kw("in") ~ expression ~ kw("is created") ~ withColon ~ attributeAssignment.rep(1) ^^ {
      case (element, collection, assignments) => makeCreatedOneResult(element, collection, assignments.toList)(_)
    }
  ))

  def multipleCreatedOrUpdatedResult[_: P]: P[ResultExpr] = tagged(P(
    kw("multiple") ~/ identifier ~ kw("in") ~ expression ~ (kw("are created") | kw("are updated")).! ~/ withColon ~ customTraits ~ attributeAssignment.rep(1) ^^ {
      case (element, collection, "are created", traits, assigns) => makeCreatedMultipleResult(element, collection, assigns.toList, traits.toList)(_)
      case (element, collection, "are updated", traits, assigns) => makeUpdatedCollectionResult(element, collection, assigns.toList, traits.toList)(_)
    }
  ))

  private def attributeAssignment[_: P]: P[AttributeAssignment] = tagged(P(
    attributeName ~/ kw("=") ~ expression ^^ {
      case (n, v) => AttributeAssignment(n, v)
    }
  ))

  // === String and sentence name parts === //

  def stringParts[_: P]: P[List[StringPart]] = {
    //import NoWhitespace._
    P( "''" ) ^^^ List(StringTextPart("")) |
    P( "'" ~~ (stringTextPart | stringPlaceholderPart).repX ~~ "'" ) ^^ (_.toList)
  }

  private def stringTextPart[_: P]: P[StringPart] = {
    //import NoWhitespace._

    def stringTextChars: P[String] = CharsWhile(isStringTextChar).!
    def escapeSeq: P[String] = "\\" ~~ AnyChar.!

    (stringTextChars | escapeSeq).repX(1) ^^ makeStringTextPart
  }
  private def stringPlaceholderPart[_: P]: P[StringPart] = "{" ~ expression ~ "}" ^^ StringPlaceholderPart
  private def isStringTextChar(c: Char) = c != '\\' &&  c != '\'' && c != '{'

  def sentenceDefParts[_: P]: P[List[SentenceNamePart]] = {
    //import NoWhitespace._
    P( "\"" ~~ (sentenceNameFormalParamPart | sentenceNameTextPart).repX ~~ "\"" ) ^^ (_.toList)
  }

  def sentenceRefParts[_: P]: P[List[SentenceNamePart]] = {
    //import NoWhitespace._
    P("\"" ~~ (sentenceNameActualParamPart | sentenceNameTextPart).repX ~~ "\"") ^^ (_.toList)
  }

  private def sentenceNameTextPart[_: P]: P[SentenceNamePart] = sentenceNameChars ^^ SentenceNameTextPart
  private def sentenceNameFormalParamPart[_: P]: P[SentenceNamePart] = "{" ~ name ~ "}" ^^ SentenceNameFormalParamPart
  private def sentenceNameActualParamPart[_: P]: P[SentenceNamePart] = "{" ~ expression ~ "}" ^^ SentenceNameActualParamPart
  private def sentenceNameChars[_: P]: P[String] = CharsWhile(isSentenceNameChar).!
  private def isSentenceNameChar(c: Char) = c != '"' && c != '{'

  // === Literals === //

  def literal[_: P]: P[Literal] = P(
    emptyLiteral     |
    undefinedLiteral |
    booleanLiteral   |
    numericLiteral
  )

  def emptyLiteral[_: P]: P[Literal] = {
    kwt("empty", EmptyLiteral())
  }

  def undefinedLiteral[_: P]: P[Literal] = {
    kwt("undefined", UndefinedLiteral())
  }

  def booleanLiteral[_: P]: P[Literal] = tagged(
    P( (kw("true") | kw("false")).! ) ^^
      { v => BooleanLiteral(v.toBoolean) }
  )

  def numericLiteral[_: P]: P[Literal] = tagged(P(
    ("-".? ~~ CharsWhileIn("0-9.")).! ^^ { s => makeNumericLiteral(s) }
  ))

  def integer[_: P]: P[Long] = {
    //import NoWhitespace._
    P(
      ("0" | ("-".? ~~ CharIn("1-9") ~~ CharIn("0-9").repX)).!
    ) ^^ { _.toLong }
  }

  def simpleText[_: P]: P[String] = {
    //import NoWhitespace._
    P(
      "'" ~~ CharsWhile(isTextChar, 0).! ~~ "'"
    )
  }

  private def isTextChar(c: Char) = c != '\'' && c != '\\'

  def description[_: P]: P[String] = P(
    kw("description") ~ !":" ~/ simpleText
  )

  // === Names (aka Identifiers) === //

  def namePath[_: P]: P[List[String]] = P( name.rep(sep=".").map(_.toList) )

  def attributeName[_: P]: P[String] = name | simpleText

  def name[_: P]: P[String] = {
    def first = CharIn("a-zA-Z")
    def rest  = CharsWhileIn("a-zA-Z0-9_").?
    P( (first ~~ rest ~~ "*".?).! ).filter(isNonKeyword)
  }

  // === tags and ids === //

  protected def nextId(): String = idGenerator.next()

  private def tagged[T, _: P](p: => P[Tags => T]): P[T] = {
    assert(currentSource != Source.none)
    val start = P.current.index
    (p ~~ Index).map {
      case (r, end) =>
        val tags = mkTags(Location(currentSource, start, end))
        r(tags)
    }
  }

  def mkTags(loc: Location): Tags = {
    val index = idGenerator.nextIndex()
    val id = idGenerator.format("", index)
    Tags(id, loc, index)
  }

  private def currentLocation[_: P]: Location = {
    val pr = P.current
    assert(currentSource != Source.none)
    Location(currentSource, pr.index)
  }

  // keyword unmodified, returning Unit
  private def kw[_: P](s: String): P[Unit] =
    P( s ~~ !identChar ).opaque(dquote(s))

  // keyword instantiated, returning Keyword
  private def kwi[_: P](s: String): P[Keyword] = {
    val loc = currentLocation
    P( s ~~ !identChar ).opaque(dquote(s)) ^^^ Keyword(s, loc)
  }

  // keyword with mapping to constant value
  @inline private def kw[T, _: P](s: String, result: => T): P[T] = {
    kw(s).opaque(dquote(s)).map(_ => result)
  }

  // keyword with mapping to tagged value
  @inline private def kwt[T, _: P](s: String, result: => Tags => T): P[T] = {
    val tags = mkTags(currentLocation)
    kw(s).opaque(dquote(s)).map(_ => result(tags))
  }

  implicit def op[_: P](operator: Operator): P[TaggedOperator] = {
    val tags = mkTags(currentLocation)
    operator.symbol.! ~~ operator.notFollowedBy ^^ { _ => operator.withTags(tags) }
  }

  def binOpLeft[_: P](op: => P[TaggedOperator], next: => P[Expression]): P[Expression] = {
    /** in this context a suffix is a pair of binary operator + right operand */
    def suffix(init: Expression): P[(TaggedOperator, Expression)] = {
      sloc(op, init) >> { op =>
        sloc(next, op) ^^ { next => (op, next) }
      }
    }
    P(
      next >> { init => (suffix(init) ~~ Index).rep ^^ {
        seq => seq.foldLeft(init) {
          case (curr, (op, right, end)) => BinaryExpression(op.op, curr, right)(curr.tags.rename(nextId()).reloc(Location.withEnd(_, end)))
        }
      }}
    )
  }

  // unary prefix expression
  def unaryOpPrefix[_: P](op: => P[TaggedOperator], next: => P[Expression]): P[Expression] = P(
    prefixExpr(op.map(makeUnaryExpr), next)
  )

  // unary postfix expression
  def unaryOpPostfix[_: P](op: => P[TaggedOperator], next: => P[Expression]): P[Expression] = P(
    postfixExpr(op.map(makeUnaryExpr), next)
  )

  def prefixExpr[_: P](prefix: => P[Affix], next: => P[Expression]): P[Expression] = P(
    tagged(prefix).rep ~ next ^^ {
      case (ps, i) => ps.reverse.foldLeft(i) { (right, p) => p(right) }
    }
  )

  def postfixExpr[_: P](suffix: => P[Affix], next: => P[Expression]): P[Expression] = P(
    (next ~ (suffix ~~ Index).rep) ^^ {
      case (i, ps) => ps.foldLeft(i) { case (curr, (p, end)) => p(mkTags(Location.withEnd(i.location, end)))(curr) }
    }
  )

  def makeUnaryExpr(operator: TaggedOperator): Affix = tags => arg => UnaryExpression(operator.op, arg)(tags)
}

object SnParser {
  def identChar[_: P] = P( CharPred(isIdentChar) )
  def isIdentChar(c: Char) = c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9' || c == '_'

  @inline def seqToList[T](seq: Seq[T]): List[T] = seq.toList

  def optToList[T](o: Option[Seq[T]]): List[T] = o match {
    case None => Nil
    case Some(value) => value.toList
  }

  implicit class RichParser[T](val p: P[T]) extends AnyVal {
    @inline
    def ^^ [V](f: T => V): P[V] = p.map(f)

    @inline
    def ^^^ [V](v: => V): P[V] = p.map(_ => v)

    @inline
    def >>[V](f: T => P[V])(implicit whitespace: Whitespace): P[V] = p.flatMap(f)
  }

  /**
   * A parser that accepts the succesful result of the specified parser
   * iff it is positioned correctly ("same line or column") relative to the specified element.
   */
  def sloc[_: P, T <: HasPosition](p: P[T], relativeTo: HasPosition): P[T] = {
    p.filter { r =>
      val b = isSloc(r.pos, relativeTo.pos)
      //println(s"isSloc($r @ ${r.pos}, $relativeTo @ ${relativeTo.pos})=$b")
      b
    }
  }

  /**
   * Whether the first position has the "same line or column" as the second one.
   */
  def isSloc(pos: Position, relativeTo: Position): Boolean = {
    pos.line == relativeTo.line || pos.line > relativeTo.line && pos.column == relativeTo.column
  }

  def dquote(s: String): String = '"' + s + '"'

  type Affix = Tags => Expression => Expression

  case class Keyword(name: String, location: Location) extends HasLocation

  @inline def isNonKeyword(s: String): Boolean = !keywords.contains(s)
  private val keywords = Set(
    "like", "div", "mod", "or", "and", "in", "contains", "intersects", "exists", "not", "old", "current",  "otherwise",
    "if", "then", "else", "for", "each", "the",
  )
}
