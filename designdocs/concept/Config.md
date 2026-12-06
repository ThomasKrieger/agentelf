special adt
to allow default values and checks:

list of projects:
  name
 source-folder:
(for a list of all also generated classes including test) 

 class-folder






we need to get all source folder 
and all class

and create folder

Default value if missing (orderd)?

structure;
project/main/java
             class
project/test/java
             classes
             resources
project/model


class:
main: target/classes
test: target/test-classes




project
    src/main
    src/test
    resource/test


src:
main: src/main/java
test: src/test/java
class:
main: target/classes
test: target/test-classes


write to:
project/main/java
project/main/resource
project/test/java
project/test/resources


context-dir: .agentelf/context
src:
main: src/main/java
test: src/test/java
class:
main: target/classes
test: target/test-classes
llm:
type: GeminiBatch
model: gemini-4-argon
timeout: 300000
maxRetries: 10