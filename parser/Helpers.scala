package com.xlrit.gears.generator
package parser

import scala.collection.mutable.ArrayBuffer

import com.xlrit.gears.generator.sn._

private [parser]
trait Helpers {

  import Helpers._

  protected def nextId(): String

  // === Spec helpers === //

  def makeProcessDefinition(name: String, goal: ProcessResult, details: List[ProcessDetail]) = {
    var key:         Option[Names]      = None
    var starter:     Option[String]     = None
    var subject:     Option[Expression] = None
    var description: Option[String]     = None
    val traits                          = ArrayBuffer[String]()

    for (detail <- details) detail match {
      case ProcessDetailKey(a)         => { assert(key.isEmpty);         key = Some(Names(a))  }
      case ProcessDetailStarter(a)     => { assert(starter.isEmpty);     starter = Some(a)     }
      case ProcessDetailSubject(a)     => { assert(subject.isEmpty);     subject = Some(a)     }
      case ProcessDetailDescription(a) => { assert(description.isEmpty); description = Some(a) }
      case ProcessDetailTrait(a)       => { traits += a }
    }

    ProcessDefinition(name, goal, key, starter, subject, description, traits.toList)(_)
  }

  // === Sentence Def/Ref helpers === //

  def makeSentenceRef(nameParts: List[SentenceNamePart]): Tags => SentenceRef = {
    val name = (nameParts map {
      case SentenceNameTextPart(v) => v
      case SentenceNameActualParamPart(_) => "{?}"
      case p => throw new InternalException(s"Unexpected sentence name part: $p")
    }).mkString
    val actualParams = nameParts collect { case SentenceNameActualParamPart(e) => e }
    SentenceRef(name, actualParams)(_)
  }

  // === Entity Type helper === //

  def makeAttributeDefinition(name: String, typeRef: TypeRef, traits: List[AttributeTrait])(tags: Tags): AttributeDefinition = {
    // TODO prevent duplicates such as multiple labels

    // Make the type optional if the attribute has the optional trait
    val wrappedTypeRef: TypeRef =
      if (traits.exists { case OptionalTrait => true; case _ => false })
        //OptionalTypeRef(typeRef)(tags)
        typeRef.copy(typeRepr = OptionalTypeRepr(typeRef.typeRepr))(tags)
      else
        typeRef

    AttributeDefinition(name, wrappedTypeRef, traits)(tags)
  }

  // === Type Ref helper === //

  def makeIntegerTypeRepr(n: Int): TypeRepr = {
    assert(n >= 1)
    if (n <= TypeDefaults.IntegerThreshold)
      IntegerType(Some(n))
    else
      makeDecimalTypeRepr(n, 0)
  }

  def makeDecimalTypeRepr(n: Int, m: Int): TypeRepr = {
    // TODO require n >= 2, m >= 1
    DecimalType(Some((n, m)))
  }

  def makeEnumTypeRepr(listExpression: ListExpression): TypeRepr = {
    val inner = listExpression.elements.head match {
      case sn.TextLiteral(_)    => TextType(None)
      case sn.IntegerLiteral(_) => IntegerType(None)
    }
    val values = listExpression.elements.map {
      case sn.TextLiteral(value)    => value
      case sn.IntegerLiteral(value) => value
    }
    EnumTypeRepr(inner, values)
  }

  // === Input Expression helper === //

  def makeInputExpression(optional: Boolean, from: Expression, clauses: List[InputClause]) = {
    clauses.groupBy(_.name).foreach {
      case (name, clauses) => assert(clauses.length == 1, s"Only one `$name` clause allowed")
    }
    InputExpression(from, clauses, TypedInputTarget("unknown", UnknownType), optional)(_)
  }

  // === Error Expression helper === //

  def makeErrorExpression(msgOpt: Option[Expression])(tags: Tags): Expression = {
    val message = msgOpt.getOrElse(TextLiteral("")(tags))
    val loc = Location.printer(tags)
    ErrorExpression(message, loc)(tags)
  }

  // === Created Result helpers === //

  def makeCreatedOneResult(elementExpr: SymbolRef, collectionExpr: Expression, assignments: List[AttributeAssignment])(tags: Tags): ResultExpr = {
    val updatedResults = assignments.map { assignment =>
      UpdatedResult(elementExpr, assignment.attributeName, assignment.value)(assignment.tags)
    }
    collectionExpr match {
      case collectionRef: SymbolRef => CreatedOneResult(elementExpr, collectionRef, updatedResults)(tags)
      case _ => throw new Exception("collection must be a symbol ref")
    }
  }

  def makeCreatedMultipleResult(elementExpr: SymbolRef, collectionExpr: Expression, assignments: List[AttributeAssignment], traits: List[String])(tags: Tags): ResultExpr = {
    if (traits.nonEmpty) throw new Exception("traits are not yet supported for create multiple")
    val outerElement = elementExpr match {
      case SymbolRef(name) => SymbolRef(name + "*")(elementExpr.tags.rename(nextId()))
    }
    val updatedResults = assignments.map { assignment =>
      UpdatedResult(elementExpr, assignment.attributeName, assignment.value)(assignment.tags)
    }
    collectionExpr match {
      case collectionRef: SymbolRef => CreatedMultipleResult(elementExpr, outerElement, collectionRef, updatedResults)(tags)
      case _ => throw new Exception("collection must be a symbol ref")
    }
  }

  // === Updated Result helpers === //

  def makeUpdatedCollectionResult(elementExpr: SymbolRef, collectionExpr: Expression, assigns: List[AttributeAssignment], traits: List[String])(tags: Tags): ResultExpr = {
    UpdatedCollectionResult(elementExpr, collectionExpr, assigns, traits)(tags)
  }

  // === Numeric Literal helper === //

  def makeNumericLiteral(s: String)(tags: Tags): Literal = {
    if (s.contains("."))
      DecimalLiteral(s)(tags)
    else
      IntegerLiteral(s.toLong)(tags)
  }

  // === String Expression helper === //

  def makeStringTextPart(ss: Seq[String]): StringTextPart = StringTextPart(ss.mkString)
}

object Helpers {

  sealed trait ProcessDetail
  case class ProcessDetailKey(key: List[String])           extends ProcessDetail
  case class ProcessDetailStarter(actorName: String)       extends ProcessDetail
  case class ProcessDetailSubject(expression: Expression)  extends ProcessDetail
  case class ProcessDetailTrait(name: String)              extends ProcessDetail
  case class ProcessDetailDescription(description: String) extends ProcessDetail

}
