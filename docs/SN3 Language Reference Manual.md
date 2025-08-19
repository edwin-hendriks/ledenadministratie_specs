# SMART Notation 3.0  Language Reference Manual

# **​1​   Introduction**

## 1.1   About the language

SMART Notation 3.0 (or SN3) is a requirements specification language that can be used to specify the functional requirements of information processes and systems in an efficient, easily understandable and unambiguous way.

SN3 is part of the SMART Requirements 3.0 method for requirements analysis and specification, which also includes a method and tool for automatically/FF transforming these specifications into a set of business, user and system processes. These in turn can be transformed into a fully operational system that can execute these processes and thus achieve the specified functionality.

This document defines the formal requirements language SMART Notation. It specifies the syntax and semantics of the language, and includes usage notes about what syntactic constructs are and aren’t allowed, and how they should be used to achieve the desired effect in a process specification.

## 1.2   About this document

This document is a reference manual, in other words a complete and rigorous description of all aspects of the language SN3, intended as the definitive specification of the language and structured for quick look-up by knowledgeable readers. It is not intended to be a learner’s guide. The reader is expected to have a basic understanding of the role of dependencies and of GEARS admin features.

Each language construct is explained in a section that starts with a specification of the syntax using [EBNF](https://en.wikipedia.org/wiki/Extended_Backus%E2%80%93Naur_form). The SN3 syntax is by design overly permissive (for reasons of efficiency) and allows various constructs that are not actually allowed in the language. Additional notes and examples are provided to further restrict and clarify the constructs, and to explain what they mean and how they should be used.

**Syntax** sections have the following format.

**requirementsSpecification** **\=**  
    **processSpecification |** **reusableSpecification ;**

 **\# 	processNameLiteral \=** \[a-zA-Z0-9 \-\]+ *// enclosed in single quotes*

Since the syntax is divided over multiple sections, each section may make use of constructs that are defined in other sections. Trivial definitions however (e.g. of separators or literals) are provided on the spot (and, therefore, redundantly), marked by a **\#** symbol. These redundant definitions are given for reading convenience; the formal definitions are grouped in [chapter 6 "Generic constructs"](#6​ -generic-constructs).

In the **Semantics and usage notes** subsections, wherever the word *must* is used in italics, this implies that if this condition is not met, the construct is grammatically incorrect. When analysed by the process generation engine, such a construct would result in an error.

SMART Notation **Examples** are given in the following format, with SN3 specification snippets in the grey area above the horizontal line and explanations in italics below.

  **for** **each** CUSTOMER **in** **"customers who have placed an order in the past month"** **applies**:  
      **"an invoice has been sent to** {CUSTOMER}**"**

* *Specifies that invoices are to be sent to exactly those customers who placed an order in the last month.*

## 1.3  Contents of this document {#1.3-contents-of-this-document}

Note about navigating this document: The following Table of Contents links to each of the chapters and top-level sections. Each section and chapter starts with a ⍐ symbol, which is also an internal link. In the top-level sections, these links point to the start of the chapter; and in the chapters, they link back to this Table of Contents.  
In addition, the standard Google Docs document outline, to the left of the page, can also be used to navigate the document.

- [Ch. 2: Organisation of SMART Notation specifications](#2-organisation-of-smart-notation-specifications)   
  * [§ 2.1 Requirement definitions and specifications](#2.1-requirement-definitions-and-specifications)   
  * [§ 2.2 Process specifications](#2.2-process-specifications)   
  * [§ 2.3 Reusable specifications](#2.3-reusable-specifications)   
  * [§ 2.4 Sentence definitions](#2.4-sentence-definitions)   
  * [§ 2.5 With-clauses](#2.5-with-clauses)   
  * [§ 2.6 Sentence references](#2.6-sentence-references)   
  * [§ 2.7 Actors, users and roles](#2.7-actors,-users-and-roles)   
  * [§ 2.8 Formatting: indentation and newlines](#2.8-formatting:-indentation-&-newlines)   
  * [§ 2.9 Comments](#2.9-comments)   
  * [§ 2.10 Keywords](#2.10-keywords)   
  * [§ 2.11 Derivation of process keys](#2.11-derivation-of-process-keys)   
  * [§ 2.12 About translation and localisation](#2.12-about-translation-and-localisation)   
- [Ch. 3: Result expressions](#3-result-expressions)   
  * [§ 3.1 Overview](#3.1-overview)  
  * [§ 3.2 Create expressions](#3.2-created-result-expressions)   
  * [§ 3.3 Update expressions](#3.3-update-expressions)   
  * [§ 3.4 Delete expressions](#3.4-delete-expressions)   
  * [§ 3.5 Simple conjunction (and-expressions, implicit and)](#3.5-simple-conjunction-\(and-expressions,-implicit-and\))   
  * [§ 3.6 If-expressions (Results)](#3.6-if-expressions-\(results\))   
  * [§ 3.7 For-each expressions (Results)](#3.7-for-each-expressions-\(results\))   
  * [§ 3.8 For-the expressions (Results)](#3.8-for-expressions-\(results\))   
- [Ch. 4: Value expressions](#​4​ -value-expressions)   
  * [§ 4.1 Expressions](#4.1-expressions)   
  * [§ 4.2 Parentheses and operator precedence](#​4.2​ -parentheses-and-operator-precedence)   
  * [§ 4.3 Literals](#4.3-literals)   
  * [§ 4.4 Names](#​4.4-​names)   
  * [§ 4.5 Unary expressions](#4.5-unary-expressions)   
  * [§ 4.6 Binary expressions](#4.6​ -binary-expressions)   
  * [§ 4.7 Between expressions (Ternary expressions)](#4.7-between-expressions)   
  * [§ 4.8 List expressions](#4.8-​ list-expressions)   
  * [§ 4.9 Tuple expressions](#4.9​ -tuple-expressions)   
  * [§ 4.10 Input expressions](#​4.10​ -input-expressions)   
  * [§ 4.11 Attribute expressions](#4.11​-attribute-expressions)   
  * [§ 4.12 Filter expressions](#​4.12​ -filter-expressions)   
  * [§ 4.13 Sort expressions](#​4.13​ -sort-expressions)   
  * [§ 4.14 The-expressions](#​4.14​ -the-expressions)   
  * [§ 4.15 Function expressions](#4.15-function-expressions)   
  * [§ 4.16 Implicit-and expressions](#4.16-implicit-and-expressions)   
  * [§ 4.17 If-expressions (Values)](#​4.17​ -if-expressions-\(values\))   
  * [§ 4.18 For-each expressions (Values)](#​4.18​ -for-each-expression-\(values\))   
  * [§ 4.19 For-the expressions (Values)](#​4.19​ -for-expression-\(values\))   
  * [§ 4.20 Calculations, precision and types](#​4.20-calculations,-precision-and-types)   
  * [§ 4.21 Additional rules](#4.21-additional-rules)  
- [Ch. 5: Entity definitions](#​5-entity-definitions)  
  * [§ 5.1 Logical Domain Model](#5.1-logical-domain-model)  
  * [§ 5.2 Entities and attributes](#5.2-entities-and-attributes)  
  * [§ 5.3 Attribute types](#5.3-attribute-types)  
  * [§ 5.4 Attribute traits](#5.4-attribute-traits)  
  * [§ 5.5 Calculated attributes](#5.5-calculated-attributes)  
  * [§ 5.6 Entity constraints](#5.6-entity-constraints)  
  * [§ 5.7 Technical data model and element commits](#5.7-technical-data-model-and-element-commits)  
  * [§ 5.8 Standard entities](#5.8-standard-entities)  
- [Ch. 6: Generic constructs](#6​ -generic-constructs)  
  * [§ 6.1 Names and keys](#​6.1​ -names-and-keys)  
  * [§ 6.2 Special literals](#​6.2​ -special-literals)  
  * [§ 6.3 Characters and strings](#6.3​ -characters-and-strings)  
  * [§ 6.4 Separators](#​6.4​ -separators)

# 

# **2 Organisation of SMART Notation specifications** {#2-organisation-of-smart-notation-specifications}

## 2.1   Requirement definitions and specifications {#2.1-requirement-definitions-and-specifications}

[⍐](#2-organisation-of-smart-notation-specifications) In SMART Notation there are three types of requirements.

1. **Process result definitions**: describe the results of a process.  
2. **Sentence definitions**: describe partial results (with result expressions) and calculations of values (with value expressions).  
3. **Entity definitions**: describe entities and their attributes.

We use the term **reusable definitions** as a common name for sentence definitions and entity definitions. 

When writing down the requirements of an information system, we speak of **specifications**. A specification is basically a group of definitions: we distinguish two types of these groups.

1. **Process specification:** A group of definitions that contains a process result definition.   
2. **Reusable specification:** A group of definitions that contains only reusable definitions.

Specifications in SMART Notation are usually stored in files, which use the extension `.sn`. Note that the requirements of an information system will generally consist of multiple process specifications, along with any number of reusable sentence definitions and entity definitions. The totality of all these specifications describing an information system is called a **project**.

### 2.1.1   Syntax

**requirementsSpecification** **\=**  
    **processSpecification |** **reusableSpecification ;**

## 2.2   Process specifications {#2.2-process-specifications}

[⍐](#2-organisation-of-smart-notation-specifications) A process specification is a group of requirement definitions that contains a process result definition, and may additionally include any number of reusable definitions. A process specification always contains exactly one process result definition, and always starts with this process result definition.

### 2.2.1   Syntax

**processSpecification** **\=**  
     **processResultDefinition {** **definitionSeparator reusableDefinition } ;**

**processResultDefinition** **\=** **processHeader definitionSeparator processBody ;**

**processHeader \=**   
    "process" **processNameLiteral**  
    **{** "with key" **processKey**   
    **|** "startable by" **actorName {** "," **actorName }**  
    **|** "with actor" **actorMappingClause {** "," **actorMappingClause }**  
    **|** "with subject" **tupleExpression**   
    **|** "description" **descriptionLiteral**  
    **} ;**

**actorMappingClause** **\=**  
    **actorName** "with role" **roleNameLiteral ;**

**processBody** **\=**  
    "results in:"  
    **bodySeparator**  
    **resultExpression**  
    **\[** **definitionSeparator withClause \] ;**

 **\# 	processNameLiteral \=** *// string of length \> 0 enclosed in single quotes;*  
                     *// no placeholders, newline/tab characters not allowed*  
 **\# 	roleNameLiteral \=** \[a-z\]\[a-z0-9\_\]+  *// enclosed in single quotes; no placeholders*  
 **\# 	processKey \=** **name** { "." name }  *// lower case only*  
 **\#**	**actorName \=** **name**  *// upper case only*  
 **\# 	descriptionLiteral \=** *// an HTML clob enclosed in single quotes; no placeholders*  
 **\# 	definitionSeparator \=** *// one or more newlines (no indent)*  
 **\# 	bodySeparator \=** *// one or more newlines with increase of indent level*

### 2.2.2   Semantics and usage notes

The processHeader contains information that is used to control and administer the generated process. The process header always starts with the keyword `Process` followed by a process name. A process name is generally chosen to be a unique name, but this is not mandatory: only the process key *must* be unique (see below). In addition, the process header may contain the following clauses. Each of the following clauses *must* appear 0 or 1 times (i.e., no clause may appear more than once).

* The processKey in the **`with-key`** clause contains a unique identification of the process. Syntactically this is made up of a sequence of names, separated by periods (e.g., a.b.c). The names form a hierarchy: in the example, the name c would refer to the process (in the context of a.b),  while a.b and a are clusters of processes to which c belongs.  
  It is important to note that the process keys in the complete set of process specifications of a project *implicitly* define a hierarchical structuring of system functionality: in other words, there is no separate (*explicit*) specification of this hierarchy.  
  The complete key (the entire string of names and periods) *must* be unique. Also, a string of names that identifies a cluster in one process key (e.g., a.b  in the above example) *cannot* also be used as the key of another process.  
  If the key is omitted, the generator will derive a key from the process name (see [§ 2.11](#2.11-derivation-of-process-keys)). Derived keys are always simple names (not sequences of names); consequently, if all processes in a given project do not have a process key, the above-mentioned hierarchy will be flat.

* The actorName (or Names) in the **`startable-by`** clause indicate(s) the category/ies of users who may initiate a new instance of the process. Normally, if this clause is not present, a process can be started by the actor (or actors) associated with the first step(s) in the generated process diagram, if any. The startable by clause supersedes this arrangement, and allows only the named actor(s) to start the process. This can also be used to make a process startable by a specific actor if it has no (human) input roles at all (autonomous process): in the absence of a startable-by clause, an autonomous process can only be started by users with admin privileges.

* The **`with-actor`** clause allows to specify process-specific actor names and map them directly to system roles. This can be used when it is necessary to distinguish between different *process roles* for several actors that have the same *system role*. See [§ 2.7](#2.7-actors,-users-and-roles) for details about user, actors and roles.   
  A process-specific actor name *must* be distinct from any existing system role.

* The **`with-subject`** clause contains a tuple expression, which consists of one or more key-value pairs that can be used to hold identifying information about a running instance of a process. This information is intended to allow a user to distinguish between different instances of the same process.

* The **`description`** keyword introduces a free-format text explaining what the process does: this serves as additional documentation. The description may contain HTML markup.  
  The description is shown in the generated documentation, but does not affect the generated processes.

The processBody consists of a result expression (cf. [Ch. 3](#3-result-expressions)) which specifies the result the process needs to achieve, optionally followed by a with clause (cf. [§ 2.5](#2.5-with-clauses)).

The processResultDefinition may be followed by any number of reusable definitions; see [§ 2.4.2](#2.4.2-semantics-and-usage-notes) and [§ 5.2.2](#5.2.2-semantics-and-usage-notes) for scope considerations.

### 2.2.3   Examples

**process 'Register leave of absence'**  
   **with key** hr.employees.register\_leave  
   **startable by** EMPLOYEE, SECRETARY  
   **with subject { 'Employee'**   : EMPLOYEE.name  
                **, 'Start date'** : LEAVE\_REQUEST.start\_date }

**description 'With this process an employee can request a leave of absence which is reviewed by a manager \<b\>if the employee is old enough\</b\>. \<p\> The leave request can also be submitted by a secretary for the employee.'**

**results in:**  
   **"employee has requested leave of absence"**  
   **and**  
   **if "**{EMPLOYEE} **is currently old enough"**  
   **then**  
       **"manager has reviewed the request"**

* *The above example specifies a process for submitting and handling a request for a leave of absence.*  
* *This process is part of the cluster ‘hr’, and within ‘hr’ it is part of the cluster ‘employees’. Within the cluster Employees the process is known as ‘register\_leave’; another process in the same cluster could be ‘register\_sickness’. Another cluster under ‘hr’ could be e.g. ‘contractors’.*  
* *The generated process will (presumably, depending on the details) specify that it is normally started by an EMPLOYEE; in this example, explicitly, both a SECRETARY and an EMPLOYEE are allowed to start it. Note that the EMPLOYEE has to be explicitly named in the startable by clause, otherwise he wouldn’t be able to start the process.*  
* *In a user’s task list, tasks that are available to the user are displayed using the name of the process, the subject, and the name of the task: for instance, for the above example, this could be  something like* “Register leave of absence; Employee: John Doe; Start date: 1 July 2018; Review request”*. If there are dozens of active instances of the same process, the subject (consisting here of employee name and start date) allows the user to distinguish between them and pick up the task she wants to pick up.*

## 2.3   Reusable specifications {#2.3-reusable-specifications}

[⍐](#2-organisation-of-smart-notation-specifications) A reusable specification is a group of requirement definitions that contains only sentence definitions and/or entity definitions.

### 2.3.1   Syntax

**reusableSpecification** **\=**   
    **reusableSpecificationHeader definitionSeparator reusableDefinitions ;**

**reusableSpecificationHeader \=**   
    "reusable definitions" **;**

**reusableDefinitions** **\=**   
    **reusableDefinition {** **definitionSeparator reusableDefinition** **} ;**

**reusableDefinition** **\=** **sentenceDefinition |** **entityDefinition ;**

  **\#** 	**definitionSeparator \=** *// one or more newlines (no indent)*

### 2.3.2   Semantics and usage notes

Reusable definitions in a reusable specification have global scope, i.e., they can be referenced in all processes that are part of the system.

As a matter of style, it is generally recommended to keep sentence definitions and entity definitions separate (i.e., in separate reusable specifications, i.o.w. in separate files). 

### 2.3.3   Examples

**reusable definitions**

**"**{PERSON} **is currently old enough" \=**  
   **"**{PERSON} **is old enough on** {**currentDate()**}**"**

* *The above example contains a single definition in a reusable specification.*

## 2.4   Sentence definitions {#2.4-sentence-definitions}

[⍐](#2-organisation-of-smart-notation-specifications) Sentence definitions are used to structure and reuse functionality.

In order to be able to reuse a requirement, it is given a name, which is called a sentence name. What this sentence name “means” is made explicit in a sentence definition. When this requirement is needed in another requirement definition, its sentence name can be used in the other definition: this usage of a sentence is called a sentence reference (see [§ 2.6](#2.6-sentence-references)).

### 2.4.1   Syntax

**sentenceDefinition** **\=**  
   **sentenceName**  
   **\[** "description" **descriptionLiteral \]**  
   "="  
   **expression**  
   **\[** **definitionSeparator withClause \]**  
   **;**

**sentenceName** **\=** '"' **{** **sentenceNamePart |** **formalParameter }** '"' **;**

**formalParameter** **\=** '{' **parameterName** '}' **;**

 **\#	sentenceNamePart \=** *// a string of Unicode characters,*  
                  *// excluding double quotes ("), newlines, braces ({}), and tabs*  
 **\#** 	**parameterName \=** **name**  *// either upper-case only, or lower-case only*  
 **\#** 	**descriptionLiteral \=** *// an HTML clob enclosed in single quotes; no placeholders*  
 **\#** 	**definitionSeparator \=** *// one or more newlines (no indent)*

### 2.4.2   Semantics and usage notes {#2.4.2-semantics-and-usage-notes}

A sentenceName is any sequence of characters between double quotes, optionally containing one or more parameters. Parameters in a sentence name are formal parameters: they are represented by a simple name. A sentence name must contain at least one character: “” is not a valid sentence name, nor is “{ORDER\_LINE}”.

The **`description`** is a free-format text explaining what the process does: this serves as additional documentation. The description may contain HTML markup.

The scope of a sentence is determined by the specification in which the definition is placed. Sentences that are defined in a process specification (cf. [§ 2.2](#2.2-process-specifications)) can be (re)used by any requirement definition used in that process. Sentences that are defined in a reusable specification (cf. [§ 2.3](#2.3-reusable-specifications)) can be (re)used from any process or requirement definition in any process in the entire project.

A sentence name must be unique within its scope i.e., the same sentence name cannot be used twice in a single process specification, and the same sentence name cannot be used twice in the collection of all reusable specifications for a project. It is therefore allowed to use a sentence name in a process specification even if it also exists in a reusable specification, and it is also allowed to use the same sentence name in two different process specifications. See [§ 2.6](#2.6-sentence-references) for details and precedence rules, also for a definition of when two sentence names are considered the same.

Sentence definitions may not contain recursive references; i.e., a sentence definition may not contain a direct reference to itself, but also it may not contain an indirect reference, as in two sentence definitions referring to each other.

Formal parameters in the sentence name can only be used within the sentence definition itself. If a formal parameter is the same as a name in the global scope, then it is interpreted as the formal parameter within the sentence definition.

The definition of the sentence consists of an expression, which may be either a result expression or a value expression.

A with-clause may optionally be given at the bottom of the sentence definition, which defines any local sentences (called “inner sentences”) used within the expression defining the sentence. With-clauses are described in  [§ 2.5](#2.5-with-clauses).

### 2.4.3   Examples

**"employee has requested leave of absence"**  
**description** 'This requirement describes the result of an employee requesting a leave of absence. This results in the creation of a new element LEAVE\_REQUEST.'   
\=  
   **one** LEAVE\_REQUEST **in** REQUESTS **is created with**:  
       start   \=           **input** **from** EMPLOYEE  
       end     \= **optional**  **input** **from** EMPLOYEE  
       reason  \=           **input** **from** EMPLOYEE

**"manager has approved the request"** \=  
   LEAVE\_REQUEST.approved \=  **input** **from** MANAGER  
                             **based on** {LEAVE\_REQUEST.start,  
                                       LEAVE\_REQUEST.end,  
                                       LEAVE\_REQUEST.reason}

* *The above are examples of sentence definitions defining result expressions.*

## 2.5   With-clauses {#2.5-with-clauses}

[⍐](#2-organisation-of-smart-notation-specifications) A with-clause can be used at the bottom of either a sentence definition or a process result definition. It contains local definitions of sentences that are used as parameters or as values in other expressions in the enclosing sentence definition or process result definition. Such sentences are called inner sentences. These local definitions mostly serve to improve readability.

### 2.5.1   Syntax

**withClause** **\=** "with:" **bodySeparator innerSentenceDefinitions** **;**

**innerSentenceDefinitions** **\=** **innerSentenceDefinition**   
                           **{** **sequenceSeparator innerSentenceDefinition } ;**

**innerSentenceDefinition** **\=** **sentenceName** "=" **valueExpression ;**

 **\# 	sentenceName \=** *// any sequence of characters between double quotes,*  
                     *// optionally containing one or more parameters (cf. [§ 2.4](#2.4-sentence-definitions))*  
 **\# 	bodySeparator \=** *// one or more newlines with increase of indent level*  
 **\# 	sequenceSeparator \=** *// one or more newlines with same indent level*

### 2.5.2   Semantics and usage notes

A with-clause is used to present local definitions of value expressions. The inner sentence definitions contained in a with-clause are syntactically similar to sentence definitions, but with important restrictions.

* Inner sentence definitions have an indent level of 1 (i.e., they do not start at the beginning of a new line, but are indented).  
* Inner sentence definitions cannot have a description clause.  
* Inner sentence definitions cannot have a with-clause.  
* Also, the body of an inner sentence definition cannot be a result expression, it must be a value expression.

An inner sentence definition has a very limited scope: the associated sentence name can only be used directly in the definition where its with-clause is located. See also the examples below for details.

### 2.5.3   Examples

**"leave of absence for** {EMPLOYEE} **is not blocked"** \=  
  **not** **"**{EMPLOYEE} **is blocked by** {**"department head HR or Legal for employee unit"**}**"**  
  **and**  
  **not** **"**{EMPLOYEE} **is blocked between** {LEAVE\_REQUEST.start} **and** {LEAVE\_REQUEST.end}**"**  
**with**  
  **"department head HR or Legal for employee unit"** \=  
      EMPLOYEE.MANAGER.MANAGER\[dept **in** \['002', '007'\] **and** funct \== '01'\]\]

**"**{EMPLOYEE} **is blocked by** {MANAGER}**"** \=  
   *// body of another sentence definition*

* *In this example, the sentence “department head \[etc\]” in the with-clause (the inner sentence definition) is used as a parameter of the sentence reference “{EMPLOYEE} is blocked by etc.”. This is done because this is considered more readable than the precise definition given in the with clause. The meaning however is exactly the same as it would be if the precise definition was directly used.*  
* *Note also that the inner sentence “department head \[etc\]” can only be used directly in the sentence definition “leave of absence for {EMPLOYEE} is not blocked”, the parent of the with-clause. It cannot be used in the sentence definition of the sentence “{EMPLOYEE} is blocked by {MANAGER}” (the place marked “body of another sentence definition”), or any other requirement definition.*

## 2.6   Sentence references {#2.6-sentence-references}

[⍐](#2-organisation-of-smart-notation-specifications) A sentence reference is used to refer to an expression as defined by either a sentence definition, or by the inner sentence definition in a with clause. The expression referred to can be either a value expression or a result expression.

### 2.6.1   Syntax

**sentenceReference** **\=**  
   '"' **{** **sentenceNamePart** **|** **actualParameter }** '"' **;**

**actualParameter** **\=** '{' **valueExpression** '}' **;**

 **\#	sentenceNamePart \=** *// a string of Unicode characters,*  
                   *// excluding double quotes ("), newlines, braces ({}), and tabs*

### 2.6.2   Semantics and usage notes

A sentence reference is any sequence of one or more characters between double quotes, optionally containing one or more parameters. The parameter in a sentence reference is an *actual parameter*, which is represented by a value expression between curly brackets.

When a sentence reference is used, there *must* be a corresponding sentence definition or inner sentence definition within the scope of the reference. If there is more than 1 corresponding definition, the following precedence rules apply.

* If there is one corresponding sentence definition in the process specification and one in a reusable specification, then the definition in the process specification takes precedence.  
* If both a regular sentence and an inner sentence definition exist within this scope, the inner sentence definition takes precedence.

In order to determine whether the sentence name in a sentence reference matches the sentence name in a sentence definition, the following rules apply. Note that the same rules also apply to determine whether the sentence names of two sentence definitions are the same.

* For each sentence, a sentence identifier is derived by replacing each parameter in the sentence name with a question mark. So for instance, the sentence identifier of **`"`**`{PERSON} is old  enough on {date}"` is **`"`**`{?} is old enough on {?}"`.  
* If the two sentence identifiers are identical, then the sentence reference matches the sentence definition (or, when comparing two sentence definitions, the two sentences names are the same).

As noted above (in § 2.4), sentence references may not be recursive, whether directly or indirectly.

### 2.6.3   Examples

***//Example 1***  
   **"employee has requested leave of absence"**  
   **and**  
   **if** **"**{REQUESTED\_LEAVE.EMPLOYEE} **is old enough on** {REQUESTED\_LEAVE.start\_date}**"**  
   **then**  
       **"the manager of** {REQUESTED\_LEAVE.EMPLOYEE} **has reviewed the request"**

* *The above example shows three sentence references. The second one has two parameters, one referring to an instance of an entity, and one referring to a date value.*

***//Example 2***  
   **"employee has requested leave of absence"**  
   **and**  
   **if** **"**{**"the requesting employee"**} **is old enough on** {**"the start date of the leave"**}**"**  
   **then**     
       **"the manager of** {**"the requesting employee"**} **has reviewed the request"**  
**with:**  
   **"the requesting employee"** \= REQUESTED\_LEAVE.EMPLOYEE  
   **"the start date of the leave"** \= REQUESTED\_LEAVE.start\_date

* *In the above example, the parameters “the requesting employee” and “the start date of the leave” are placeholders, which are defined in the “with” clause at the bottom of the context.*

## 2.7   Actors, Users and Roles {#2.7-actors,-users-and-roles}

[⍐](#2-organisation-of-smart-notation-specifications) This section details the distinction between the static concepts of Users and System Roles on the one hand, and the dynamic concepts of Actors and Process Roles on the other.

### 2.7.1   Semantics and usage notes

The following image summarises the differences and relations between actors, users, and roles, as the terms are used in SN3.

![][image1]

Creating and managing **Users** and **System Roles** should be seen as a manual administrative task that can be carried out separately from any generated process. Both Users and System Roles are standard entities, which are stored as records in the database (see [§ 5.8](#5.8-standard-entities)). A **User** can be thought of as a log-in identity, and usually corresponds to a person. A **System Role** is a collective name that is used to divide Users into groups depending on their organisational tasks and authorizations (e.g., manager, secretary, salesperson, hr\_worker). In order for Users to be able to use an application, they must have a System Role: assigning these roles is also a manual administrative task. Note that external systems that carry out tasks in a process (non-human actors) also need to be known as Users and assigned a System Role.

**Actors** and **Process Roles** are not statically stored in the database, but come into existence when SMART Requirements processes are instantiated and carried out. **Process Role** is the formal term for the names used in SMART Requirements specifications in input expressions, startable-by clauses and with-actor clauses. In the syntax rules these are referred to as **actorNames**: a Process Role and an Actor Name are in fact the same thing. In a process instance (i.e., when a process is actually executed), the Process Role named in a task is instantiated as an **Actor**, and when a User claims and executes that task in that process instance, then that user is associated with that Actor. In other words, if User johndoe gives input for a task specified as `input from` EMPLOYEE, then any further reference of EMPLOYEE in that process instance will be identified with User johndoe.

In order to determine whether a User is authorised for a task, the process role of the task needs to be mapped to the System Role of the user. The default mechanism for this is name correspondence: if the User has a System Role which is identical to the Process Role for the task, then the User is authorized to claim and execute the task (Note however that by convention, System Roles are written in lowercase, and Process Roles in uppercase.)

It is also possible to explicitly map a Process Role (with a different name) to a System Role: this is done using the with-actor clause in the process specification (see [§ 2.2](#2.2-process-specifications)). When, through this mechanism, more than one actorName is linked to the same System Role, then these Actors cannot be associated with the same User.

### 2.7.2   Examples

**process** 'Add new employee'  
   **with** **actor** HR\_CHECKER **with** **role** HR\_EMPLOYEE

**results in**:  
   **one** NEW\_EMPLOYEE **in** EMPLOYEES **is created with**:  
       name          \= **input** **from** HR\_EMPLOYEE  
       age           \= **input** **from** HR\_EMPLOYEE  
       doublechecked \= **input** **from** HR\_CHECKER  
                       **based on** {NEW\_EMPLOYEE.name, NEW\_EMPLOYEE.age}

* *In this process, a new employee is entered into the database by an HR employee, where another HR employee has to double-check the first HR employee’s work.*  
* *The input expressions for name and age are linked to the process role HR\_EMPLOYEE, and can be claimed and executed by any User with System Role hr\_employee.*  
* *The input expression for* doublechecked *is linked to the process role HR\_CHECKER. This role is declared in the with-actor clause as a process-specific actor name,  and therefore does not exist as a System Role. As per the with-actor clause, any User with system role hr\_employee can claim and execute this task, with the restriction that it cannot be the same User who is already associated with the actor HR\_EMPLOYEE in this process (the User who gave the input for name and age).*

## 2.8   Formatting: indentation & newlines {#2.8-formatting:-indentation-&-newlines}

[⍐](#2-organisation-of-smart-notation-specifications) In SN 3.0 indentation and newlines are used as a syntactic mechanism to represent language features such as grouping and precedence of constructs. A specification that is not properly formatted is not syntactically correct and cannot be parsed.

### 2.8.1   Semantics and usage notes

Only spaces may be used to indent SN3 constructs. Tabs are not allowed. A single space is enough to indicate a higher indent level, though in practice (depending on the editor) it is more common to use indents consisting of 4 space characters.

The formatting rules for SN3 are as follows.

1. Specification headers always start on a line at position 0 (no indentation).  
2. Syntactic constructs called separators are used in the EBNF rules to *explicitly* indicate indentation in the following cases.  
   1. A definitionSeparator indicates that the subsequent construct *must* start on a new line without indentation. A definitionSeparator can consist of any number of newline characters (at least one).  
   2. A bodySeparator can indicate one of two things.  
      1. The subsequent construct starts on a new line, and is indented one level higher than the preceding construct.  
      2. The subsequent construct stays on the same line; in this case the start position of this construct defines a new indent level for other constructs depending on it or belonging with it.  
   3. A sequenceSeparator indicates that the subsequent construct *must* start on a new line with the same indent level as the preceding construct.  
3. As a general rule, when dividing a construct over several lines, all parts of the construct must have at least the same indent level as the start of the construct.  
4. The specific rule for dividing binary and ternary expressions over several lines is as follows: if any constituent of a binary or ternary expression (whether an operand or an operator) is placed on a new line, it must have the same horizontal position (i.e., the same column) as the previous constituent of the expression.  
   I.e., for an expression like \<left\> \<operator\> \<right\>, if \<operator\> is placed on a new line it must have the same column as \<left\>, and if \<right\> is placed on a new line it must have the same column as \<operator\>.  
5. Any other rule that may apply is a guidelines, i.e., not enforced by the parser and not in scope of this document.

Newlines have the same function as parentheses, in that they override the standard precedence rules.

### 2.8.2   Examples

***//Example 1***  
**reusable definitions**

**"**{PERSON} **is allowed to drive independently"**  
**description** 'Lists all the conditions under which a person is allowed to drive without supervision.'  
\=  
  **"**{PERSON} **is old enough to drive on** {**currentDate**()}**"**  
  **and**  
  **"**{PERSON} **passed the driving test"** **and** **"license of** {PERSON} **has not been revoked"**  
  **and**  
  **"**{PERSON} **has no more than allowed alcohol level in blood"**

* *Above example shows various formatting rules. Note that this is rather messy and is not recommended indenting style.*  
  - *ReusableDefinitionsHeader starts on new line.*  
  - *ReusableDefinition (sentenceDefinition) starts on new line.*  
  - *Description clause and \= sign have no explicit separator; here positioned on new line at same indent level.*  
  - *First sentence “person is old enough to drive” must start on a new line with increased indent level (bodySeparator).*  
  - *Keyword* and *and second sentence start on new line with same indent level (sequenceSeparator).*  
  - *Second and and third sentence start on same line; indent level for new line (as seen for the third and) remains what it was.*

***//Example 2***  
**"**{PERSON} **is allowed to drive independently"**  
\= **"**{PERSON} **is old enough to drive on** {**currentDate**()}**"**  
   **and**  
   **"**{PERSON} **passed the driving test"**

* *This example has incorrect indentation. The sentence “{PERSON} is old enough to drive on \[date}” is preceded by a bodySeparator according to the syntax rules and stays on the same line, which thereby defines a new indent level. However the subsequent* **and** *is indented one space deeper than the preceding sentence. It would also be an error if the* **and** *was aligned with the* \=*.*

*//Example 3*  
   x \+ y \* z       *//\#1*  
   (x \+ y) \* z     *//\#2*  
   x \+ y           *//\#3*  
   \*  
   z

* *According to the normal precedence rules, in \#1, the multiplication is carried out first. Both the parentheses in \#2 and the formatting in \#3 override the normal precedence rules, so that \#2 and \#3 are equivalent.*

## 2.9   Comments {#2.9-comments}

[⍐](#2-organisation-of-smart-notation-specifications) Comments can be used at any position in the specifications. There are two types of comments: single-line comments and multi-line comments.

Single-line comments start with two forward slashes (// comments). Anything between the slashes and the end of the line (including of course the slashes themselves) is a comment and is not part of any SN3 expression preceding and/or following it.

Multi-line comments start with a forward slash and an asterisk, and end with an asterisk and a forward slash (/\* comments \*/). Anything between these opening and closing markers, including of course the markers themselves, is a comment and is not part of any SN3 expression preceding and/or following it.

## 2.10  Keywords {#2.10-keywords}

[⍐](#2-organisation-of-smart-notation-specifications) SN3 uses reserved words and phrases in various syntactic constructs, as seen in the preceding paragraphs as well as the remainder of this document. Examples of these that have been mentioned in this chapter are `process`, `with subject`, `reusable definitions`, and, as we will see below, `if`, `then`, `else`, and various others. SN3 has close to 100 keywords.

These reserved words and phrases are called keywords, and may not be used as names (of e.g. entities, attributes, roles or actors), nor as process keys. Keywords can however be used as (parts of) sentence names. Note that in case of multi-word keywords (such as `with subject`), only the entire keyword is reserved, not its constituent parts (“with” is a keyword because it’s used in with-clauses, but “subject” isn’t and can freely be used).

In the case of multi-word keywords (such as `with subject`), the whitespace separating the two constituent words is part of the keyword. If for instance there are two whitespace characters between with and subject, or if they are on separate lines (with a newline character between them), this is *not* recognised as a keyword.

A complete list of SN3 keywords is given in [Appendix A](#appendix-a-keywords).

## 2.11  Derivation of process keys {#2.11-derivation-of-process-keys}

When process keys are not explicitly specified, they are derived from the process name literal. Since process keys may contain only lowercase letters, numerals, and underscores, any other character that may appear in a process name literal needs to be converted, which is done according to the following rules.

* Uppercase characters in the process name literal are converted to lowercase.  
* Any characters in the process name literal that are not allowed in a process key are converted to underscores.  
* Any sequence of underscores (i.e., 2 or more consecutive underscores) is converted to a single underscore.

The process keys that are derived based on these rules *must* be unique.

Since derived process keys tend to get rather unwieldy, it is generally recommended to specify explicit process keys.

## 2.12  About translation and localisation {#2.12-about-translation-and-localisation}

[⍐](#2-organisation-of-smart-notation-specifications) The requirements specification language SN3 is based on English. Its keywords are English words, or phrases made up of English words. Of SN3 itself, there are no other-language versions.

However the entity names, attribute names and sentences of an SN3 requirements specification can be created in any language (and character set, for sentences) desired by the owner of the processes. This would still leave the keywords in English in the original SN3 specification; but documentation can be generated from the SN3 specification in other languages than English, including translated keywords to match the language of the sentences. While the generation of documentation from SN3 specifications is not in scope of this language reference, it is relevant to note that this feature makes it possible to use SN3 to create process documentation in other languages than English.

As for the generated information system, SN3 allows to internationalise the specifications, i.e., to specify multiple different language versions of a process. From such an internationalised specification, localised versions of the resulting information system (with translated messages, labels and such) can be generated by adapting the language and/or locale settings in the property files. The language features for internationalisation are as follows.  
*(TBD \- BLF029)*  
 

# **3   Result expressions** {#3-result-expressions}

[⍐](#1.3-contents-of-this-document) 

## 3.1  Overview {#3.1-overview}

Result expressions are one of the two types of expressions that exist in SN3, alongside value expressions. There are three basic kinds of result expressions: create expressions, update expressions and delete expressions. In addition, there are ways to combine result expressions into a more complex result expression, using conjunction, if-expressions, and for-expressions. Finally, sentence references can be result expressions, depending on their definitions, and result expressions can be placed between parentheses (which doesn’t affect their meaning).

The formal syntax of all expressions is given in Ch. 4; the syntax section below contains an informal enumeration of the constructs discussed in this chapter.

### 3.1.1  Syntax

 **\#	resultExpression**  
 **\#**	   \= **createdResult**  
 **\#**	   **|** **updatedResult**  
 **\#**	   **|** **deletedResult**  
 **\#**	   **|** **resultAndExpression**  
 **\#**	   **|** **resultIfExpression**  
 **\#**	   **|** **resultForEachExpression**  
 **\#**	   **|** **resultForTheExpression**  
 **\#**	   **|** **sentenceReference**  
 **\#**	   **|** "(" **resultExpression** ")"  
 **\#**	   **;**

## 3.2   Created result expressions {#3.2-created-result-expressions}

[⍐](#3-result-expressions) A created result expression (or create expression) is used to specify one single new element or multiple new elements that is/are created in a given collection (i.e., for a given entity). The created element is named, so that it can be referred to in other parts of the process specification.

Create expressions are special in SN3 in that they not only define a result (the creation of one or more elements), but also have a value which consists of the created element or elements. A create expression is therefore both a result expression, and a value expression. The context determines which of the two is syntactically prominent.

### 3.2.1   Syntax

**createdResult** **\=** **singleCreatedResult** **|** **multipleCreatedResult** **;**

**singleCreatedResult** **\=**   
    "one" **elementName** "in" **collectionName** "is created"  
    **\[** createdWithClause **\]** **;**

**multipleCreatedResult** **\=**  
    "multiple" **elementName** "in" **collectionName** "are created"  
    **\[** createdWithClause **\]** **;**

**createdWithClause** \=  
    "with:" **bodySeparator**   
    **attributeValueAssignment** **{** **sequenceSeparator** **attributeValueAssignment** **} ;**

**attributeValueAssignment** **\=** **attributeName** "=" **valueExpression** **;**

 **\#	elementName \= name**  *// upper case only*  
 **\#	collectionName \= name**  *// upper case only*  
 **\#**	**attributeName \= name**  *// either upper case only, or lower case only*

 **\# 	bodySeparator \=** *// one or more newlines with increase of indent level*  
 **\# 	sequenceSeparator \=** *// one or more newlines with same indent level*

### 3.2.2   Semantics and usage notes

#### 3.2.2.1  Element, collection, and attribute names

In a create expression, the elementName can be freely chosen and can be used elsewhere in the process specification to refer to the created element or elements. The elementName is not strictly required to be unique: it is possible to have two (or more) create expressions in a process with the same elementNames, or a createExpression with an elementName that is identical to the elementName of a for-expression. However, if this leads to ambiguity (references to this name where it cannot be determined which one is intended), then this will be flagged as an error.

The collectionName *must* be an existing collection name from the domain model (see [Ch. 5 “Entity definitions”](#​5-entity-definitions)). It names the entity for which new elements are created.

In both single- and multiple-create result expressions, both the elementName and collectionName *must* be all-caps. It is customary (and recommended) to use a singular noun for the elementName (even in the case of a multiple-create expression), and a plural noun for the collectionName.

The name in each attribute value assignment of a create expression *must* be the name of an attribute of the entity of which new instances are created. The same attribute name *may not* be used twice in the same create expression.

#### 3.1.2.2  Element references

An elementName in a single-create expression that is used just once in a process specification can be used freely anywhere in the process specification. The reference is always to the single created element.

An elementName in a multiple-create expression can *only* be used within the attribute value assignments of the create expression (in the value expression on the right-hand side) to refer to a single instance of the entity that is created. Outside the create expression, it would be unclear which of the multiple created instances the name is meant to refer to, and the usage of the elementName is considered an error.

If a single-create expression is used in a for-each expression, it is de facto used to create multiple elements. Within the for-each body the reference is still to the single created element, but outside the for-each body the elementName cannot be used as such, for it would be unclear which created element it refers to. 

#### 3.2.2.3  Create expression as value expression

A create expression (both single and multiple) is the only type of expression in SN3 that functions both as a result expression and as a value expression. When used in a context where a value expression is expected, the create expression engenders the required result (creation of one or more new elements), but also returns the created element or elements as values that can be used in an encapsulating value expression (e.g. an update expression).

#### 3.2.2.4  Number of created elements in multiple-create

A multiple-create expression creates multiple elements, but the expression doesn’t specify how many. The number of created elements is decided at run-time; for this to happen, at least one of the attributes of the multiple-created element needs to be provided by an actor using an input expression, so that the actor decides how many elements are created. It is recommended, but not mandatory, that the input expression is part of the multiple-create expression (i.e., one of the attribute-value assignments). However, when the multiple-created element is finalized, at least one of its attributes *must* have been provided through an input expression.

#### 3.2.2.5  Finalization, and mandatory attributes in create expressions

The creation of a new instance of an entity as part of a process can be seen as a complex operation consisting of three stages: first the creation of the entity itself; then the assignment of values to the attributes of the entity, insofar as specified in the process; and the third step is called the finalization of the entity. Finalization is an artificial step which is automatically executed for a newly created entity after all assignments to its attributes that are prescribed in the process specification have been executed.

Finalization has various functional and technical implications, but in terms of SN3, the most important aspect of finalization is that this is the moment when any necessary checks on the entity are performed. When an entity is finalized, all mandatory attributes of the entity *must* have been assigned a value; also, all entity constraints specified for the entity and any of its attributes *must* be met.

### 3.2.3   Examples

***//Example 1***  
**"customer has ordered products"** \=  
  **one** NEW\_ORDER **in** ORDERS **is created with**:  
      date  \= **currentDate**()  
      BUYER \= CUSTOMER  
      LINES \= **"order lines"**

* *Single create result expression which assigns a value to three attributes of the entity ORDERS. The name ORDER can be used anywhere in the requirements specifications to refer to the specific instance that is created here.*

***//Example 2***  
**"order lines"** \=  
  **multiple** LINE **in** ORDER\_LINES **are created with**:  
      PRODUCT  \= **input** **from** CUSTOMER  
      number   \= **input** **from** CUSTOMER  
      delivery \= **if** **"**{LINE.number} **of** {LINE.PRODUCT} **are in stock"**  
                 **then** 'immediate'  
                 **else** 'deferred'

* *Multiple create result expression which creates multiple instances of the entity ORDER\_LINES (as many as the CUSTOMER chooses to provide), and assigns values to three attributes of each instance. For each instance, the value of the attribute delivery is determined based on the attributes PRODUCT and number of that instance.*

## 3.3   Update expressions {#3.3-update-expressions}

[⍐](#3-result-expressions) An update expression is used when the result of a requirement is that an attribute of an entity receives a new value.

### 3.3.1   Syntax

**updatedResult** **\= attributePath** "=" **valueExpression** **;**  
**attributePath** **\=** **pathNamepart**  **{** "." **pathNamepart** **}** "." **attributeName** **;**

 **\#**	**pathNamepart \= name**  *// upper case only*  
 **\#**	**attributeName \= name**  *// either upper case only, or lower case only*

### 3.3.2   Semantics and usage notes

An update expression assigns the result of a value expression (i.e., a value) to an attribute of a given entity.

The string of pathNameParts before the attributeName *must* evaluate to a single element or attribute. This requires that the first namepart in the path denotes a single element (and not a collection), and that all subsequent nameparts stand for a 1-1 or n-1 relationship.

The attributePath and valueExpression *must* be of the same or compatible types. The rules for type conversion (cf. [§ 4.20](#​4.20-calculations,-precision-and-types)) apply here, so that e.g. a numerical value can be assigned to an attribute of type text (but not the other way around). Note that if the value expression denotes a single value (i.e., not a collection), then the attributePath must also denote a single element or attribute.This requires that the attribute name stands for either a simple value or a 1-1 or n-1 relationship. 

### 3.3.3   Examples

***//Example 1***  
**"the leave of absence request has been evaluated automatically"** \=  
   REQUEST.evaluation \= **"automatic evaluation"**

**"automatic evaluation"** \=  
   **if** REQUEST.reason \= 'sick'  **then** 'automatic approval' **else**  
   **if** EMPLOYEE.days\_left \<= 0  **then** 'no days left'       **else**  
   **if** EMPLOYEE.days\_left \<= 10 **then** 'needs approval'       
   **else** 'plenty days left'

* *In this example, the attribute evaluation of the entity REQUEST is assigned the value resulting from the expression represented by the sentence “automatic evaluation”.*

***//Example 2***  
   **for** **the** RESIGNING\_EMPLOYEE **in** **"employee requesting termination"** **applies**:  
       RESIGNING\_EMPLOYEE.status           \= 'inactive'  
       RESIGNING\_EMPLOYEE.termination\_date \= **currentDate**()

* *The above construct contains two update expressions, and shows how multiple attributes of a single entity can be updated.*

## 3.4   Delete expressions {#3.4-delete-expressions}

[⍐](#3-result-expressions) A delete expression is used when the result of a requirement is that one or more elements of a given entity are deleted. We distinguish between outright or physical deletion on the one hand (when the record is removed from the database), and logical deletion on the other (when the record becomes invisible, but is marked as “archived” and remains in the database for auditing purposes).

### 3.4.1   Syntax

**deletedResult** **\=** **valueExpression** **(** "are" **|** "is" **)** **(** "deleted" **|** "archived" **)**  
                **\[** "from" **namePath** **\]** **;**

**namePath \= collectionName** **{** "." **attributeName** **} ;**

 **\#**	**collectionName \= name**  *// upper case only*  
 **\#**	**attributeName \= name**  *// either upper case only, or lower case only*

### 3.4.2   Semantics and usage notes

The value expression *must* refer to either a single element of, or a collection of elements of an entity defined in the domain model.

When the keyword `is deleted` is used, the value expression *must* refer to a single element. This may be a name that is defined as a single element, or a the-expression (see § [4.14](#​4.14​ -the-expressions)).

When the keyword `are deleted` is used, the value expression *must* refer to a collection. The size of the collection may be 0, 1, or greater than 1\. Note that if the collection is empty nothing is actually deleted, but this is not an error.

The optional from-clause indicates from which collection the element(s) is/are deleted. The type of the namePath *must* match the element or collection being deleted. When the type is a domain model collection, this information is implicit in the value expression and doesn’t need to be specified. The from-clause may also indicate a relational attribute: if this is the case, then the deleted element(s) itself isn’t (aren’t) deleted, but they are removed from the relation. For instance, “MARY is deleted from JOHN.CHILDREN” doesn’t remove either MARY or JOHN from the domain, but it severs the father-child relationship between them.

When the keyword `deleted` is used, the deleted element (or elements) is physically deleted from the DB, which means it no longer exists and cannot be accessed in any way. When the keyword `archived` is used, the element is only logically deleted. It remains in the DB, but is flagged as archived and is automatically ignored in all searches and filters. Note that once an element has been logically deleted, it cannot be physically deleted as well (i.e., not through a SMART Requirements process). If an archived element needs to be physically removed from the DB, this should be done directly on the DB. For more information about archived elements, see [§ 5.7](#5.7-technical-data-model-and-element-commits) for details.

When an element is deleted (physically or logically), the referential integrity of the data must be maintained. When an element X is removed, all references to this element, whether directly or via links that existed to it from other elements, become invalid. Note that constraints on the data may make a delete expression invalid: for instance, if teacher X is the sponsor of student Y and every student must have exactly one sponsor in the DB, then deleting X is not possible.

In order to prevent generation of applications where an element is updated or used after it is deleted, some special dependency rules apply to delete statements. A delete step itself has dependencies on publish steps of deleted elements, updates of deleted elements, and finally update steps of elements contained in deleted steps.

The dependencies for update steps also behave differently than usual so that they sometimes aren't dependent or are "reverse dependent" on delete steps \- i.e. the delete is dependent on the update because the dependency arrow is reversed. The left hand side of updates is never dependent on a delete. For instance “EMPLOYEE.name \= PERSON.name” should never be dependent on a “PERSON is deleted” statement. The right hand side of an update step is reverse dependent on direct deletes of elements it uses. A direct delete is a delete statement that deletes an element, but not by deleting from a containing collection, for instance “PERSON is deleted” is a direct delete of PERSON, but “PERSONS are deleted” is not. Note that deletion through an alias is also considered a direct delete, i.e. if ADAM.SPOUSE is EVE, then “ADAM.SPOUSE is deleted” is a direct delete of EVE.

### 3.4.3   Examples

***//Example 1***  
**"employee records are deleted when required by law" \=**  
   EMPLOYEES\[creation\_date \< **"legal expiry date"\] are deleted**

**"legal expiry date" \=**  
   **currentDate() \- 5 years**

* *In this example the value expression that represents the elements that are to be deleted is* **EMPLOYEES\[creation\_date \< "legal expiry date"\]***. This expression always results in a collection, so the keyword “are” is warranted.*

***//Example 2***  
**"the** {review\_year} **review record for** {EMPLOYEE} **is deleted"** \=  
   **the only** REVIEW\_RECORDS\[employee\_number \== EMPLOYEE.number  
                           **and** year \== review\_year\] **is archived**

* *In this example the value expression that represents the element that is to be deleted is a the-expression, which always results in a single element; so the keyword “is” is warranted.*

***//Example 3***  
**"**{THIS\_PRODUCT} **is removed from the lineup of** {THIS\_AD\_CAMPAIGN}**"** \=  
   THIS\_PRODUCT **is deleted** **from** THIS\_AD\_CAMPAIGN.FEATURED\_PRODUCTS

* *In this example the link that existed between the ad campaign THIS\_AD\_CAMPAIGN and the product THIS\_PRODUCT is removed. The product THIS\_PRODUCT itself is not deleted or archived: it remains in the DB.*

## 3.5   Simple conjunction (and expressions, implicit and) {#3.5-simple-conjunction-(and-expressions,-implicit-and)}

[⍐](#3-result-expressions) Result expressions can be conjoined using the keyword and, which means that both results are achieved. Also, the keyword and may be omitted if this improves readability (implicit and).

### 3.5.1   Syntax

 **\#	resultAndExpression** **\=** **resultExpression** "and" **resultExpression**   
 **\#**	                    **|** **resultExpression** **sequenceSeparator** **resultExpression** **;**

 **\# 	sequenceSeparator** \= *// one or more newlines with same indent level*

*Note: The above syntax rules are not part of the formal syntax of SN3. Formally, result and-expressions are handled by the same syntax rules as binary expressions: cf. [§ 4.6](#4.6​ -binary-expressions).*

### 3.5.2   Semantics and usage notes

When two result expressions are conjoined, this means that both results are achieved, in unspecified order.

When the `and` operator is left out, there has to be a newline between the expressions, and both expressions must have the same indent level. Note that even when the `and` is explicit, it is recommended, especially for result expressions, to place the two expressions on different lines, for the sake of readability.

### 3.5.3   Examples

  **"**{PERSON} **is old enough to drive on** {**currentDate**()}**"**  
  **"**{PERSON} **passed the driving test"**  
  **and**  
  **"license of** {PERSON} **has not been revoked"**  
  **"**{PERSON} **has no more than allowed alcohol level in blood"**

* *This example contains four conjoined requirements, where the conjunction between the 2nd and 3rd requirements is explicit, while the other two conjunctions are implicit.*

## 3.6   If-expressions (results) {#3.6-if-expressions-(results)}

[⍐](#3-result-expressions) A (result) if-expression is used when the requirement is for a result to be conditionally achieved. Either the result in the then clause is achieved, or the result in the else clause (if present) is achieved; or, if there is no else clause, no result may be achieved.

Note that an if-expression can be either a value expression or a result expression, depending on whether the *then* (and *else*) clause(s) contain value expressions or result expressions. Value if-expressions are described in [§ 4.17](#heading=h.7tkim6lqj6it).

### 3.6.1   Syntax

 **\#**	**resultIfExpression** \= "if" **condition**   
 **\#**	                     "then" **resultExpression**  
 **\#	                     \[** "else" **resultExpression \]** **;**

 **\#	condition** \= **valueExpression** **;**

*Note: The above syntax rules are not part of the formal syntax of SN3. Formally, result if-expressions are handled by the same syntax rules as value if-expressions: cf. [§ 4.17](#heading=h.7tkim6lqj6it).*

### 3.6.2   Semantics and usage notes

If the if-expression is a result expression, both the then-clause and the else-clause (if present) *must* be result expressions.

The value expression in the condition *must* be of Boolean type. Also, it *must* have a value of either `true` or `false` (that is, a null or empty value, as in a Boolean attribute that has not been assigned a value, is not allowed).

In nested if-expressions, if the attachment of an else-clause cannot be derived from the formatting (indentation), then the else-clause is presumed to belong with the nearest preceding if-clause (that doesn’t have an else yet).

Under specific circumstances, a result if-expression in SN3 may be interpreted as a kind of while-loop. This has to do with dependencies: if the condition of the if-expression *depends on* the results in the then-branch, then the if-expression is interpreted as requiring the production of the then-branch result *as long as* the condition is true; then, when the condition becomes false, the else branch (if present) is evaluated. (A similar reasoning applies if the condition is dependent on the else branch; the condition may not be dependent on both branches.)

### 3.6.3   Examples

***//Example 1***  
   **if** **"the requesting user already has a profile"**  
   **then**  
       **"the profile of the requesting user is updated"**  
   **else**  
       **"a new profile is created for the requesting user"**

* *This example shows an if expression that, based on the definition of the sentences in the* then *and* else *clauses, is a result expression. This means that depending on the condition, either the one or the other result is achieved.*

***//Example 2***  
   **if** A **then** **if** B **then** C **else** D

* *In this example, without indentation or parentheses, it is ambiguous whether the else is intended to belong with the first or the second if. In that case, the else is presumed to apply to the nearest (i.e. the second) if.*  
  *Note that this kind of ambiguity in a SMART Requirements specification is bad practice, and should be avoided by using indentation or parentheses.*

## 3.7   For-each expressions (results) {#3.7-for-each-expressions-(results)}

[⍐](#3-result-expressions) A for-each (result) expression is used when the requirement is for a result to be achieved for each of a collection of elements.

A for-each expression can be either a value expression or a result expression, depending on the enclosed expression. For-each (value) expressions are described in [§ 4.18](#​4.18​ -for-each-expression-\(values\)).

### 3.7.1   Syntax

 **\# 	resultForEachExpression** **\=**   
 **\#** 	    "for each" **elementName** "in" **\[** "numerous" **\]** **valueExpression** "applies:"  
 **\#** 	    **bodySeparator**  
 **\# 	    resultExpression** **;**

 **\#	elementName \= name**  *// upper case only*  
 **\# 	bodySeparator** \= *// one or more newlines with increase of indent level*

*Note: The above syntax rules are not part of the formal syntax of SN3. Formally, result for-each expressions are handled by the same syntax rules as value for-each expressions: cf. [§ 4.18](#​4.18​ -for-each-expression-\(values\)).*

### 3.7.2   Semantics and usage notes

The valueExpression *must* result in a collection, so that the result is achieved for each element in the collection, represented by the name elementName. If the size of the collection is 0, then no results are achieved.

The keyword `numerous`, when present, has an effect on how the resulting code is generated, and is intended to be used when the collection defined by the valueExpression is large. It has no effect on the meaning of the for-each expression.

Normally, the elementName is intended to be used in the enclosed expression, but this is not enforced. If the elementName is not used, a warning will result.

### 3.7.3   Examples

   **for each** CUSTOMER **in "customers who have placed an order in the past month" applies:**  
       **"**{CUSTOMER} **has received an invoice"**

* *Leads to as many results (invoices) as there are customers who placed an order in the last month.*

## 3.8   For expressions (results) {#3.8-for-expressions-(results)}

[⍐](#3-result-expressions) A for (result) expression is used when the requirement is for a result to be achieved for a single named element.

Note that a for expression can be either a value expression or a result expression, depending on the enclosed expression. For (value) expressions are described in [§ 4.19](#​4.19​ -for-expression-\(values\)).

### 3.8.1   Syntax

 **\# 	forExpression** **\=**   
 **\#** 	    "for" **name** "=" **valueExpression** **{** "," **name** "=" **valueExpression** **}**  
 **\#** 	    "applies:"  
 **\#** 	    **bodySeparator**  
 **\#** 	    **resultExpression** **;**

 **\# 	bodySeparator** \= *// one or more newlines with increase of indent level*

*Note: The above syntax rules are not part of the formal syntax of SN3. Formally, result for expressions are handled by the same syntax rules as value for expressions: cf. [§ 4.19](#​4.19​ -for-expression-\(values\)).*

### 3.8.2   Semantics and usage notes

If the keyword `the only` is used, then the valueExpression *must* result in a collection of size 1\.

In a for result expression, the keyword `applies` is mandatory.

Normally, the elementName is intended to be used in the enclosed expression, but this is not enforced. If the elementName is not used, a warning will result.

### 3.8.3   Examples

   **for** APPROVING\_MANAGER \= **"approving manager of employee" applies:**  
       **"**{APPROVING\_MANAGER} **receives printed confirmation of request"**  
       **and**  
       APPROVING\_MANAGER.work\_items \= APPROVING\_MANAGER.work\_items \+ 1

* *This expression specifies one result that is achieved for this manager.*

# 

# **​4​   Value expressions** {#​4​ -value-expressions}

[⍐](#1.3-contents-of-this-document)

## 4.1   Expressions {#4.1-expressions}

[⍐](#​4​ -value-expressions) Strictly speaking, as mentioned in chapter 1, the syntax of SN3 is overly permissive. The most prominent example of this is in the definition of expressions: in the syntax section below, we see that valueExpressions and resultExpressions are formally reduced to just expressions. So even though in other syntax sections we have stated that specifically valueExpressions, or alternatively resultExpressions, are expected in certain contexts, in the end the syntax allows any kind of expression anywhere. Consider for instance:

 **\# 	resultForEachExpression** **\=**   
 **\#** 	    "for each" **elementName** "in" **valueExpression** "applies:"  
 **\# 	    resultExpression** **;**

This rule suggests that a valueExpression in the body of the result for-each expression (after “applies:”) is syntactically wrong, which conceptually is indeed the case, but formally, according to the EBNF rules, it is not wrong. Instead, in the definition of SN3, other rules \- mostly semantic \- are specified to make sure this is flagged as wrong. We will not pursue this matter here, other than to say this is a design choice informed by parsing considerations.

It is important to keep this in mind when reading the syntax rules: wherever the syntax rules say a valueExpression or a resultExpression is expected, this is intended *informatively*. The formal syntax allows both kinds, and *semantic* rules make the actual distinction.

### 4.1.1   Syntax

**resultExpression** **\=** **expression** ;  
**valueExpression** **\=** **expression** ;

**expression** \=   
 	*// value expressions only*  
   **literal**  
   **|** **name**  
   **|** **unaryExpression**  
   **|** **binaryExpression**  
   **|** **betweenExpression**  
   **|** **listExpression**  
   **|** **tupleExpression**  
   **|** **inputExpression**  
   **|** **attributeExpression**  
   **|** **filterExpression**  
   **|** **sortExpression**  
   **|** **theExpression**  
   **|** **functionExpression**  
 	*// both value and result expressions*  
   **|** **implicitAndExpression**  
   **|** **ifExpression**  
   **|** **forEachExpression**  
   **|** **forTheExpression**  
 	*// result expressions only*  
   **|** **createdResult**  
   **|** **updatedResult**  
   **|** **deletedResult**  
 	*// general*  
   **|** **sentenceReference**  
   **|** "(" **expression** ")"  
   **;**

Of the above list, the three marked “result expressions only” are discussed in [Ch. 3](#3-result-expressions), as are the result expression variants of the four marked “both value and result expressions”. From the “general” subsection, sentence references are discussed in [§ 2.6](#2.6-sentence-references), and the use of parentheses in expressions is discussed in the following section on operator precedence. All the other expression types are described in sections 4.3 and lower.

## ​4.2​   Parentheses and operator precedence {#​4.2​ -parentheses-and-operator-precedence}

[⍐](#​4​ -value-expressions) Operator precedence in SN3 follows the general rules that are common in mathematics and computer programming, also known as [PEMDAS](https://en.wikipedia.org/wiki/Order_of_operations). The binary operators ([§ 4.6](#4.6​ -binary-expressions)) are presented in this document in order of precedence, i.e., the operators that are shown first have higher precedence and are therefore evaluated first. The unary operators ([§ 4.8](#4.5-unary-expressions)) have specific precedence rules, and as a group have higher precedence than the binary operators.

Since the precedence rules affect more than just the unary and binary operators, the following list shows the order of precedence (high to low) of all expressions in SN3 for which this is relevant.

1. Attribute expressions ([§ 4.11](#4.11​-attribute-expressions)), filter expressions ([§ 4.12](#​4.12​ -filter-expressions)), sort expressions ([§ 4.13](#​4.13​ -sort-expressions))  
2. Unary operators `old` and `current` ([§ 4.5](#4.5-unary-expressions))  
3. The-expressions ([§ 4.14](#​4.14​ -the-expressions))  
4. Deleted expressions ([§ 3.4](#3.4-delete-expressions))  
5. Unary postfix operators `exists` and `does not exist` ([§ 4.5](#4.5-unary-expressions))  
6. Other unary prefix operators (except `old` and `current`) ([§ 4.5](#4.5-unary-expressions))  
7. Binary expressions (in the order of the paragraph) ([§ 4.6](#4.6​ -binary-expressions))  
   Note that the precedence of between-expressions ([§ 4.7](#4.7-between-expressions)) is directly above that of the binary relational expressions.

As formalised in the EBNF rules in § 4.1.1 above, any expression between parentheses is itself an expression with the same value or meaning as the original expression. It follows that, as is common in mathematics and computer programming, the parentheses override the general rules for operator precedence. As mentioned in [§ 2.8](#2.8-formatting:-indentation-&-newlines), formatting with newlines and indentation also overrides the precedence rules.

## 4.3   Literals {#4.3-literals}

[⍐](#​4​ -value-expressions) A literal is a value of any simple type, written out; so for instance, an integer or decimal number, a Boolean value (`true` or `false`), or a string value.

### 4.3.1   Syntax

**literal** **\=** **integerLiteral** **|** **decimalLiteral** **|** **booleanLiteral** **|** **stringLiteral**  
        **|** **dateLiteral** **|** **timeLiteral** **|** **datetimeLiteral** **|** **periodLiteral**   
        **|** "undefined" **|** "empty" **;**

**integerLiteral** **\=** \['-'\]\[0**\-**9\]+ **;**  
**decimalLiteral** **\=** \['-'\]\[0**\-**9\]**\***.\[0**\-**9\]+ **;**  
**booleanLiteral** **\=** 'true' **|** 'false' **;**

**stringLiteral** **\=** "'" **{** **stringPart** **|** **placeholder** **}** "'" **;**  
**stringPart** **\=** \[^'\]+ **;**  
**placeholder** **\=** "{" **valueExpression** "}" **;**

**dateLiteral** **\=** **yearLiteral** "-" **monthLiteral** "-" **dayLiteral** **;**  
  *// (\* ^\\d{4}\\-(0?\[1-9\]|1\[012\])\\-(0?\[1-9\]|\[12\]\[0-9\]|3\[01\])$ \*)*  
**yearLiteral** **\=** *// any four-digit number*  
**monthLiteral** **\=** *// any integer from 1 up to and including 12,*   
               *// optionally left-padded with a 0 to two positions*  
**dayLiteral** **\=** *// any integer from 1 up to and including 31,*   
             *// optionally left-padded with a 0 to two positions*  
**timeLiteral** **\=** **hoursLiteral** ":" **minutesLiteral**   
              \[ ":" **secondsLiteral** \[ ":" **millisecondsLiteral** \] \] **;**  
  *// (\* ^(?:(?:(\[01\]?\\d|2\[0-3\]):)?(\[0-5\]?\\d):)?(\[0-5\]?\\d)$ ; \*)*  
**hoursLiteral** **\=** *// any integer from 0 up to and including 23,*   
               *// left-padded with a 0 to two positions*  
**minutesLiteral** **\=** *// any integer from 0 up to and including 59,*   
                 *// left-padded with a 0 to two positions*  
**secondsLiteral** **\=** *// same as minutesLiteral*  
**millisecondsLiteral** **\=** *// any integer from 0 up to and including 999,*   
                      *// left-padded with 0’s to three positions*  
**datetimeLiteral** **\=** **dateLiteral** \[ **timeLiteral** \] **;**  
**periodLiteral** **\=** \[ **integerLiteral** " year" \["s"\] \] \[" "\]  
                \[ **integerLiteral** " month" \["s"\] \] \[" "\]  
                \[ **integerLiteral** " week" \["s"\] \] \[" "\]  
                \[ **integerLiteral** " day" \["s"\] \] \[" "\]  
                \[ **integerLiteral** " hour" \["s"\] \] \[" "\]  
                \[ **integerLiteral** " minute" \["s"\] \] \[" "\]  
                \[ **integerLiteral** " second" \["s"\] \] \[" "\]  
                \[ **integerLiteral** " millisecond" \["s"\] \] **;**

### 4.3.2   Semantics and usage notes

In a decimal number literal, the integer part (digits to the left of the period) may be omitted. When omitted the integer part is taken to be `0`, so `.25` is equivalent to `0.25`.

The decimal separator for number literals in SN3 is always a period. Thousands separators are not used in number literals.

A string literal can contain placeholders. These are values that are calculated when the string literal is evaluated. The placeholder may be any type of expression, and will automatically be converted to a string for inclusion in the string literal. The characters `'`, `\`, `{`, and `}` are special characters and need to be escaped (using the escape character `\`) if they must be part of the string. Some character sequences have special meaning: for instance, `\n` is a newline character and `\t` is a tab.

There are two special literals, `undefined` and `empty`. The literal `undefined` corresponds to the concept of NULL as defined in the SQL ANSI standard: it is not a value, but the absence of a value, for any data type. Note that an equality check “`x == undefined`” would always return `false` for any x, even if x is in fact undefined: for this reason, it should not be used. To check for attributes that have no value, the exists operator should be used (“`x does not exist`” is `true` if x is undefined). It is possible to set a value to undefined through an Update expression (“`x = undefined`”).

Where the literal value `undefined` can be used for any data type, the value `empty` is reserved for referring to empty collections, empty lists and empty strings. To understand the difference with `undefined`, consider the following example: `PERSON.middle_name = empty` means that PERSON has no middle name; `PERSON.middle_name = undefined` means that it is unknown whether PERSON has a middle name or not. Note that an empty list can also be represented by `[]`, and an empty string by `''`. It is not possible to say that a number, boolean or date value is `empty`.

Date literals are defined by the regular expression as YYYY-MM-DD, where a leading zero of the month and/or day can be omitted. Time literals are defined as HH:mm:ss:SSS; leading zeroes may not be omitted in any of the constituents, but the seconds and milliseconds (and the associated operators) are optional. If omitted, they are assumed to be 00:00. A datetime literal is a date optionally followed by a time, where the time is assumed to be 00:00:00:00 if omitted.

A period literal contains at least one of the constituents listed for it in the syntax. Between two constituents there must always be at least one space character. Note that SN3 is not interested in linguistic correctness of singular/plural distinctions in periods: both 1 years and 9 year are accepted as correct literals.

### 4.3.3   Examples

   1  
   3.14  
   .3333  
   true  
   false  
   empty  
   'A text without placeholders.'  
   'Another text with a placeholder {1\+3} which is converted to 4.'

* *In the last example, the placeholder {1+3} will be replaced by its value, 4, which is automatically converted to a string in the process.*

## ​4.4  ​Names {#​4.4-​names}

[⍐](#​4​ -value-expressions) Names are used to directly refer to an element or an attribute.

### 4.4.1   Syntax

 **\#	name** **\=** \[A-Za-z\]\[A-Za-z0-9\_\]**\* ;**

### 4.4.2   Semantics and usage notes

Names are used to refer to either an element (such as an instance of an entity), or to an attribute.

When referring to an element, it is possible to define a new name for an element, and to refer to that element by this newly defined name. When referring to an attribute, it is only possible to refer to an existing attribute.

An attribute can only be referred to by just its name when the entity is clear from the context, which in practice is only in create expressions and filter expressions; otherwise an attribute expression must be used (see [§ 4.11](#4.11​-attribute-expressions)).

As a convention, names are written in upper case when referring to an element or entity, and in lower case when referring to an attribute. This is however not always enforced in the language.

### 4.4.3   Examples

**results in**:  
    **"employee has requested leave of absence"**  
    **if**   **"**{EMPLOYEE} **is currently old enough"**  
    **then** **"manager has approved the request"**

**"employee has requested leave of absence"** \=  
    **one** REQUEST **in** REQUESTS **is created with**:  
        start  \=          **input** **from** EMPLOYEE  
        end    \= **optional** **input** **from** EMPLOYEE  
        reason \=          **input** **from** EMPLOYEE

**"{PERSON} is currently old enough" \=**  
    **"{PERSON} is old enough on {currentDate()}"**

**"manager has approved the request"** \=  
    REQUEST.approved \= **input** **from** MANAGER  
                       **based on** {REQUEST.start, REQUEST.end, REQUEST.reason,  
                           EMPLOYEE.name}

* *In the above example, the orange highlights show where a name is used to assign an identifying name to an element, so that it can be reused later. There are examples in create expressions, input expressions, and parameters in sentence definitions. The green highlights show where these names are then (re)used. Note also that REQUESTS in the create expression is a reuse, this is the name of an entity that is defined in the domain model. The blue highlights show where attribute names are used; these are all defined in the domain model.*  
* *Note that the three uses of EMPLOYEE with orange highlights in the input expression all refer to the same employee, so strictly speaking they can’t all be defining a new name. Actor names in input expressions are a special case where identification of actors is concerned; see [§ 4.10](#​4.10​ -input-expressions) for details.*

## 4.5   Unary expressions {#4.5-unary-expressions}

[⍐](#​4​ -value-expressions) Unary expressions are expressions where a value is combined with a unary operator to produce a new value.

### ​4.5.1​   Syntax

**unaryExpression** \= **(** **unaryPrefixOperator** **valueExpression** **)**  
                **|** **(** **valueExpression** **unaryPostfixOperator** **) ;**

**unaryPrefixOperator** **\=** "-" **|** "not" **|** "old" **|** "current" **|** "published" **;**  
**unaryPostfixOperator** **\=** "exists" **|** "does not exist" **;**

### 4.5.2   Semantics and usage notes

All unary operators require a separator (at least one space character) between the operator and operand(s).

The operators are described below. In this section, examples are given immediately after the descriptions (if needed).

For operator precedence, see [§ 4.2](#​4.2​ -parentheses-and-operator-precedence).

#### 4.5.2.1   Unary prefix operators

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `- x` | num → num | Results in the negated value of x. If x is `undefined`, the result is also `undefined`. Note that negative numeric literals (e.g. \-3) are written without separator (no space between \- and 3): this is not the same thing as the unary operator \-. |
| `not x` | bool → bool | Results in the inverse of x. If x is `undefined`, the result is also `undefined`. |
| `old x` | expr → any | Applied to a value expression x, this operator ensures that the expression is evaluated as early as possible in the process; see also below. |
| `current x` | expr → any | Applied to a value expression x, this operator states that the evaluation of that expression should be done independently of other expressions; see also below. |
| `published x` | expr → any | Applied to a value expression x, this operator states that the evaluation of that expression should be done after the publish step of x; see also below. |

#### 4.5.2.2   Unary postfix operators

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `x exists` | any → bool | If the value is a collection, this results in true if the collection contains at least one element, false otherwise. If the value is not a collection, this results in true if the value is not undefined; false otherwise. |
| `x does not exist` | any → bool | Inverse of x exists; equivalent to not ( x exists ). |

 

#### 4.5.2.3 Notes about current and old

The unary operators **current** and **old** are unique to SN3, and have an effect on the dependencies of the expressions to which the operators are applied, as mentioned above. The difference between the two can be understood as follows.

	x1 \= y \+ z  
	x2 \= `old` y \+ z  
	x3 \= `current` y \+ z

* When calculating the value of x1, any dependencies resulting from the evaluations of y and z apply. As a result, if the value of y is changed at some point in the process, then the changed value of y is the one used in the calculation of x1.  
* When calculating the value of x2, the value that y had before any changes were made to it is used. If the value of y has been changed at some point in the process, this guarantees that the calculation of x2 will not use the changed value but rather the original (old) one.  
* When calculating the value of x3, any dependencies that would normally apply to the evaluation of y are ignored. If the value of y has been changed at some point in the process, then the calculation of x3 might use either the old or the new value of y, depending on other dependencies (e.g. the dependencies resulting from the expression z).

The operators old and current can apply to the following types of values.

* Basic attributes: when applied to a basic attribute, the operator impacts the effect of updates on this attribute.  
* Relational attribute: when applied to a relational attribute, the operator impacts the effect of updates to this relational attribute, i.e. of adding or removing related elements.  
* Entity collections: when applied to an entity collection, the operator impacts the effect of creation into or deletion from the entity collection.

The operators `old` and `current` can be applied to the following expressions.

* Attribute expressions: applied to an attribute expression `A.B.C.x`, the operator refers to the value of the last constituent of the expression, i.e. x (‘*the old (or current) x of A.B.C*’). Any dependencies of `A.B.C` do apply: therefore it does not signify ‘*the old x of the old C of A.B*’ or anything like that. This also applies when the attribute expression is followed by a filter.  
* Symbol expressions that are normalised to attribute expressions: same as above. An example of this kind of expression would be `ORDERS[old attr1 == 0]`.  
* Symbol expressions that refer to entity collections: applied to an expression such as ORDERS, as in `for the first ORDER in old ORDERS applies`, the operator is used to refer to this collection before any elements are added to it or deleted from it.  
* Note that this also applies to filter expressions: in other words, in `old ORDERS[size > 100]`, the operator `old` applies to the entity collection `ORDERS`, not the attribute `size`.

The operators `old` and `current` *cannot* be applied to any other types of expression. Note also that when the keyword `old` is applied to an attribute expression of which the left-hand side is a created symbol (e.g. `old NEW_ORDER.value`), then the keyword makes no sense and is *not allowed*. Keyword `current` however *can* be used in this capacity. The operator `published` can only be applied to entities, as only these have a publish step.

## 4.6​   Binary expressions {#4.6​ -binary-expressions}

[⍐](#​4​ -value-expressions) Binary expressions are expressions where two values are combined with an operator to produce a new value. The list of operators below is ordered from high to low precedence: see [§ 4.2](#​4.2​ -parentheses-and-operator-precedence) for details.

### ​4.6.1​   Syntax {#​4.6.1​ -syntax}

**binaryExpression** **\=** **expression** **binaryOperator** **expression** **;**  
**binaryOperator** **\=** **orOperator** **|** **andOperator** **|** **membershipOperator**   
               **|** **relationalOperator** **|** **equalityOperator** **|** **additiveOperator**   
               **|** **multiplicativeOperator** **|** **powerOperator** **;**  
**powerOperator** **\=** "^" **;**  
**multiplicativeOperator** **\=** "\*" **|** "/" **|** "mod" **|** "div" **;**  
**additiveOperator** **\=** "+" **|** "-" **;**  
**relationalOperator** **\=** "\<" **|** "\<=" **|** "\>" **|** "\>=" **;**  
**membershipOperator** **\=** "in" **|** "contains" **|** "intersects" **;**  
**equalityOperator** **\=** "==" **|** "\<\>" **|** "like" **;**  
**andOperator** **\=** "and" **;**  
**orOperator** **\=** "or" **;**

### 4.6.2   Semantics and usage notes

All operators require a separator (at least one space character) between the operator and operand(s).

The operators are described below. In this section, examples are given immediately after the descriptions (if needed).

Note that although the formal syntax for binary expressions specifies that any type of expression is allowed, in practice most operators work only with value expressions, and not with result expressions. In all descriptions below, only value expressions are allowed unless explicitly stated otherwise.

For operator precedence, see [§ 4.2](#​4.2​ -parentheses-and-operator-precedence). 

#### 4.6.2.1   Power operator

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `x ^ y` | number, number → number | Result in x to the power y. Decimals and negative numbers are allowed for both x and y. When both x and y are integers and y is positive, the result is an integer; in all other cases the result is a decimal. |

#### 4.6.2.2   Multiplicative operators

Multiplicative operators can only be used with numerical values; the rules for number reconciliation apply (see [§ 4.20](#​4.20-calculations,-precision-and-types)), but other implicit type conversion rules do not apply. Note that mod and div allow only integer operands.

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `x * y` | number, number → number | Regular mathematical multiplication. |
|  | period, integer \-\> period | Multiplies all components of the period by the integer number. |
| `x / y` | number, number → decimal | Regular mathematical division. The second operator y *must* be non-zero.  Note that the result is always a decimal number. |
| `x div y` | integer, integer → integer | Whole-number division: equivalent to round-down of `x / y`. For example: `10 div 3 == 3` The second operator y *must* be non-zero. |
| `x mod y` | integer, integer → integer | Remainder of whole-number division. Equivalent to:       `x - ((x div y) * y)` For example: `10 mod 3 == 1` The second operator y *must* be non-zero. |

#### 4.6.2.3   Additive operators

Additive operators can only be used with specific combinations of operand types. The allowed combinations are listed in the table below; the implicit type conversion rules of [§ 4.20](#​4.20-calculations,-precision-and-types) also apply.

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `x + y` | number, number → number | Normal mathematical addition of x and y. |
|  | text, text → text | Concatenation of x and y. |
|  | date, time → datetime | Combination of a date and a time into a datetime. Operands must be in this order. |
|  | date, period → date | Adding a period to a date. E.g.  **to\_date**('2022-09-21') \+ **to\_period**('2 days') \== **to\_date**('2022-09-23') |
|  | datetime, period → datetime | Same as date, period → date but for datetime values. |
|  | collection, element → collection | Addition of an element to a collection. The element *must* be of compatible type for the collection. |
|  | number, text → text | When a number is added to a text, irrespective of the order of the operands, the number is appended to the text, as if it were a text itself. See also [§ 4.20.1.4](#4.20.1.4-operations-with-text). |
| `x - y` | number, number → number | Normal mathematical subtraction. |
|  | date, period → date | Subtracting a period from a date. E.g. **to\_date**('2022-09-23') \- **to\_period**('2 days') \== **to\_date**('2022-09-21') |
|  | datetime, period → datetime | Same as date, period → date but for datetime values. |
|  | collection, element → collection | Removal of an element from a collection. |

#### 4.6.2.4   Equality operators

The general rules for implicit type conversion do not apply for equality operators. Both operands *must* be of the same type, except that integer and decimal numbers can be compared to each other.

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `x == y` | any, any → bool | Result is `true` if the value of x is equal to the value of y; `false` otherwise. |
|  | text, text → bool | Result is `true` if both strings are exactly the same; `false` otherwise. This comparison is case-sensitive. |
|  | num, num → bool | Result is `true` if the value of x is equal to the value of y; `false` otherwise. When integers and decimals are compared, the integer is taken to be equivalent to a decimal with only zeros in its decimal part. |
|  | Bool, Bool → bool | Result is `true` if x and y are both `true`, or both `false`; `false` otherwise. |
|  | (date/time/ datetime), (date/ time/datetime) → bool | Both operands have to be of the same type: times can only be compared to times, dates to dates, and datetimes to datetimes. |
|  | period, period  → bool | Number of years and months must be the same, if present; for lower constituents, the normalised periods are compared, so that e.g. `24 hours == 1 day` → `true`; see [§ 4.21.3](#4.21.3-normalization-of-periods) for details. |
|  | tuple, tuple → bool | Two tuples are equal if they have the same key-value pairs, with the same keys and the same values, in the same order. |
|  | enum, enum → bool | Result is `true` if the value of x is equal to the value of y; `false` otherwise. |
|  | Collection, Collection → bool | Two collections are equal if they contain the same elements, irrespective of ordering. |
|  | \- | In all cases, if x and/or y are `undefined`, the result is `undefined`, i.e., neither `true` nor `false` . |
| `x <> y` | any, any → bool | Result is `true` if the value x is not equal to the value of y; `false` otherwise. Equivalent to not(x \== y). All type-specific comments given for x \== y apply. |
| `x like y` | text, text → bool | Applies only to text values, where the second operator may contain wildcards. The wildcard characters are \_ for a single character, and % for a string of any number of characters (i.e. 0 or more). Both wildcard characters can be escaped with a \\. Result is `true` if x matches the wildcard string y; `false` otherwise. If y doesn’t contain wildcards, this is equivalent to x \== y. For example: `'John'      like 'Jo%' 'John'      like 'Jo__' 'Jonathan'  like 'Jo%an'` |

#### 4.6.2.5   Relational operators {#4.6.2.5-relational-operators}

Relational operators can be used with the following types: text, number, date, time, datetime. Periods can be compared as long as the month and year constituents are 0; otherwise they *cannot* be compared. All other types *cannot* be compared.

The general rules for implicit type conversion do not apply for relational operators. Both operands *must* be of the same type, except that integer and decimal numbers can be compared to each other.

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `x < y` | text, text → bool | Result is `true` if x comes before y if they are sorted (see [§ 4.21.1](#4.21.1-sorting-of-text-strings) on sorting order for strings); `false` otherwise. |
|  | num, num → bool | Result is `true` if x is smaller than y; `false`otherwise. When integers and decimals are compared, the integer is taken to be equivalent to a decimal with only zeros in its decimal part. |
|  | (date/time/ datetime), (date/ time/datetime) → bool | Result is `true` if x is an earlier moment in time than y; `false` otherwise. Both operands have to be of the same type: times can only be compared to times, dates to dates, and datetimes to datetimes. |
|  | period, period → bool | Can only be compared if the month and year constituents of both operands are 0\. The expression compares normalised versions of the two operands, so that e.g. `25 hours < 1 day` → `false`; see [§ 4.21.3](#4.21.3-normalization-of-periods) for details. |
|  | \- | In all cases, if x and/or y are `undefined`, the result is `undefined`, i.e., neither `true` nor `false`. |
| `x <= y` | (type), (type) → bool | Result is `true` if x comes before or is smaller/earlier, or equal compared to y; `false` otherwise. All type-specific comments given for x \< y apply. |
| `x > y` | (type), (type) → bool | Result is `true` if x comes after or is greater/later compared to y; `false` otherwise. All type-specific comments given for x \< y apply. |
| `x >= y` | (type), (type) → bool | Result is `true` if x comes after or is greater/later, or equal compared to y; `false` otherwise. All type-specific comments given for x \< y apply. |

See also the between-expressions ([§ 4.7](#4.7-between-expressions)), which make use of the relational operators in a ternary expression.

#### 4.6.2.6   Membership operators

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `x in y` | any, coll → bool | Result is `true` if the value x occurs in collection y, `false` otherwise. The collection y *must* be a collection of elements of the type of x. If x and/or y are `undefined`, the result is `undefined`. |
| `x contains y` | coll, any → bool | Result is `true` if the value y occurs in collection x, `false` otherwise. Equivalent to y in x. The collection x *must* be a collection of elements of the type of y. If x and/or y are `undefined`, the result is `undefined`. |
| `x intersects y` | coll, coll → bool | Result is `true` if there is at least one element from either collection that also occurs in the other collection; `false` otherwise. If x and/or y are `undefined`, the result is `undefined`. |

#### 4.6.2.7   Or and And operators

| Operator | Input → output  | Description |
| :---- | :---- | :---- |
| `x or y` | bool, bool → bool | Result is `true` if one or both operands are true; `false` if both operands are false; `undefined` otherwise. |
| `x and y` | bool, bool → bool | Result is `true` if both operands are true; `false` if one or both of the operands are false; `undefined` otherwise. Note that “and” is also used as a conjunction between two result expressions, see [§ 3.5](#3.5-simple-conjunction-\(and-expressions,-implicit-and\)).The and operator may be omitted: this construct, the implicit-and expression, is discussed in [§ 4.16](#4.16-implicit-and-expressions). |

## 4.7   Between-expressions {#4.7-between-expressions}

[⍐](#​4​ -value-expressions) A between-expression is a Boolean-valued ternary expression allowing to check whether one value is between two others, but written with two explicit operators. A between-expression like a \< x \< b is shorthand for a \< x **and** x \< b.

### 4.7.1   Syntax

**betweenExpression** **\=** **valueExpression** **relationalOperator** **valueExpression**  
                    **relationalOperator** **valueExpression** **;**

 **\#	relationalOperator** **\=** "\<" **|** "\<=" **|** "\>" **|** "\>=" **;** *// (cf. [§ 4.6.1](#​4.6.1​ -syntax))*

### 4.7.2   Semantics and usage notes

In a between expression, both relational operators *must* “point in the same direction”: i.e. \< and \<= can be used together in one expression, but \< and \>, or \> and \<= cannot. 

Between expressions can be used with the same data types as relational operators; the same remarks apply as in [§4.6.2.3](#4.6.2.5-relational-operators).

In terms of precedence, between-expressions are below the binary equality operators and above the binary relational operators.

### 4.7.3   Examples

   **if "minimum for {year}" \< "salary of {PERSON} in {year}" \<= "maximum for {year}"**  
   **then**  
       **"regular bonus calculation is applied to salary of {PERSON} for {year}"**

* *Example of usage of between expression.*

## 4.8  ​ List expressions {#4.8-​ list-expressions}

[⍐](#​4​ -value-expressions) List expressions are expressions that consist of zero or more values of the same type in a certain order.

### ​4.8.1​   Syntax

**listExpression** **\=** "\[" **\[** **valueExpression** **{** "," **valueExpression** **}** **\]** "\]" **;**

### 4.8.2   Semantics and usage notes

Lists can have any length. The elements of a list can have any value, as long as all values in the list are of the same type. Lists are ordered as given.

One of the things lists can be used for is to specify an ordered collection of explicit values for e.g. a drop-down in an input field.

### ​4.8.3​   Examples

    \[3, 1, 10, 3\]  
    \['1st item', '2nd item', '3rd item'\]  
    \[ FATHER.age, MOTHER.age, SPOUSE.age, **round**(**"average age of** {CHILDREN}**"**) \]  
    \[\]

* *Some examples of list expressions.*

## 4.9​   Tuple expressions {#4.9​ -tuple-expressions}

[⍐](#​4​ -value-expressions) Tuple expressions are used to represent freely configurable typed data structures. These are called tuples in SN3, and are defined as ordered collections of one or more key-value pairs. SN3 tuples are very similar to JSON data structures.

### ​4.9.1   Syntax

**tupleExpression** **\=** "{" **keyValuePair** **{** "," **keyValuePair** **}** "}" **;**  
**keyValuePair** **\=** **\[** **tupleKey** ":" **\]** **tupleValue** **;**  
**tupleKey     \=** **attributeName** **;**  
**tupleValue   \=** **valueExpression** **;**

 **\# 	attributeName** \= **name** **|** **simpleStringLiteral** 

### 4.9.2   Semantics and usage notes

A tuple expression consists of at least one key-value pair.

The keys in a tuple expression *must* be unique.

A key-value pair consists of a key (a name) and a value. The key can be omitted if it can be derived from the expression representing the value (e.g., the attribute name in an attribute expression; see below for details). In principle the key should be thought of as a string, but the enclosing quotes can be omitted if the name string contains no spaces.

While tuple itself is a datatype, we also speak of the type of a tuple expression, which we call the tuple-type. The tuple-type of a tuple expression is defined by the collection of its keys and the collection of the types of its values. The ordering of the pairs is relevant: if two tuples have the same keys but defined in a different order, then they are of different types, even if the values have the same types. This definition is not recursive: if one of the values of a tuple is itself a tuple, then the keys of the embedded tuple are not part of the tuple-type of the enclosing tuple.

The tuple-type is relevant in collections: two tuples can be combined in a collection or list if and only if they are of the same tuple-type.

Note that values in a tuple can be accessed through attribute expressions (see [§ 4.11](#4.11​-attribute-expressions)).

### 4.9.3   Derivation of tuple keys from value expressions

When the key in a key-value pair is omitted, it is derived from the expression that specifies the value based on the following rules.

* If the value expression is a name, then the name itself is used as the key.  
* If the value expression is an attribute expression, then the attribute name in the attribute expression is used as the key.  
* If the value expression is a sentence reference, then a normalised form of the sentence is used as the key. This normalised form is produced as follows.  
  * All actual parameters are replaced by the corresponding formal parameters from the sentence definition.  
  * The brackets enclosing the parameters are removed.  
  * The enclosing double quotes are removed and the resulting character string is transformed to a string literal.  
* If the value expression is an input expression and it has a labeled clause, then the label is used as the key.  
* If the value expression is a the-expression, then the key is derived from the value expression within the the-expression using these same rules.

In all other cases, the key cannot be derived, and therefore may not be omitted. For instance, if the value is a literal, the key cannot be omitted (because it cannot be derived using the above rules).

### ​4.9.4​   Examples

*//Example 1*  
    { name          : 'John Smith'  
    , birth\_date    : 1973\-03\-27  
    , CHILDREN      : \[ {name: 'Eric Smith',  birth\_date: 2004\-11\-21},  
                        {name: 'Alexa Smith', birth\_date: 2006\-06\-16}  
                      \]  
    }

* *Tuple consisting of three key-value pairs. Each key-value pair has a different type; the value of CHILDREN is itself a list of tuples. In this way, tuples can be used to build complex information structures.*

*//Example 2*  
    { SUBJECT.name, SUBJECT.birth\_date, SUBJECT.CHILDREN }

* *Tuple consisting only of values (keys omitted). In this case, the key can be derived from the attribute expression that represents the value. Note that this tuple is of the same type as the one in the previous example.*

## ​4.10​   Input expressions {#​4.10​ -input-expressions}

[⍐](#​4​ -value-expressions) Input expressions are used when the process requires information to be provided by an external actor (human or system). 

### 4.10.1   Syntax

**inputExpression** **\=**   
    **\[** "required" **|** "optional" **\]**   
    "input from" **actorName**   
    **{** **inputOption** **} ;**

**inputOption**  
    \= "labeled" **simpleStringLiteral**  
    **|** "chosen from" **valueExpression**  
    **|** "based on" **valueExpression**  
    **|** "default" **valueExpression**  
    **|** "of type" **attributeType**  
    **;**

 **\#**	**actorName \=** **name**  *// upper case only*  
 **\#	simpleStringLiteral \= *//*** *a string literal, but without placeholders,*  
                            *// and without newlines, tabs and such special characters*

### ​4.10.2   Semantics and usage notes

Input expressions may be explicitly specified as either required or optional. When nothing is specified, the input is ‘required’ by default.

The actor name in an input expression is shorthand for “specific actor with role actorName”. For more details on roles and actors, see [§ 2.7](#2.7-actors,-users-and-roles).

The input options in an input expression can occur in any order. Any input option can be used only once within an input expression.

The option `labeled` specifies a label that is shown to the actor as a prompt. If this option is not present, the attribute to which the input expression is assigned is used as the basis for deriving a label text (see also [§ 4.21.2](#4.21.2-derivation-of-labels)).

The option `chosen from` *must* evaluate to a collection of values (elements or basic value) that *must* be of the right type for the attribute that the input expression is assigned to. This collection is presented to the actor in the indicated order, if any, as candidate values for the input expression: the actor must choose one of these values, and cannot input another value.

The option `based on` indicates information that is presented to the actor in order to help him or her to determine the correct input. The based on information is presented to the actor as labeled values, where the labels are derived from the values given in the value expression. If the value expression evaluates to a tuple, then the keys of the tuple are used as labels for the values. If the value expression evaluates to an element or a collection of elements, the values shown are those attributes, if any, that are marked as displayed values in the domain model (see [§ 5.4](#5.4-attribute-traits)); otherwise a default is applied.

The option `default` *must* evaluate to a single value (element or basic value) of the correct type for the attribute that the input expression is assigned to. This value is prefilled in the input form that is presented to the actor, and may be overridden by the actor.

The option `of type` specifies the type of input that is allowed from the actor (see also [§ 5.3](#5.3-attribute-types)). This is intended to be used when the target of the input cannot (easily) be derived from the target of the expression. In most cases, the type can be derived from the target (in the expression `x = input from USER`, if x is of type text, then the input type is text). If the target is known, the explicit type *must* correspond to the type of the target.

### ​4.10.3​    Examples

**"manager has approved the request"** \=  
   REQUEST.approved \= **input** **from** MANAGER  
                      **based on** {REQUEST.start, REQUEST.end, REQUEST.reason}

* *Input expression, implicitly required, with based on information.*

## 4.11​   Attribute Expressions {#4.11​-attribute-expressions}

[⍐](#​4​ -value-expressions) An attribute expression is used to refer to an attribute of an entity, or to a specific key-value pair of a tuple. It may represent a single value, or a collection of values.

### 4.11.1​   Syntax

**attributeExpression** \= **valueExpression** "." **attributeName ;**

 **\# 	attributeName** \= **name** **|** **simpleStringLiteral** 

### ​4.11.2​   Semantics and usage notes

The valueExpression in an attributeExpression *must* represent either a single entity or tuple, or a collection of elements of composite type (i.e., a collection of entities or tuples). Note that as a general rule, if the valueExpression represents a collection (in both cases), all elements in the collection *must* be of the same type.

If the valueExpression refers to an entity or a collection of entities, the attributeName *must* correspond to one of the attributes of the entity type. If the valueExpression corresponds to a tuple or a collection of tuples, the attributeName *must* correspond to one of the keys of the tuple type.

An attributeExpression may result in a single value or in a collection. If the valueExpression represents a single value, then the attributeExpression as a whole has the same type as determined by the attributeName. If the attributeName represents a single value (e.g., a string or a single entity), then the attributeExpression also represents a single value. If the attributeName represents a collection, then the attributeExpression also represents a collection.

If the valueExpression represents a collection, then the attributeExpression also represents a collection irrespective of the attributeName. Note that in this case, if the attributeName represents a collection, the attributeExpression does not result in a collection of collections, but is flattened to a single collection.

If the valueExpression refers to a collection, then the collection resulting from the attributeExpression has the same sorting order as the valueExpression. If the attributeName refers to a collection, the sorting order of this collection is also maintained in the outcome.

If an attributeExpression results in a collection, then this collection is not deduplicated (i.e., may contain duplicates).

### ​4.11.3​   Examples

*//Example 1*  
THIS\_PERSON.family\_name

* *Single value: the family name of THIS\_PERSON*

*//Example 2*  
PERSONS.given\_name

* *The collection of all given names of PERSONS. This may contain multiple instances of the name ‘John’, for instance. If the collection of PERSONS was ordered by family name, the instances of ‘John’ will be spread out over the collection.*

*//Example 3*  
THIS\_PERSON.CHILDREN

* *The collection of all children of THIS\_PERSON. This collection would be ordered in the default way for relation*

*//Example 4*  
PERSONS.CHILDREN

* *The collection of all children of all PERSONS. Since most people are children of two parents, most children would appear in this list twice. If there are two children, Jack and Joe, who are half-brothers of the same mother, Jill, and fathers John and James respectively; and the PERSONS are ordered by first name; then the resulting collection would be:*  
  *\[ Joe, Jack, Joe, Jack \]*  
  *(child of James; children of Jill; child of John)*

***//Example 5***  
**"persons export list"**.PARENTS

* *Assuming the sentence returns a collection of tuples, this results in a collection of the values of the key-value pairs with key PARENTS: in this example this could be a collection of entities.*

## ​4.12​   Filter Expressions {#​4.12​ -filter-expressions}

[⍐](#​4​ -value-expressions) A filter expression consists of an expression (which represents a collection of elements of composite type) to which a filter condition is applied, so that the result of the filter expression is a subset of the original collection, consisting only of members of the original collection that satisfy the filter condition.

### ​4.12.1​   Syntax

**filterExpression** **\=** **valueExpression** "\[" **filterCondition** "\]" **;**  
**filterCondition** **\=** **valueExpression** **|** **elementName** ":" **valueExpression** **;**

**elementName** **\=** **name** ;  *// upper case only*

### ​4.12.2​   Semantics and usage notes

The valueExpression to which the filterCondition is applied *must* evaluate to a collection of elements of composite type, i.e., a collection of entities or a collection of tuples. All elements in the collection (in both cases) *must* be of the same type.

There are two kinds of filterConditions. For the first kind, represented by valueExpression in the formal syntax, the filterCondition *must* be a Boolean expression, possibly a coordinated expression consisting of multiple atomic Boolean statements. Normally each of the constituents of the filterCondition would make reference to at least one attribute of the entities, or key of the tuples in the original collection.

The second kind of filterCondition starts with a name expression, which introduces a new name that represents the elements of the collection that match the filter condition. The valueExpression in this type of filterCondition specifies the conditions these elements must meet, and therefore *must* make reference to the name.

Only elements for which the filterCondition evaluates to `true` are included in the result collection.

A filterExpression always results in a collection: this can be an empty collection, a collection of 1, or a larger collection. The resulting collection has the same sorting order as the original collection.

### 4.14.3​ Examples

*//Example 1*  
PERSONS.CHILDREN\[given\_name \== 'John'\]

* *All elements of PERSONS.CHILDREN whose name is ‘John’.*

*//Example 2*  
PERSONS\[CHILDREN\[given\_name \== 'John'\] **exists**\]

* *All elements of PERSONS who have at least one child named ‘John’.*

*//Example 3*  
PERSONS.CHILDREN\[given\_name \== 'John' **and** age \== 18\]

* *All elements of PERSONS.CHILDREN whose name is ‘John’ and who are 18 years old.*

*//Example 4*  
PERSONS.CHILDREN\[given\_name \== 'John'\]\[age \== 18\]

* *This is equivalent to:* PERSONS.CHILDREN\[given\_name \== 'John' and age \== 18\]*.*

***//Example 5***  
**"children of person{THIS\_PERSON}"**\[residence\_status \== 'with parents'\]

* *Assuming the sentence results in a collection of PERSONS, returns a subset of this collection.*

***//Example 6***  
**"persons export list"**\[domicile \== 'Amsterdam'\]

* *Assuming the sentence returns a list of tuples, this results in a list consisting only of those tuples that have a key-value pair where the key is domicile and the value is Amsterdam.*

*//Example 7*  
PERSONS.CHILDREN\[1 \== 1\]

* *Results in the entire collection PERSONS.CHILDREN.*

*//Example 8*  
PERSONS.CHILDREN\[P: P \<\> PERSON1\]

* *Results in the collection of all elements of PERSONS.CHILDREN that are not PERSON1.*

*//Example 9*  
PERSONS.CHILDREN\[1 \== 2\]

* *Results in an empty collection.*

*//Example 10*  
PERSONS.family\_name\[age \== 18\]

* *Results in an error:* PERSONS.family\_name *is a collection of strings, which is not a composite type.* PERSONS\[age \== 18\].family\_name *on the other hand is a valid expression.*

## ​4.13​   Sort expressions {#​4.13​ -sort-expressions}

[⍐](#​4​ -value-expressions) Sort expressions result in a collection being sorted in the order specified by the sort clause. These can be used for collections of composite types, as well as for lists of simple values.

### ​4.13.1​   Syntax

**sortExpression** **\=** **valueExpression** "sorted by" **sortClause** **{** "," **sortClause** **} ;**  
**sortClause** **\=** **attributeName** **{** '.' **attributeName** **}** **\[** 'ascending' **|** 'descending' **\] ;**

 **\# 	attributeName** \= **name** **|** **simpleStringLiteral** *// either upper case only, or lower-case only*

### 4.13.2​   Semantics and usage notes

The value expression in a sort expression *must* be a collection.

If the value expression is a collection (list) of simple values, then the sort expression *must* have a single sort clause. The sort clause *must* have a single attribute name, and in place of the attribute name the keyword ‘value’ *must* be used.

If the value expression is a collection of elements of composite type, then each of the attribute names in each of the sort clauses *must* correspond to an attribute (or a key) of the composite type in the collection.

Collections can only be sorted on attributes of the following types: text, number, date, time, and datetime. A sort expression referring to any other type of attribute results in an error.

For dates and times, ascending sort order is defined as old to new; descending sort order is new to old.

Note that an expression that is not explicitly sorted is conceptually "unsorted", which is to say the elements exist in some technically defined order which cannot functionally be taken for granted.

### 4.13.3​   Examples

*//Example 1*  
PERSONS **sorted by** last\_name, first\_name **ascending**, date\_of\_birth **descending**

* *Results in a list of PERSONS sorted alphabetically by last name; PERSONS with the same last name are subsorted alphabetically by first name; PERSONS with the same first and last name are sub-subsorted from young to old. If two PERSONS have the same first name, last name, and birthday, then their sort order is undefined.*

*//Example 2*  
PERSONS.last\_name **sorted by** value **ascending**

* *Results in a list of last names, sorted alphabetically.*

## ​4.14​   The-expressions {#​4.14​ -the-expressions}

[⍐](#​4​ -value-expressions) A the-expression results in the selection of a single element from a collection of elements. The construct “the only” transforms a collection of 1 to a single element; the constructs “the first” and “the last” select the first and the last element of a collection, respectively.

### 4.14.1​   Syntax {#4.14.1​ -syntax}

**theExpression** **\=** "the" **(** "only" **|** "first" **|** "last" **)** **collectionExpression**   
                **\[** "otherwise" **alternativeOutcomeExpression** **\] ;**

**collectionExpression** **\=** **valueExpression** **;**  
**alternativeOutcomeExpression** **\=** **valueExpression** **;**

### ​4.14.2​   Semantics and usage notes

The collectionExpression in a the-expression *must* be a collection. This can be either a collection of elements of composite type, or a collection (list) of simple values.

Note that the keywords `the first` and `the last` are only meaningful for ordered collections; if the collection is unordered (no ordering is specified), then conceptually, a random element of the collection will be selected (whichever happens to be first or last in the (unspecified/technical) ordering).

If the collectionExpression refers to an empty collection, and the the-expression has no otherwise-clause, then the the-expression itself results in the value `undefined`. If however the otherwise-clause is present, then the the-expression results in the value of alternativeOutcomeExpression.

If the keyword `the only` is used and the collectionExpression refers to a collection of more than one element, then the the-expression is incorrect. In a generated application, this would result in a runtime error. Note that this is the only kind of error that cannot be caught by the otherwise clause\!

The value expression of the alternative outcome expression *must* have a value of the same type as the elements in the collectionExpression of the the-expression.

### ​4.14.3​   Examples

***//Example 1***  
**the only** PERSONS\[last\_name \== 'Jones' **and** date\_of\_birth \< 1950\-01\-01\]

* *Results in the single entity of type PERSON who meets the criteria. Results in an empty list if there is no PERSON who meets the criteria. If there is more than one person who meets these criteria, then this expression results in an error.*

***//Example 2***  
**the last** PERSONS **sorted by** last\_name, first\_name **ascending**, date\_of\_birth **descending**

* *Results in the single entity of type PERSON who is last in the sorted list.*

***//Example 3***  
**the first** **"measured temperatures"**

* *Given that the sentence results in a list of temperature measurements, which are decimal numbers, this expression returns the first of that list.*

## 4.15   Function expressions {#4.15-function-expressions}

[⍐](#​4​ -value-expressions) Function expressions are used to apply predefined calculations to produce values of various data types. Functions can be used in two ways: in function notation and in postfix notation.

Note that this language reference does not include a list of available functions; that can be found in the separate document SN3 Functions.

### ​4.15.1  ​ Syntax

**functionExpression**  
   \= **functionName** "(" **\[** **functionParameterList** **\]** ")"  
   **|** **valueExpression** "." **functionName** "(" **\[** **functionParameterList** **\]** ")" **;**

**functionParameterList** **\=** **valueExpression** **{** "," **valueExpression** **}** **;**  
 **\#	functionName** **\=** **name** **;**

### 4.15.2   Semantics and usage notes

Functions are a flexible way of adding functionality to SN3. An exhaustive list of available functions and their exact definitions is outside of the scope of this document: that information can be found in the document SN3 Functions.

Function notation consists of the function name, followed by the complete parameter list between parentheses. In postfix notation, the function expression is appended to a value expression using dot notation. In this case, the value expression that is written before the function name is the first parameter, and the parameter list between parentheses contains the remaining parameters, if any.

A function can have zero or more parameters. Most functions have at least 1 parameter; common examples of functions with zero parameters are `currentDate`() and `pi`(). Note that if a function is used in postfix notation, it *must* have at least one parameter: i.e., `pi`() cannot be used in postfix notation.

The parameters in the function parameter list have a fixed ordering, which is defined as part of the function definition.

Parameters in the parameter list may be optional. If a parameter is optional, the parameter list may either omit that parameter, or it may be given the value `empty`. The definition of the function specifies how optional parameters are to be represented.

Note that in postfix notation, the first parameter is always supplied. If the first parameter is optional and needs to be omitted in a particular situation, postfix notation cannot be used in that situation.

Functions require their parameters to be typed correctly, as per the descriptions in the documentation for SN3 functions; however the rules for implicit type conversion apply (see [§ 4.20](#​4.20-calculations,-precision-and-types)).

### 4.15.3  ​ Examples

*//Example 1*  
    **day**(2018\-04\-17)                               *// \=\> 17*  
    **month**(CONTRACT.start\_date)                    *// month nr of start\_date, e.g. 4*  
    **count**(\['1st item', '2nd item', '3rd item'\])   *// \=\> 3*  
    **round**(**"average age of subjects"**)              *// rounds average age, e.g. 21*  
    **round**(3.14, 1)                                *//=\> 3.1*

* *Some examples of functions in function notation. The results are given as comments. Note that in the examples, the function round() has an optional parameter, which is the number of decimals the first parameter must be rounded to. The default is 0\.*

***//Example 2***  
    **currentDate().day()                           *//== day(currentDate())***  
    **'text,with,commas'.split(',')                 *//== split('text,with,commas', ',')***  
                                                  ***//=\> \['text', 'with', 'commas'\]***

* *This example shows a few functions in postfix notation.*

## 4.16   Implicit and-expressions {#4.16-implicit-and-expressions}

[⍐](#​4​ -value-expressions) The binary operator and may be left out: an expression with a “missing” and operator is called an implicit and-expression. This construct can be used if this is considered to improve the readability of the specification.

### 4.16.1   Syntax

**implicitAndExpression** **\=** **expression** **sequenceSeparator** **expression** **;**

 **\# 	sequenceSeparator** \= *one or more newlines with same indent level*

### 4.16.2   Semantics and usage notes

When the `and` operator is left out, there has to be a newline between the expressions, and both expressions must have the same indent level.

Since and is a Boolean operator, this is allowed only if both expressions are Boolean-valued. Note that the implicit and construct is also allowed for result expressions: this usage is discussed in [§ 3.4](#3.5-simple-conjunction-\(and-expressions,-implicit-and\)).

### 4.16.3   Examples

**"**{PERSON} **is allowed to drive independently"**  
**description** 'Lists all the conditions under which a person is allowed to drive without supervision.'  
\=  
   **"**{PERSON} **is old enough to drive on** {**currentDate**()}**"**  
   **"**{PERSON} **passed the driving test"** **and** **"**{PERSON} **has a valid license"**  
   **"**{PERSON} **has no more than allowed alcohol level in blood"**

* *Collocated list of Boolean-valued expressions with implicit and operators. Note that there is also one explicit and operator.*

## ​4.17​   If-expressions (values) {#​4.17​ -if-expressions-(values)}

[⍐](#​4​ -value-expressions) An if (value) expression results in one or the other value, depending on a condition; or potentially in no value at all.

### ​4.17.1​   Syntax

**ifExpression** **\=** "if" **condition**  
               "then" **expression**  
               "else" **expression** **;**

**condition** \= **valueExpression**

### ​4.17.2​   Semantics and usage notes

If the if-expression is a value expression, both the then-clause and the else-clause *must* be value expressions. Also, both clauses must evaluate to the same type of value. Note that in a value if-expression, the else-clause is mandatory: the expression has to represent an explicit value, whether the condition is `true` or `false`.

The value expression in the condition *must* be of Boolean type. Also, it *must* have a value of either `true` or `false` (in other words an `undefined` value, as in a Boolean attribute that has not been assigned a value, is not allowed).

### 4.17.3​   Examples

***//Example 1***  
   ORDER.approved \= **if** ORDER.price \< 1000 **then** true **else** **input** **from** CONTROLLER

* *Example of if-expression (value).*

## ​4.18​   For-each expression (values) {#​4.18​ -for-each-expression-(values)}

[⍐](#​4​ -value-expressions) A for-each expression represents a list of values, where each value is calculated based on an element of a given collection.

### 4.18.1​   Syntax

**forEachExpression** **\=**   
       "for each" **elementName**   
       "in" \["numerous"\] **collectionExpression** **\[**"applies"**\]** ":"  
       **bodySeparator**  
       **expression** **;**  
   
 **\#	elementName** **\=** **name** ;  *// upper case only*  
 **\#	collectionExpression** **\=** **valueExpression** **;**  *// cf. [§ 4.14.1](#4.14.1​ -syntax)* 

 **\# 	bodySeparator** \= *// one or more newlines with increase of indent level*

### ​4.18.2​   Semantics and usage notes

The collectionExpression *must* result in a collection of elements, so that the value is computed for each element in that collection. Each of these elements is in turn represented by the name elementName. The collection may be a collection of composite values, or a collection of simple values. If the size of the collection is 0, then no values are computed.

In a for-each *value* expression, the expression in the body *must* be a value expression. Also, the keyword `applies` *must* be omitted (this keyword indicates the expression is a result expression), and the keyword `numerous` *must* be omitted (only allowed for result expressions).

In the body of the for-each expression, the element name is taken to refer to the element of the for-each expression. Any other possible interpretation of the name is overriden.

Normally, the elementName is intended to be used in the enclosed expression, but this is not enforced. If the elementName is not used, a warning will result.

### ​4.18.3​    Examples

   **for** **each** APPROVED\_EXPENSE **in** EXPENSES\[approved\]:  
      APPROVED\_EXPENSE.total\_value \* 0.15

* *Results in a list of numbers, where each value is 15% of the total value of an approved expense. If the collection of EXPENSES had been sorted, then the list of values would be in the same sorting order.*

## ​4.19​   For expression (values) {#​4.19​ -for-expression-(values)}

[⍐](#​4​ -value-expressions) A for expression is like a for-each expression, except that the value is calculated for only one element and not for a collection of several elements. This also means it represents a single value, rather than a list of values.

### ​4.19.1​   Syntax

**forExpression** **\=** "for" **name** "=" **valueExpression** **{** "," **name** "=" **valueExpression** **}**  
                   \["applies"\] ":"  
                   **bodySeparator**  
                   **expression** **;**  
   
 **\# 	bodySeparator** \= *// one or more newlines with increase of indent level*

### ​4.19.2​   Semantics and usage notes

In the scope of the for expression, all of the defined names are taken to refer to the element of the for expression. Any other possible interpretation of the name is overridden.

Normally, the names are intended to be used in the enclosed expression, but this is not enforced. If the names are not used, a warning will result.

In a for value expression, the expression in the body *must* be a value expression. Also, the keyword applies *must* be omitted (this keyword indicates the expression is a result expression).

### ​4.19.3​   Examples

**for** ORDER \= **the only** ORDERS\[CUSTOMER \== CUSTOMER1 **and** date\_placed \== 2017\-02\-01\]:  
    ORDER.total\_value / count(ORDER.ORDERLINES)

* *Assuming that there is only one ORDER that meets the criteria, this expression results in the average value of its ORDER\_LINES. If there is more than one ORDER that meets these criteria, then this expression results in an error.*

## ​4.20   Calculations, precision and types {#​4.20-calculations,-precision-and-types}

[⍐](#​4​ -value-expressions) When performing calculations, or really operations of any kind, errors with operand types and precision mismatches are among the most common and frustrating computing problems. In SN3, this may affect unary, binary and ternary expressions, functions, lists, and assignments. In this section we discuss how SN3 helps to handle such issues, and what specific pitfalls exist involving types in SMART specs.

### 4.20.1  Data type considerations

#### 4.20.1.1  Calculating with numbers

We use the term *number* in SN3 to mean any kind of numerical value (numbers are formally defined in § 5.3). In addition, we may distinguish between integer numbers or *integers* (i.e., numbers with no decimal part), and decimal numbers (or *decimals*). Decimal numbers consist of two parts, which we call the *integer part* and the *decimal part*, separated by the decimal separator (which is always a period in SN3). [Floating point numbers](https://en.wikipedia.org/wiki/Floating-point_arithmetic) (the general computer representation of numbers with variable precision) are not used in SN3: every number has a specific precision (number of digits in the decimal part) which must be made explicit in its type.

Precision is a persistent problem when doing calculations with numbers. For instance, if you multiply two numbers like the following: `9.9 * 9.9`, then the result is `98.01`: both original numbers had a precision of 1, but the result has a precision of 2\. If you try to assign this result to an attribute which is defined as `number(2,1)`, then this is a type error, as we will discuss below. Limited precision can also cause rounding errors: if you work with numbers of type number(4,2), then 10.00 divided by 3 is 3.33; if you store this number, then retrieve it and multiply it by 3, the outcome would be 9.99.

The basic rules when performing calculations with numbers in SN3 are as follows. This applies for the regular arithmetic operators, i.e. power `^`, multiplication `*`, division `/`, addition `+`, subtraction `-`.

* Any operand of a numerical operation can be any kind of number, whether integer or decimal, with any number of digits in the decimal part. A formula like `4 * 8.76414` means exactly what you’d expect it to.  
* The result of such a calculation will have the precision it needs to represent the result as well as possible (see technical note below). Internally, the result of a formula like `1.1 / 3.03` can never be represented exactly, but semantically it will always have at least the precision it needs to get correct outcomes, if possible.  
* Issues may arise when trying to *use* the results of a numerical calculation, for instance when assigning it to an attribute of an entity. These are discussed below.

Note that the above is not true for the arithmetic operators `div` and `mod`, which both allow only integers as operands and always yield integers: so these are not part of this discussion.

**Technical note**: Internally, the results of (specifically) divisions are represented in the [decimal 128](https://en.wikipedia.org/wiki/Decimal128_floating-point_format) number format, a floating point standard that allows for (roughly) 34 digits. What this means in practice is the following. Take the formula `x = y * (a / b)`, where `a = 1` and `b = 3`. If y equals one septillion (a very large number consisting of a 1 followed by 21 zeros), then the result x (rounded down) will be a number consisting of 21 times the digit 3\. If y equals 1 quindecillion (a 1 followed by 48 zeros), then the result x *should* be a number consisting of 48 times the digit 3; but in reality this will not be the case, since the intermediate representation of `1/3` does not have sufficient precision for that.

#### 4.20.1.2  Comparisons with numbers

In general, comparison operators (equality operators, relational operators, and membership operators) can only be applied if both operands are of the same type. While it is possible to argue that the expression `3 == 'hello world'` is meaningful (and, obviously, false), in SN3 it is regarded as nonsensical and therefore an error.

When comparing numbers however, it is possible to compare decimals with integers, or differently-dimensioned decimals with each other. In these cases, the implicit assumption is that the less precise operand has a longer decimal part with as many additional zeros as necessary. For instance, `33 < 33.001` is interpreted as `33.000 < 33.001`; `33.1 < 33.001` is the same as `33.100 < 33.001`;  and `33 == 33.000` evaluates to `true`.

#### 4.20.1.3  Operations with dates and times

When using temporal types in expressions (i.e., dates, times, and datetimes), the rule is that the type must be correct. Dates and times can be converted to datetimes, and vice-versa, explicitly through the use of the applicable functions: this is never done implicitly.

#### 4.20.1.4  Operations with text {#4.20.1.4-operations-with-text}

The \+ operator can be used with one operand of type text, and one of type number: in this case the number operand will be assumed to have been intended as a text, implicitly converted to text, and appended to the text operand. For example, in the expression `'the result is ' + 3.14`, it will be assumed that the number 3.14 is intended as a text, so it will be appended as a text after the string, resulting in a value of type text (`'the result is 3.14'`). This feature improves readability, by reducing the number of functions in a specification in cases where the conversion is pretty obvious.

Note that this implicit type conversion is subordinate to the regular operator precedence rules explained in [§ 4.2](#​4.2​ -parentheses-and-operator-precedence). This means that expressions are evaluated in the order that is prescribed by the precedence rules, and that implicit type conversion only starts to apply at the moment the first operation involving a text value is processed. The following examples make this clear.

***//Example 1***  
   'The result is ' \+ 3 \+ 4 \==\> 'The result is 34'

* *The first \+ is evaluated first, so 3 is converted to a text value and appended to the sentence; then 4 is also converted to a text value and also appended.*

 ***//Example 2***  
  'The result is ' \+ (3 \+ 4\) \==\> 'The result is 7'

* *The parentheses force the last \+ to be evaluated first, leading to the result 7, which is then converted to text and appended to the sentence.*

***//Example 3***  
   3 \+ 4 \+ ' is the result' \==\> '7 is the result'

* *The first \+ is evaluated first, as a normal addition, and only after that, when the second \+ operator is processed, is the result converted to text and prepended to the sentence.*

***//Example 4***  
   'The result is ' \+ 3 \* 4 \==\> 'The result is 12'

* *According to the precedence rules, the multiplication is evaluated first; then its result is converted to text and appended to the sentence.* 

As these examples also make clear, it is generally advisable to use parentheses to force the correct evaluation order when implicit type conversion is in play.

Note also that when a decimal number is implicitly converted to text, the precision of that number is whatever is needed to represent its value as well as possible. Therefore if the value is the result of the calculation `9.30 / 3`, the resulting string after implicit conversion will be `'3.1'` \- it is not correct to assume the result is `'3.10'`. Also if the value is the result of the calculation `1.00 / 3`, then the resulting value should have a large number of 3’s in the decimal part \- it is not correct to assume the resulting string will be `'0.33'`.

Other types are not automatically converted to text. Although booleans, dates, times, datetimes and periods are fairly easy to convert, the requirements for how these should be formatted are usually very specific, and should be made explicit.

### 4.20.2  Considerations for specific expressions

#### 4.20.2.1  Assignments with numbers

As mentioned above, assignments involving numbers with the wrong dimensions can lead to errors. The general rule is that assigning to a higher precision is allowed, while assigning to a lower precision isn’t. I.e., if you have an attribute `price` of an entity type `PRODUCT` which is defined as `number(4,2)` (which means the maximum value is 99.99), then you can assign the value 12 to it: this will be interpreted as 12.00. However you cannot assign the value 12.345 to it: this number would need to be rounded to two decimal positions, and the specifications must make explicit just how the number is rounded.

When assigning numbers, problems with dimensions can occur in two ways: in the integer part (the assigned number is too big), or in the decimal part (too many decimal digits).

* Assigning a number with too many decimal digits is considered a language error. When SMART specifications are analyzed, this type of error is detected and reported as much as possible. Note though that this is not foolproof, so runtime errors cannot completely be excluded. As a guideline, it is recommended to take explicit measures to make sure that the decimal part of a number is dimensioned correctly for the use that is made of it (the attribute it is assigned to).  
* As a specific case of the above, the result of a division can *never* be directly assigned to a variable of type number, no matter what the precision is. This is because the result of a division potentially has infinite precision: it therefore always needs to be explicitly rounded before it can be stored. An assignment of an unrounded result of a division is considered a type error.  
* Assigning a number that is too large (overflow) is *not* considered a language error, and will not be reported as such when analyzing SMART specifications. If it happens operationally however it will result in a runtime error (i.e., if the actual result of an actual calculation turns out to be too big). It is recommended to be aware of this risk as much as possible, and to take measures to explicitly deal with numbers that exceed the allowed size if there is any chance of that happening.

#### 4.20.2.2  Assignments with dates and datetimes

When assigning values to targets of type date or datetime, the rule is that the type of the value must match the type of the target. If the types do not match, they must be converted explicitly.

#### 4.20.2.3  Assignments to text types

When assigning values to targets of type text, the type of the value must match the type of the target. Implicit type conversion does not apply in this case: assigning a number to an attribute of type text is an error.

#### 4.20.2.4  Functions

Function expressions make use of functions, which are named chunks of functionality that are directly programmed into a programming language such as Java. Functions are defined in function definitions, which are descriptions (not specifically in SMART Notation) of what exactly the function achieves and what kinds of parameters it takes.

In the case of functions, the function definition has to be completely explicit in how it deals with different kinds of input (parameters of different types). Function parameters are never implicitly converted to another type.

#### 4.20.2.5  Lists

In list expressions, there is no implicit type conversion. All elements of a list must have the same type, and in a list of numbers, all elements must also have the same dimensions. A list mixing integers with decimal numbers is considered a type error.

## 4.21  Additional rules {#4.21-additional-rules}

[⍐](#​4​ -value-expressions)

### 4.21.1  Sorting of text strings {#4.21.1-sorting-of-text-strings}

Text strings are sorted based on "collation". This is basically the country and language setting, a.k.a. "locale". In western world countries the most used collation is "US English". This collation places punctuation characters (a space, \!, ", $, …, /) first, followed by digits (0, 1, 2, …, 9\) followed by alphabetical characters (a, b, …, z). 

Lowercase alphabetical characters, capital case characters and diacritic characters are considered equal during sorting, however amongst each other lowercase characters come first, followed by capital case and lastly followed by diacritics (e.g. a, A, á).

See [Appendix C Extended ASCII and default sorting](#appendix-c-extended-ascii-and-default-sorting) for a detailed list of characters in their (US English) order. 

### 4.21.2  Derivation of labels {#4.21.2-derivation-of-labels}

(TBD \- regels voor afleiding labels uitleggen)

### 4.21.3  Normalization of periods {#4.21.3-normalization-of-periods}

(TBD)

# 

# **​5   Entity definitions** {#​5-entity-definitions}

[⍐](#1.3-contents-of-this-document) 

## 5.1  Logical Domain Model {#5.1-logical-domain-model}

Entity definitions are used to define the domain model (or logical information model), i.e., the set of entities that exist in the application domain, and their attributes. The technical data model is generated based on the entity definitions: what precise form this technical model takes depends on the implementation, but the most natural way to think about it is in terms of tables with columns and foreign keys in a relational database. It is important to keep in mind that the domain model, which is a logical model, is a more abstract representation than the underlying technical model.

## 5.2   Entities and attributes {#5.2-entities-and-attributes}

[⍐](#​5-entity-definitions) An entity is a collection of elements of the same type. An entity type is defined by an entity definition and determined by the name of the entity and the set of its attributes.

### 5.2.1   Syntax

**entityDefinition** **\=** **entityType** "in" **entityCollection**   
                   { "description" **descriptionLiteral** }   
                   "=" **bodySeparator** **entityBody** ;

**entityBody** **\=** **attributeDefinitions**   
             \[ **definitionSeparator** **entityConstraintsClause** \] ;  
**attributeDefinitions** **\=** **attributeDefinition**   
                       { **sequenceSeparator** **attributeDefinition** } ;  
**attributeDefinition** **\=** **attributeName**   
                      ":" **attributeType**  
                      { **attributeTrait** }  
                      \[ **calculatedAttributeDefinition** \] ;

  	**entityType** \= **name**  *// upper case only*  
  	**entityCollection** \= **name**  *// upper case only*  
 **\# 	attributeName** \= **name**  *// either upper case only, or lower-case only*

 **\# 	descriptionLiteral** \= *// an HTML clob enclosed in single quotes*  
 **\# 	bodySeparator** \= *// one or more newlines with increase of indent level*  
 **\#** 	**definitionSeparator** \= *// one or more newlines*  
 **\# 	sequenceSeparator** **\=** *// one or more newlines with same indent level*

### 5.2.2   Semantics and usage notes {#5.2.2-semantics-and-usage-notes}

Both entity type names and entity collection names *must* be unique throughout all requirements of a project. To avoid confusion, it is strongly recommended to also ensure that there is no overlap between these two collections (i.e., that no entity type name is identical to any entity collection name).

The order in which entities are defined, and also the order in which their attributes are defined has only cosmetic relevance in a SMART Requirements specification: it may affect the order in which information is presented in some circumstances, but does not affect the resulting process in terms of outcomes.

Entity types and entity collections *must* be written in all-caps. As a guideline, moreover, entity types should be singular nouns (e.g. PERSON, COMPANY), and entity collections should be plural nouns (e.g. PERSONS, COMPANIES). It is strongly recommended to adhere to this guideline for the readability of the SMART Requirements specifications.

Attribute names of relational attributes and of attributes of type tuple (see § 5.3)  *must* be written in all-caps; attribute names of all other basic attributes *must* be written in lowercase. Various guidelines apply to the naming of entities and attributes, which are comparable to general data modelling guidelines; these are not further discussed here; see the appropriate guidelines and training material.

Attribute names *must* be unique within an entity definition: no two attributes of an entity type can have the same name. This restriction is case-insensitive: e.g., birthplace and BIRTHPLACE are considered to be the same attribute name and therefore not both allowed on one entity.

When an attribute value is displayed in a user interface, it is usually labeled in order to make clear what it represents. If no label is explicitly specified (see attribute trait `labeled`), then a default label is derived from the attribute name by substituting spaces for underscores, making the first character uppercase and the rest lowercase (e.g. `birth_date` will become Birth date, `ORDER_LINES` becomes Order lines).

The scope of an entity definition is determined by the specification in which the definition is placed. Entities that are defined in a process specification (cf. [§ 2.2](#2.2-process-specifications)) can be referenced by any requirement definition used in that process. Entities that are defined in a reusable specification (cf. [§ 2.3](#2.3-reusable-specifications)) can be referenced from any process or requirement definition in any process in the entire project.

As mentioned above, entity types and collections must be unique for the entire project. So even though an entity type placed in a process specification can only be referenced from within that process, another entity type in another process, or another entity type in a reusable, *may not* have the same name.

### 5.2.3   Examples

PERSON **in** PERSONS \=  
   ss\_number   : **number** **unique** **labeled** 'Social security number'  
   first\_name  : **text**(25)  
   last\_name   : **text**  
   birthdate   : **date**  
   EMPLOYERS   : **multiple** COMPANY **optional** **opposite of** EMPLOYEES  
   MOTHER      : PERSON

* *The first four attributes are basic attributes which can be assigned a value. The attribute EMPLOYERS is a link to potentially several entities of type COMPANY (which is why the attribute name is a plural noun). The attribute MOTHER is a relation to another PERSON.*

## 5.3   Attribute types {#5.3-attribute-types}

[⍐](#​5-entity-definitions) The type of an attribute determines what kinds of values the attribute can assume.

### 5.3.1 Syntax

**attributeType**  
   \= "multiple" **attributeType**  
   | "text" \[ "(" **nonzeroInteger** ")" \]  
   **|** "number" \[ "(" **nonzeroInteger** \[ "," **nonzeroInteger** \] ")" \]  
   **|** "boolean"  
   **|** "date"  
   **|** "time"  
   **|** "datetime"  
   **|** "period"  
   **|** "tuple"  
   **|** "binary"  
   **|** **enumerationType**   
   **|** **entityType**  
   **;**

**enumerationType** **\=** "\[" **simpleTypeLiteral** { "," **simpleTypeLiteral** } "\]"  
**simpleTypeLiteral** **\= integerLiteral** **|** **decimalLiteral** **|** **simpleStringLiteral**   
                    **|** **dateLiteral** **|** **timeLiteral** **|** **datetimeLiteral** **|** **periodLiteral**  
                    **|** **booleanLiteral ;**

 **\#	simpleStringLiteral \= *//*** *a string literal, but without placeholders,*  
                            *// and without newlines, tabs and such special characters*  
 **\# 	entityType** \= **name**  *// upper case only, cf. § 5.2*

### 5.3.2   Semantics and usage notes (basic types)

Concerning attributes and attribute types, we use the following categorizations.

* **Relational attributes** are attributes whose type is an entity type. A relational attribute signifies a relation from this entity type to another entity type. Relations from an entity with itself are allowed.  
* We use the term **basic attributes** to refer to all other attributes, with any of the other attribute types (such as text, number, date, etc.). A basic attribute signifies a quality or characteristic of an entity. Complex values such as tuples and multiple-valued types are considered basic. So in essence, basic means “not relational”.  
* **Complex attribute types** is a term that refers to relational attribute types, to the tuple type, and to multiple-valued attribute types..  
* All other attribute types are called **simple types**; so simple, unsurprisingly, means “not complex”.

All attribute types can exist as multiple-valued types. A multiple-valued text attribute, for instance, has a value that is not a string, but a list of strings. The most common use of multiple-valued types is to indicate a higher-order cardinality for relational attributes: when a relational type is multiple-valued, this means the cardinality is not to-one, but to-n (see below).

#### 5.3.2.1 Semantics and usage notes (basic types)

The table below contains a brief description of each of the types of basic attributes, and adds semantics and usage notes. Relational attributes are discussed in a separate section below.

| Type | Description & notes |  |
| ----- | :---- | ----- |
| `text` | Denotes textual values (i.e., character strings allowing any [Unicode](https://en.wikipedia.org/wiki/Unicode) character). String literals are written between single quotes (e.g. 'this is a string literal'); for details see [§ 4.3](#4.3-literals). The maximum allowed length of the character string can optionally be specified by a nonzero integer between parentheses. If no maximum length is specified, the default maximum length is 255 characters. If the maximum length is explicitly specified, it may be larger than the default.When a value is assigned to an attribute, this value *must* conform to the length restrictions.  Newlines are not allowed in a text-valued attribute unless it has the multiline trait (see [§ 5.4](#5.4-attribute-traits)). |  |
| `number` | Denotes numerical values, both integers and decimals. All numbers can be positive (unsigned), negative or zero, unless otherwise constrained. A number type may optionally be followed by 1 or 2 quantifiers (nonzero integers) between parentheses. This has the following interpretation. *No quantifiers*: the type denotes an integer, with no maximum length specified. In this case the default maximum length applies, which is 18 digits *One quantifier between parentheses*: the type denotes an integer, the number indicates the maximum length. When explicitly specified, the maximum length may be larger than the default maximum length. *Two quantifiers between parentheses*: the type denotes a decimal number, i.e., a number consisting of an integer part (the part before the decimal separator) and a decimal or fractional part (the part after the decimal separator). The *first* quantifier signifies the maximum number of digits of the entire number. The *second* quantifier signifies the maximum number of digits of the decimal part (after the decimal separator) \- so *first* \- *second* \= maximum number of digits of the integer part.In a decimal type, the first quantifier *must* be larger than the second. When a value is assigned to an attribute, this value *must* conform to the length restrictions. |  |
| `boolean` | Denotes Boolean values, i.e., either true or false. |  |
| `date` | Denotes a date value, which consists of a year, a month and a day. Date literals are written in the YYYY-MM-dd format, with hyphens as separators; see [§ 4.3](#4.3-literals) for details. |  |
| `time` | Denotes a time value, which consists of an hour, minute, and optionally second and millisecond value. Time literals are written in the HH:mm:ss:SSS format, with colons as separators; see [§ 4.3](#4.3-literals) for details. Note that this is not a duration, but denotes a point in time (on an unspecified date). The seconds and milliseconds are optional. Times are specified using the 0-23 format, i.e., 24:00 hrs is not a legal time expression (this should be 00:00 hrs). If the seconds and milliseconds in a literal time value are omitted, they are assumed to be 00:000. |  |
| `datetime` | Denotes a datetime value, i.e., a combination of a date and a time. Datetime literals are written as a date followed by a time, separated by a space (or equivalent character). The time 00:00 of a day denotes the start of the day, not the end of it. Therefore 23:59:59:999 is the last millisecond of a day. The time part is optional. If the time part of a datetime value is not specified, it is assumed to be 00:00:00:000. |  |
| `period` | Period values denote a length of time, expressed in any combination of years, months, weeks, days, hours, minutes, seconds, and milliseconds. Note that the exact amount of time in a period (which we call the duration) is unknown if it contains years or months. A period literal is written as a combination of whole numbers and text labels, e.g. 1 year 20 days 19 minutes; see § 4.3 for details. Any of the constituents of a period literal may be omitted; the ones that are present *must* be in the normal order (i.e. big to small). Note that periods can be written in various ways: e.g., 73 hours 120 minutes is a valid (though counterintuitive) alternative way of writing 3 days 3 hours. |  |
| *Duration* | *Note about durations: The exact amount of time in a period, expressed most exactly in milliseconds, is called its duration. This is not a separate type in SN3: if a duration is needed in a specification, it should be modeled as an integer. Depending on the required accuracy, this could represent milliseconds, hours, or days, among others: the requirements should make clear what exactly is meant by a duration, and how it is computed or used in computations. The duration of a given period (if it contains months or years) depends on the start date that is chosen for it. E.g., depending on the start date, a period of 1 month can consist of 28, 29, 30, or 31 days.* |  |
| `tuple` | A tuple is a list of key-value pairs. The optional key is a character string that is used to identify the value, and the value can be of any type, including lists and collections of elements or other tuples. This tuple is therefore a structural type similar to [JSON](https://en.wikipedia.org/wiki/JSON) or [XML](https://en.wikipedia.org/wiki/XML). Tuples are written as comma-separated lists of key-value pairs enclosed in curly brackets; the key and value are separated by a colon. The keys in a tuple must be unique. While tuple itself is a datatype, we also speak of the type of a tuple expression, which we call the tuple-type; see § 4.9 for details. It is important to note that the attribute type `tuple` merely signifies that an attribute is some kind of tuple, not the exact tuple-type. In other words, if you have an attribute `attr` of type tuple belonging to an entity type `ENT`, and two entities ENT1 and ENT2 of type ENT, then `ENT1.attr1` may have a different tuple-type than `ENT2.attr1`.  |  |
| `binary` | Used for binary or encoded values such as pictures, videos, various types of files or any other binary value. *(Note: maxlength currently undefined, TBD)* |  |
| Enumeration type | An enumeration type value is a text value that is restricted to a predetermined number of allowed values. The attribute type definition consists of a list of the allowed values. All values must have the same simple type. |  |

#### 5.3.2.2   Semantics and usage notes (relation types)

A relation type represents a relation of the source entity type with one or more instances of another entity type, the target entity type. Note however that a relation type only signifies one direction of the relation, from the source to the target entity. The other side of the relation needs to be separately specified on the target entity type using the `opposite of` trait (see § 5.4).

The degree of a relation may be single or multiple, i.e., the value of the relational attribute can be either a single element of the target entity type, or a collection of elements of the target entity type. The default is single: multiple-valued relation types are indicated with the keyword `multiple`.

In general data modelling terms, the [cardinality](https://en.wikipedia.org/wiki/Cardinality_\(data_modeling\)) of a relation is customarily expressed using shorthand like 1-1 (one to one), 1-n or 1-+ (one to many), 0..1-1 or ?-1 (zero or one to one). In SN3 entity definitions, these three examples are expressed as follows (see also explanation of `opposite of` trait below).

* 1-1: relation is single and required, opposite relation is also single and required.  
* 1-+: relation is multiple and required, opposite relation is single and required.  
* ?-1: relation is single and required, opposite relation is single and optional.

In this way, all kinds of cardinality can be expressed using the right combinations of opposite relations and the trait `optional` (if omitted the attribute is required).

Although it is recommended to always create opposites of relations, in specific cases there may be reasons to NOT specify an opposite relation. In that case, the opposite relation does not exist in the requirements, and cannot be used. If for instance there exists a 1-n relation STREETS between a city and its streets, but not the opposite 1-n relation from streets to the city they’re in, then we can easily query for “the streets of city X”. We can however not query directly for “the city of street Y”: this would have to be done indirectly (“find the only city X such that given Y is one of the streets of X”).

Note that in the technical model, in a relational database, the foreign key relation may actually be placed on the “other” side: in the example with streets and cities, the foreign key can *technically* only be placed on the side of the streets, pointing to its city. This does not change the fact that *logically* (i.e., in the SMART Requirements specification), the only relation you can use in this example is from cities to streets, unless you specify the opposite relation in the domain model.

### 5.3.3   Examples

(TBD)

## 5.4 Attribute traits {#5.4-attribute-traits}

[⍐](#​5-entity-definitions) An attribute trait is a feature that applies to an attribute in addition to its type.

### 5.4.1   Syntax

**attributeTrait**  
   \= "unique" \[ **simpleStringLiteral** \]  
   **|** "optional"  
   **|** "autovalue" **valueExpression**  
   **|** "displayed"  
   **|** "multiline"  
   **|** "action"  
   **|** "default" **valueExpression**  
   **|** "labeled" **simpleStringLiteral**  
   **|** "group" **simpleStringLiteral**  
   **|** "opposite of" **attributeName**  
   **|** "description" **descriptionLiteral**  
   **;**

 **\# 	attributeName** \= **name**  *// either upper case only, or lower-case only*  
 **\#	simpleStringLiteral \= *//*** *a string literal, but without placeholders,*  
                            *// and without newlines, tabs and such special characters*  
 **\# 	descriptionLiteral** \= *// an HTML clob enclosed in single quotes*

### 5.4.2   Semantics and usage notes

Attribute traits can be specified on an attribute in any order. Any trait can be used no more than once per attribute.

The trait `unique` can be applied to any attribute type, and ensures that no two elements of the entity collection can have the same value for this attribute. The attribute value *must* be unique when an element of this collection is saved. The trait `unique` cannot be used with multiple-valued attribute types.

The `unique` trait can optionally be supplemented with an attribute cluster name. If this is the case, then the attribute by itself does not need to be unique, but the combination of all attribute values with the `unique` trait and the same cluster name *must* be unique when an element of this collection is saved.

The trait `optional` defines if an attribute is optional and therefore can have an undefined value. When this trait is omitted, the attribute will be required when an element in this collection is created by a process.

If an attribute has the trait `autovalue`, then it is automatically assigned a value when an element of this collection is created. The **valueExpression** defines what the value will be. In many cases the function **sequence**('some\_sequence\_name') will be used. This function will result in a guaranteed unique sequence number. 

The trait `displayed` can only be used on basic attributes and on calculated attributes, and affects the way an element is displayed in the front-end. If an element is to be displayed in the front-end without explicit reference to an attribute, then the `displayed` attribute is used. A maximum of two attributes of an entity type can have this trait: if there are two such attributes, then one of them must be of type `tuple` and the other of another basic type. If there are two attributes with the `displayed` trait, then GEARS may choose which one to use depending on circumstances.

The `multiline` trait can only be used with attributes of type `text`. Newline characters may be used in a text attribute only if the `multiline` trait is present. This trait also influences how the attribute is displayed in the front-end (typically, a multi-line scrollable [text area](https://www.w3schools.com/tags/tag_textarea.asp)).

The `action` trait can only be used with attributes of type `boolean`. When an attribute with the action trait is part of a user task (i.e., a request to the user to provide input), then the user must provide the value `true` for this attribute, otherwise the task does not complete. This trait can for instance be used to mark actions that are required to be performed outside the system scope, and would force the user to mark this action as completed (by explicitly assigning the value true) before he can finish his task.

The trait `default` is followed by a value expression, which specifies the default value assigned to the attribute when a newly created element of this collection is created. The default is used only if no value was explicitly assigned in the process; otherwise the assigned value is used. The value expression *must* result in a value of the same type as the attribute.

The `labeled` trait is followed by a label text: this indicates that when the attribute is shown in a front-end, it has to be labelled with the label text rather than the default label for the attribute (see [§ 5.2.2](#5.2.2-semantics-and-usage-notes) for default labels).

The `group` trait is followed by a group name, and impacts the way attributes are shown in a front-end. Attributes with the same group name are logically (e.g. visually) grouped together in the front-end.

The `opposite of` trait can only be used for relational attributes. Relations between entities are usually thought of as two-way streets: if person A is an inventor of patent B, it follows that patent B is invented by A. In SN3, both sides of that relation need to be made explicit on the two entity types PERSON and PATENT, and these two relational attributes are linked to each other using the `opposite of` trait. See example 1 below.

Two relational attributes of an entity cannot have the same opposite relation. Note though that “the same opposite relation” here means that both the opposite relation name, *and* the opposite entity type are the same. Two relational attributes can use the same opposite-of name, as long as they point to different entities. See example 2 below.

The `description` trait is followed by a description literal, which is a free-format text explaining what the attribute signifies: this serves as additional documentation. The description may contain HTML markup.

### 5.4.3   Examples

***//Example 1***  
PERSON **in** PERSONS \=  
   first\_name  : **text**  
   last\_name   : **text**  
   ...  
   INVENTIONS  : **multiple** PATENT **optional** **opposite of** INVENTED\_BY

PERSON **in** PERSONS \=  
   number      : **text**  
   ...  
   INVENTED\_BY : **multiple** PERSON **required opposite of** INVENTIONS

* *The attribute trait opposite of here makes it clear that the two relations INVENTIONS and INVENTED\_BY are in fact the same relation, seen from different sides.*

***//Example 2***  
TOWN **in** TOWNS \=  
   name        : **text**  
   ...  
   STREETS     : **multiple** PUBLIC\_ROAD **opposite of** IN\_TOWN

VILLAGE **in** VILLAGES \=  
   name        : **text**  
   ...  
   STREETS     : **multiple** PUBLIC\_ROAD **opposite of** IN\_VILLAGE

PUBLIC\_ROAD **in** PUBLIC\_ROADS \=  
   name        : **text**  
   ...  
   IN\_TOWN     : **multiple** TOWN **opposite of** STREETS  
   IN\_VILLAGE  : **multiple** VILLAGE **opposite of** STREETS

* *In the entity type PUBLIC\_ROAD there are two relational attributes that are opposites of relations with the same name, STREETS. In this case that is not a problem because the opposite relations are on different entity types, so there’s no confusion.*

## 5.5   Calculated attributes {#5.5-calculated-attributes}

[⍐](#​5-entity-definitions) Calculated attributes are a special class of attributes whose values are calculated by the system on the fly when needed. These attributes exist only in the logical model: no corresponding columns are generated in the technical data model, and the values, once used, are not stored with the entity.

### 5.5.1   Syntax

**calculatedAttributeDefinition** **\=** "=" **valueExpression** ;

### 5.5.2   Semantics and usage notes

Calculated attributes can be used with both basic and relational attribute types.

The value expression *must* result in a value of the same type as the attribute.

In the value expression, other attributes of the same element can be referred to by using only the attribute name.

It is possible to refer to other entities in the value expression of a calculated attribute. However, if a name is ambiguous between a relational attribute and a separate entity, then it will be interpreted as a relational attribute.

Calculated attributes cannot coexist with all attribute traits. The following lists show which traits are and aren’t allowed for calculated attributes.

* Not allowed: `unique`, `optional`, `required`, `autovalue`, `action`, `default`, `opposite of`.  
* Allowed: `displayed`, `multiline`, `labeled`, `group`, `description`.

### 5.5.3   Examples

(TBD)

## 5.6   Entity constraints {#5.6-entity-constraints}

[⍐](#​5-entity-definitions) Entity constraints are used to place specific constraints on the entity or its attributes, which are enforced when the entity is saved.

### 5.6.1   Syntax

**entityConstraintsClause** **\=** "with:" **entityConstraints** **;**  
**entityConstraints** **\=** **entityConstraint** { **sequenceSeparator** **entityConstraint** } **;**  
**entityConstraint** **\=** **valueExpression** "otherwise" **exceptionMessage** **;**

 **\# 	sequenceSeparator** **\=** *// one or more newlines with same indent level*  
 **\# 	exceptionMessage** **\=** **stringLiteral** ;

### 5.6.2   Semantics and usage notes

The value expression in a constraint should state a condition on one or more of the attributes of the entity, or on the entity as a whole. The exception message specifies what message to return if the constraint is violated.

The value expression *must* result in a Boolean value.

The constraint is evaluated whenever a newly created element is finalized, and whenever an existing element is saved (committed).

In the value expression, any attributes of the element can be referred to by using only the attribute name.

It is possible to refer to other entities in the value expression of an entity constraint. However, if a name is ambiguous between a relational attribute and a separate entity, then it will be interpreted as a relational attribute.

In the exception message placeholders can be used. In the value expressions in these placeholders, attributes of the element can be referred to by using only the attribute name. The exception message is shown to the user.

### 5.6.3   Examples

(TBD)

## 5.7   Technical data model and element commits {#5.7-technical-data-model-and-element-commits}

[⍐](#​5-entity-definitions) When generating an information system, a technical data model is created based on the entity definitions. Although this is strictly not within the purview of a language reference document, in this section we provide some information about how the technical data model is generated and how data are created, updated and deleted in the database. This is based on the assumption that the underlying data layer uses a relational database.

The technical data model is primarily based on the entity definitions. For each entity definition, a table is created in the database; the entity collection name (i.e., the plural form) is used as the name of the table. By convention, table names are always written in uppercase. Each element that is created becomes a new row in the table.

Also, for each attribute of the entity with a basic type, a column is created in the database table. The attribute name is used as the name of the column. By convention, column names are always written in uppercase.

The attribute traits `unique` and `required`/`optional` are directly translated to constraints on the database. Other traits are enforced through various mechanisms in the runtime.

Relational attributes are realised through foreign key relations. The following rules apply.

* If the relation is one to one, and one side of the relation is mandatory, then a column for the foreign key is created on the mandatory side of the relation. This column has the same name as the relational attribute it represents, appended with ‘\_ID’. The other table (the non-mandatory side) will have no column corresponding to this relation.  
  If both or neither of the sides of the relation are mandatory, then the column for the foreign key is placed on the table whose name is alphabetically lower (closer to A).  
* If the relation is one to many, then a column for the foreign key is created on the “many” side of the relation. This column has the same name as the relational attribute it represents, appended with ‘\_ID’. The other table (the “one” side) will have no column corresponding to this relation.  
* If the relation is many to many, a special table is created (a so-called link table) which has attributes for both sides of the relation, both named for the attribute they are based on appended with ‘\_ID’. Each record in this table represents one distinct relation between two elements. This table is named by combining the names of both entities, appended with ‘\_LINK’. Neither of the entity tables will have a column corresponding to this relation.

In addition to the columns derived from attributes, each table gets a few additional columns for various forms of  housekeeping (including but not limited to temporal housekeeping). These are the following columns.

* `primary_key`: unique ID for the row. This is immutable (set once and never changed) and unique.  
* `ratified_at`: timestamp of the moment that the row was ratified, i.e., marked as final by the process in which it was created. This is set once, at some point during the creating process, and never updated afterwards.  
* `created_at`: timestamp of the moment that the row was created. This is set once, at creation, and never updated afterwards.  
* `created_by`: username of the user who created the data. This is set once, at creation, and never updated afterwards.  
* `last_updated_at`: timestamp of the moment that the row was last updated. This is updated every time the row is updated (not on initial create).  
* `last_updated_by`: username of the user who was responsible for the last update. This is updated every time the row is updated (not on initial create).  
* `deleted_at`: timestamp of the moment that the row was deleted or archived. This is set once, when the row is deleted/archived, and never updated afterwards.  
* `deleted_by`: username of the user who was responsible for deleting the row. This is set once, when the row is deleted, and never updated afterwards.

In SMART Requirements specifications, these attributes can be accessed (read). However, they cannot be updated. Also, the above names are reserved: it is not allowed to define attributes on an entity type using these same names.

In a SMART Requirements process, new elements can be created and existing elements can be updated, or deleted (logically or physically).

* When a new element is created in a process, attributes of the element may be supplied from various sources at various times in the process. This information may be committed to the DB in several steps. A determination is made which is the last step (when all specified information has been supplied): this is also the moment when all explicit and implicit entity constraints are checked (including the unique and required traits).  
* When an existing element is updated in a process, then at every commit all explicit and implicit entity constraints must be met.  
* When an existing element is deleted (logically or physically), the referential integrity of the DB is checked to make sure there are no dangling references.

## 5.8   Standard entities {#5.8-standard-entities}

[⍐](#​5-entity-definitions) TBD  
While the domain model for an application always needs to be defined as part of a SMART Requirements specification, there are some standard entities that can be used “out of the box” without needing to be defined. These entities have specific roles in the SMART specs, as well as in the generated application.

There are roughly two kinds of standard entities: access entities (USERS, ROLES), and action entities (MAILS, MESSAGES, REPORTS, and DOCUMENTS). Access entities are used to control access to the GEARS runtime and the generated application. Action entities are linked to specific services in the runtime, which take action when they detect that a new entity has been created and finalized: for instance, when an entity of type MAIL is created in a SMART Requirements process, the runtime sends an e-mail.

### 5.8.1  USERS

Users are log-in identities, which are used to control access to both the default admin front-end and the generated front-end of information systems based on SN3 specifications. In combination with the ROLES entity, this also determines which actors have access to which tasks (see also [§ 2.7](#2.7-actors,-users-and-roles)).

#### 5.8.1.1  Entity definition

USER **in** USERS \=  
   username        : text **unique required**  
   surname         : text  
   given\_name      : text  
   email\_address   : text  
   mobile\_number   : text  
   ROLES           : **multiple** ROLE **opposite of** USERS

#### 5.8.1.2  Semantics and usage notes

The username is used to log in to the front-end. Note that the password is not stored in the domain model, this is for the authentication & authorization service to handle.

The email\_address can be used to implement forgot-my-password functionality; the mobile\_number is used for two-factor authentication. Both of these functionalities are handled by the authentication & authorization service.

Managing (creating, updating, deleting) users is standard functionality in the front-end; users can also be created, updated and deleted through a SMART Requirements process. The system always has one default user with username sysadmin, and role sysadmin. This user cannot be deleted, and the role cannot be removed.

### 5.8.2  ROLES

This entity holds the system roles, which are used in processes to indicate when actors are allowed to take up tasks. Simply put, if a system user has the role `manager`, then she is authorized to take up a task labeled as **`input from`** `MANAGER` in a process. For a more precise description, see [§ 2.7](#2.7-actors,-users-and-roles).

#### 5.8.2.1  Entity definition

ROLE **in** ROLES \=  
   name            : text  
   USERS           : **multiple** USER **opposite of** ROLES

#### 5.8.2.2  Semantics and usage notes

Managing (creating, updating, deleting) roles is standard functionality in the front-end; roles can also be created, updated and deleted through a SMART Requirements process. The system always has two default roles, sysadmin and useradmin. The sysadmin role has the authorization to perform system administration tasks; also, the sysadmin role has automatic authorization to do anything that any other role can, including tasks in processes that are assigned to a specific rolename. The useradmin role has authorization to manage users and roles. These two roles cannot be deleted.

### 5.8.3  MAILS

This entity is used to send mails. It is linked to the mail service: creating an entity of this type automatically results in an e-mail being sent based on the attributes of the entity.

#### 5.8.3.1  Entity definition

MAIL **in** MAILS **\=**  
   from\_address    **: text required**  
   to\_address      **: text required**  
   subject         **: text**  
   body            **: text**  
   attachments     **: binary**

#### 5.8.3.2  Semantics and usage notes

When a newly created entity of type MAIL is finalized, the mail service of the runtime sends out an e-mail based on the entity’s attributes.

Note that updating an existing entity of type MAIL has no effect beyond updating the attributes. It is allowed to update an existing entity, but this will not lead to a new e-mail being sent.

### 5.8.4  MESSAGES

This entity is used to send messages to users of the runtime and/or the generated application. It is linked to the messaging service: creating an entity of this type automatically results in message being created based on the attributes of the entity, which will be shown to the target user when he logs in (or immediately, if he’s already logged in).

#### 5.8.4.1  Entity definition

MESSAGE **in** MESSAGES \=  
   SENDER          : USER  
   RECIPIENT       : USER  
   title           : text  
   body            : text

#### 5.8.4.2  Semantics and usage notes

When a newly created entity of type MESSAGE is finalized, the messaging service of the runtime creates a message based on the entity’s attributes.

Note that updating an existing entity of type MESSAGE has no effect beyond updating the attributes. It is allowed to update an existing entity, but this will not lead to a new message being sent.

### 5.8.5  REPORTS

This entity is used to present structured information in the standard front-end of GEARS. Unlike DOCUMENTS REPORTS do not make use of templates: the information is placed in a tuple, and presented in a standard way.

#### 5.8.5.1  Entity definition

REPORT **in** REPORTS \=  
   title           : text  
   body            : tuple  
   rewritable      : boolean

#### 5.8.5.2  Semantics and usage notes

When a newly created entity of type REPORT is finalized, the reporting service of the runtime creates a report based on the entity’s attributes.

Note that updating an existing entity of type REPORT has no effect beyond updating the attributes. It is allowed to update an existing entity, but this will not lead to a new report being created.

The boolean attribute `rewritable`, when set to `true`, will have the effect that any new report that is created with the same name as an existing report will overwrite the existing report. If `rewritable` is `false`, then existing reports are not overwritten: new reports are placed alongside existing ones, with an added serial number to make the distinction.

### 5.8.6  DOCUMENTS

This entity is used to create documents of various types, for instance Word documents or PDF documents. The general mode of operation is that first a template of the document must be created, with named fields for variable information. In the SMART Requirements process, the content of the document is placed in a tuple; when an entity of type DOCUMENT is created, the runtime uses the contents of the tuple to fill the template and thus creates a new document, where the keys of the tuple are matched to the names of the fields in the template.

#### 5.8.6.1  Entity definition

DOCUMENT **in** DOCUMENTS \=  
   name            : text  
   type            : text  
   template        : text  
   parameters      : tuple

#### 5.8.6.2  Semantics and usage notes

When a newly created entity of type DOCUMENT is finalized, the document service of the runtime creates a document based on the entity’s attributes and using the template named in the document.

Note that updating an existing entity of type DOCUMENT has no effect beyond updating the attributes. It is allowed to update an existing entity, but this will not lead to a new document being created.

The `type` attribute of a DOCUMENT determines what type of document is created. Allowed document types at the time of writing are docx and pdf.

Note that the template type does not necessarily have to match the document type: for instance, a PDF document can be created from a .docx template.

# 

# **6​   Generic constructs** {#6​ -generic-constructs}

[⍐](#1.3-contents-of-this-document) This chapter contains syntax rules and short descriptions of generic and mostly trivial constructs. For the most part, when they are used in other parts of the syntax, they are directly (and redundantly, and sometimes informally) included in those sections. Here they are all collected in one place, and formally defined.

## ​6.1​   Names and keys {#​6.1​ -names-and-keys}

[⍐](#6​ -generic-constructs) Names are used to refer to various basic constructs in the syntax, such as elements, attributes, and actors.

### 6.1.1   Syntax

**actorName** **\=** **name** ;        *(\* should be UPPERCASE \*)*  
**parameterName** **\=** **name** ;    *(\* UPPER or lowercase \*)*  
**elementName** **\=** **name** ;      *(\* should be UPPERCASE \*)*  
**collectionName** **\=** **name** ;   *(\* should be UPPERCASE \*)*  
**entityName** **\=** **name** ;       *(\* should be UPPERCASE \*)*  
**functionName** **\=** **name** ;     *(\* should be lowercase or camelCase \*)*  
**attributeName** **\=** **name** **|** **simpleStringLiteral** ; *(\* UPPER or lowercase \*)*

**processKey** **\=** **name** { "." **name** } ;

**name** **\=** \[A-Za-z\]\[A-Za-z0-9\_\]**\***;

### 6.1.2   Semantics and usage notes

There are various rules concerning naming of elements, actors, attributes and such; however these are not formalised in the syntax of SN3. One general rule however is that names may not contain spaces nor hyphens, and must start with a letter.

### 6.1.3   Examples

(TBD)

## ​6.2​   Special literals {#​6.2​ -special-literals}

[⍐](#6​ -generic-constructs) Literals (generally speaking) are literal values of a given type, and are described as a type of expression (see [§ 4.3](#4.3-literals)). One specific type of literal is the string literal, which is an expression that signifies a literal value of type text.

Some restricted kinds of string literals are used for specific purposes in SN3; these are described in this section.

### 6.2.1   Syntax

**descriptionLiteral** **\= '\[.,\\n,\\r,\\f,\\u2028,\\u2029,\\u0085,\\u2B7F\]\*'**  
                     *(\* Any sequence of zero or more Unicode characters,*  
                        *including newlines and the like,*  
                        *enclosed in single quotes. \*)*  
**simpleStringLiteral \= '\[.\]\+' ;**   
                      *(\* Any sequence of at least 1 Unicode character,*  
                         *excepting newlines and the like,*  
                         *enclosed in single quotes. \*)*  
**processNameLiteral** **\=** **simpleStringLiteral**;  
**roleNameLiteral** **\= '\[a-z\]\[a-z0-9\_\]\*'**

### 6.2.2   Semantics and usage notes

The following table succinctly describes the differences between the various types of literals.

|  | String literals | Description lit’s | Simple string lit’s | Name literals |
| :---- | ----- | ----- | ----- | ----- |
| **Character set** | Unicode | Unicode | Unicode | Alphabet |
| **Newlines** | ✅ | ✅ | ❌ | ❌ |
| **Spaces** | ✅ | ✅ | ✅ | ❌ |
| **Placeholders** | ✅ | ❌ | ❌ | ❌ |
| **Special chars** | ‘ { } \\ | ‘ \\ | ‘ \\ | ❌ |

A red cross in the row Newlines means no line termination characters, such as newline, linefeed, carriage return, or anything like that is allowed in this type of string literal.

If placeholders are allowed, the literal may contain a parameter-like construction with a value expression between curly brackets (e.g. {name\_of\_client}), which is replaced with its value when the string is actually used.

Special characters in any type of literal *must* either be escaped, or are interpreted as having a specific meaning. Escaping of special characters is done using a backslash. This means that e.g. **'\\'** (a literal consisting of a single backslash) and **'\\a'** are not valid literals. Also, **'{'** is valid as a description literal, but not as a string literal.

The various types of literals are used, among others, for the following purposes.

* String literals: Any process-specific literal expressions of type text; body texts of e-mails; exception messages.  
* Description literals: Descriptions of processes, definitions, entities and attributes. In these cases the literal will actually contain text with various formatting tags, spec. HTML.  
* Simple string literals: Labels, attribute groups, keys in key-value pairs (in tuples); process names; also used in enumeration types.  
* Name literals: Only used for role names in actor mapping clauses (see [§ 2.2](#2.2-process-specifications)).

### 6.2.3   Examples

(TBD)

## 6.3​   Characters and strings {#6.3​ -characters-and-strings}

[⍐](#6​ -generic-constructs) (TBD \- not sure we use these?)

### 6.3.1   Syntax

**digit** **\=** \[0**\-**9\] ;  
**lower\_case\_letter** **\=** \[**a\-z**\] ;  
**upper\_case\_letter** **\=** \[**A\-Z**\] ;  
**letter** **\=** **lower**\_**case**\_**letter** **|** **upper**\_**case**\_**letter** ;  
**whitespace** **\=** " " **|** **newline** ;  
*(\* These ones not used? Just directly regexes \*)*

**nonzeroInteger** **\=** ( \[1**\-**9\] ) { **digit** } ;  
**sentenceNamePart** **\=** \[**A\-Za\-z0\-**9 **\-**\_**/**\]+ ; *(\* characters allowed in a sentence name. \*)*  
**sentenceNamePart** **\=** **'\[.,\\n,\\r,\\f,\\u2028,\\u2029,\\u0085,\\u2B7F\]+'**

**exceptionMessage** **\=** **stringLiteral** ;  
*(\**  
*Note: an exceptionMessage must be localisable.*  
*\*)*

### 6.3.2   Semantics and usage notes

(TBD)

### 6.3.3   Examples

(TBD)

## ​6.4​   Separators {#​6.4​ -separators}

[⍐](#6​ -generic-constructs) Separators are syntactic constructs used to indicate scoping and attachment; see [§ 2.8](#2.8-formatting:-indentation-&-newlines) for details.

### 6.4.1   Syntax

**definitionSeparator** **\=** **newlines** ;  
**bodySeparator** **\=** **newlines existingIndent additionalIndent** | **additionalIndent** ;  
**sequenceSeparator** **\=** **newlines existingIndent** ;

**newlines** **\=** \\**n**\+ ; *(\* One or more newlines \*)*  
**existingIndent** **\=** (\\**t\***) ; *(\* Same indent level (same number of spaces)*  
                                  *as preceding line \*)*  
**additionalIndent** **\=** (\\**t\***) ; *(\* Additional indent (at least one space) \*)*

### 6.4.2   Semantics and usage notes

(TBD)

### 6.4.3   Examples

(TBD)

# Appendices

# **Appendix A  Keywords** {#appendix-a-keywords}

TBD

# **Appendix B  Functions**

See [SN3 functions](https://docs.google.com/document/d/1BF1Dj4ri55FIFwNq4oYdSJ1XdXootwkb3axB0hPiVJM/edit?usp=sharing).

# **Appendix C Extended ASCII and default sorting** {#appendix-c-extended-ascii-and-default-sorting}

The next list shows the sorting order based on the default collation, which on most systems matches the US English sorting order. Note that if your system uses a different default collation, it will result in a different sorting order. 

   (space), \!, ", \#, %, &, ', (, ), \*, \+, ,, \-, ., /, :, ;, \<, \=, \>, ?, @, \[, \\, \], ^, \_, \`, {, |, }, \~, ¡, ¦, ©, «, ¬, ®, », ¿, ×, ─, │, ┌, ┐, └, ┘, ├, ┤, ┬, ┴, ┼, ═, ║, ╔, ╗, ╚, ╝, ╠, ╣, ╦, ╩, ╬, ▀, ▄, █, ░, ▒, ▓, ¤, ¢, $, £, ¥, 0, 1, ½, ¼, 2, 3, 4, 5, 6, 7, 8, 9, a, A, ª, á, Á, à, À, â, Â, å, Å, ä, Ä, ã, Ã, æ, Æ, b, B, c, C, ç, Ç, d, D, ð, Ð, e, E, E, é, é, É, è, È, ê, Ê, ë, Ë, E, é, f, F, ƒ, g, G, h, H, i, I, í, Í, ì, Ì, î, Î, ï, Ï, ı, j, J, k, K, l, L, m, M, n, N, ñ, Ñ, o, O, º, ó, Ó, ò, Ò, ô, Ô, ö, Ö, õ, Õ, ø, Ø, p, P, q, Q, r, R, s, S, ß, t, T, u, U, ú, Ú, ù, Ù, û, Û, ü, Ü, v, V, w, W, x, X, y, Y, ý, Ý, ÿ, z, Z, þ, Þ, µ

[image1]: <data:image/png;base64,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>