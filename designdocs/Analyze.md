wahrscheinkich reicht eine metrik
und modelle und tests aus
um gute modelle in ca 80% der fälle zu erhalten
würde auf growing basieren,
wenn neue infos hin zukömmen muss man in der lage 
sein dass modell einfach ändern


Pattern/Templates

context zusammenbauen
was führt zu fehlerhaften ausgaben (gelerntes überschreiben?)
Wie erkenn
Wie Fragen/Context variieren?
Wie erkenn welcher Teil der Frage zu einem Fehler geführt hat?


relationship to model driven engeneering und dsls
usage of framework for dsl design
defining subsets of the modeling technology
specific rules for generating classes?
other models <-> other output fromats (json...)
agentelf oriented at the solution domain
a dsl will generate types... model related to the solution domain?
dsl in problem domain nicht zielführend da zu viele variationen
dsl basierend auf problem domain -> ergänzung, erweiterung um solution domäne
an problem domäne anzunähern
bzw um klassen einfacher zu schreiben, struktur der solution domäne zu definieren
vielleicht noch support für grammar modell?



modeling of concepts like reference typ handle
inner classes

what are the facts:
tests
model source code
depending of the task at hand


neue vs bestehnde techniken
code gen neu/Tdd bestehend...


extending agentelf?


planning modell
which steps necessary for x


prüfung der einzelnen checks
e.g. cucumber test manuell
struktur automasiert...
unit test für cucumber manuell
reports (diff verbessern)...
was ist llm basiert was regelbasiert?



Modellierung der Modelle
welche modelle sind orthogonnaö
welche operatioen sind orthogonal
e.g. änderung von operagion x ändert nicht an dem datenmmodell
vieleicht auch das al regeln explizit machen


do we need tests against llms
to see what context/prompt works best
propably checxk papers for techniques




logik/algebra:
quickcheck
für test und reasoning über types...
logik + types = ontology wahrscheinlich durch übersetzen?
source, type -> logik über llm
logik/algebra -> test regelbasiert
ausserhalb tests? für generierung/erzeugung von types?


reasoning about responsibility 
modeling reponsibilty
using reponsibilty for genarting code


extension of models 
combination of models for example fluid interfaces 
and state machines and abstract data types


mathematische struktur/proofs für uml/ontology


Reuse:
Problemstellungen
wie mit llm lösen?

pojo

stale data problem


extension model

operation:
translate
explain
test
check


concepts:
   wie modellierung
   wie beziehung zu modellen?
intermediate models 
    -> beibehalten?
    -> wo speichern?
    -> wie updaten?
basis frage welche teile bilden source of truth?
wahrscheinlich alles was regel basiert generiert wird kann gelöscht werden


prüfungen:
translate to alloy
use lambda calculus?
datalog
other?

zeitalter der Daten vorbei
interfernece über llm
jetzt darstellung der pattern ähnlich lean
und regel prüfungen/prüfbarkeit?




bei spring wird im service nur needed definiert nicht woher die daten kommen
das ist ausserhalb



variations berechnen und für tests verwenden


category theory for mapping between models


normalized java code



änderbarkeit der code generierung



uml diagramm für packages und module



alternativen, wie auswerten n läufe


Update mechanismus


filter für prompt/context

debugging
traces auswerten


mathematik für modelle


functionen zwischen modellen als weitere abstraktion


refactoring/model transformations



abstraction mechanism
composition mechanism
Space für abstractions techniken


functionale Aufteilung
    Design Space
    Algebras..
    Decison modell
    Welche arten von modellen machen sinn


Relations und algebra


DSLs d.h. einschränkung der modellierung
neue semantik
neue regeln
  

pattern für struktur 
objects, nouns
wir haben einmal generics -> replacing types
dann addition
and removal
addition bei functionen schwierig da poition eine rolle spielt
bei klassrn einfacher einfaxch am ende hinzufügen
abstact -> slots



learning/reenforceemnt learning
für was macht das sinn?

architecture modelle


algebra zu coalgebra


algebra
verwendung von haskell techniken

combinatoric


design space/space/metrics/topology
metrics, topology:
functionalität als metric invariant ähnlich energy und impuls
functions between models
abstraction as function


template based seperation
for example logging
method
log
other calls method body

if() 
part one
else
part two

or exception handling
try

catch
finally
-> patter n definieren und erkennen (modena?)
source code modell (template modell)
basically seperating methods into different parts


onthology/uml class diagram sehr abstract
mehr abstract als adt
entity relationship diagram weniger abstract
übersetzungsregelen für ontholoy -> source 
wie definieren



functional programming


category theory


types



datalog


codata/coinduction


modules/components


einsatz von ontology und uml diagrammen klären


to do static and not bound in org.agentelf.model.function.FunctionModel



architecture, how to structure project, how to structure documentation
view relation
wo ambesten variationen alternativen design decisions beschreiben?
wie jeweils beschreiben?
zusammenang test <-> SIT


Deterministic Path
if we have only refactoring/steps which do not change the function
or complete tests we can skip review



