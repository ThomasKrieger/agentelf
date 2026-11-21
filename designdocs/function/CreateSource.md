# Overview

We use mutliple layers to make the decisions the llm must take as small as possible

Conceptual, Requirements -> Model -> Intermidioate -> SourceCode

We allow the LLm to genarate the Model using a DSL like for eaxmple
multiple UML Class files

In the Model is basically defined to map it rule based to the intermediate model
we use marker (state,... ) to define the rule based transformation where not clear
allowing the llm to change the result of the intermediate Model

The intermediate Model resembles the source code with llm prompts
So here is clear what methods and classes shcould exists, only the implenetation of the mehods
must be translated from the llm

We need to give the llm a good prompt, e.g., know which classes to include and probably static method
inlining 

# Use Cases

create Unit Test for Class

Test multiple Classes

Model To Source

create class?

createTest/createClass:

sourceOrClassFolder
isTest
toTestFolder
package
class
prompt
includes

d.h. eine Sub Task die von den einzelnen Haupt Task aufgerufen wird:
ModelToSouce
    transform model to toSource
    process one after the other (later perhaps order?)
    add to referenceNeeded
    call sub task
    loads all includes
    if java files add to referenceNeeded 
here we define the implementation inside the model


ProcessPrompt
     loads all includes
     if java files add to referenceNeeded
     call sub task
here we define using the prompt

    public String addAdditionalTypesToPrompt(String packageName,
                                       String className,
                                       TypeRepo typeRepo,
                                       String prompt) throws IOException {

special case only model exist:
create a special implementation with all implemented methods and special prompt
do not implement
