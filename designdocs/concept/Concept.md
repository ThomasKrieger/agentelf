A Concepts does not directly map to a class
A higher abstraction level than types or adt
as sn  exterme case a one to one mapping between class and concept

currently we do not work directly with concepts
do not use concept
and we also do not use a mapping between concept -> model
rather we add additional info to the model for stuff which can not be dirctly modeled 
through code
here we bnasically go bottom up from code -> concepts
going top down has the disandvantage that the rules and representation
of concepts are unlimited, depending on the problem domain
so it is propably better to extend the soluton domain with additional
functions to go further to concepts which are rther unlimited
and where the rules are also unlimited
as tge goal is to represent the concepts of the problem doamin directly
in the solution domain this should be useful



for agentelf for example a concept is a
model or a task ar an action

modules or components are also concepts
or use cases or scenarios
perhaps also a mathematically structure like a monoid
or error handling e.g a cross cutting concern

where we have concepts as specific entities like
contract or model or type model
and we have structure/properties of functions and class structure like
or pure
visitor pattern or monoid or idempotent...


We use the following nouns:
Artifact (entity kind)
Property (law / predicate)
Attribute
Structure, Pattern (algebraic, role-based)
Operation

based on those verbs
isA
contains/consistsOf/has
is
playsRole A in B

so a structure is basically a meta function f(a,b,c) -> structure
or template.




an Artifact can be either by a group of elements like a contract
or a model or a class of elements like an action
so basically we can have abstract artifacts and concrete artifacts
if an artifact is represented through different objects does not make it
abstract e.g. contract a is not abstract even if it is represented by different
types in the system

Operations can be either be functions or methods, e.g. bound to a specific class
we might even transform an operation to a noun like a command or event

what about quality properties (ilities) like configuriability
and views/
business rules
data
functional relations between data
use cases
scenarios?






a concept represents a complete adt
or a complete state machine


Concepts are modelled as
Refinement Types or Dependent Types or Constrained Types

wie prüfen das alles zusammenpasst:
wenn wir für alle teile ein modell haben und ein modell wie die einzelnen
modelle zusammen hängen sollte es möglich sein alle kombinatioen zu prüfen und auch ob es irgenwo
unerwartete fälle gibt
auch so etwas wie seams
basierend auf types und concepts as types
and yaml,input data as represented as types
would then allow to check reason about completeness...
offen wie viele high level concepts es gibt
und es möglcih ist ein highlevel concept nach und nach auszubauen
und vielleicht wiedet zu löshen





There are classes which directly represent a concept
but for example a module do not directly lead to source code



propably we need a mixture of conceptual types and impemented type
for example concept a is in modul a ths classand gets transformed into y



