scope:
unit test
end to end 
integrations test
...


We have the two contradicting reuirements
as few easy to understand tests (small) vs high test coverage
and we have first tests (BDD,TDD) or after Tests e.g. regression or based on model
Man kann jeweils technik, vorteile, nachteile, wann einsetzen dokumentieren
z.B. BDD noch kein modell source code ganz am anfang
+ wie erzeuge, wo llm anwenden
+ welche weiteren infos 
z.B. BDD gherkin tests/ scenario per hand


+ Ziele
+ wie viel getestet weredn soll
macht  es sinn tests zu haben die nicht einfach lesbar sind?
eher tests die auf regeln basieren -> wie input/output code generiert werden z.B. für Regeression Tests
man könnte sich überlegen ob man speziell für refactoring einfach regression trests erzeugt 
und daten traced ohne die dahinterliegenden regeln zu leenen und
und nach dem refaxtoring wieder wegwirft?



in der ersten version unterstützen wir die folgenden test arten:
bdd tests
parametrized tests
simple unit tests (direct from prompt)


next:
recording (für regtession tests)
mathematische eigenschaften prüen


pattern based tests kommen später



arten von tests:
unit test über default prompt (ganz einfache funktionen/klassen)
ggf ein unit test pro methode
später


über eigenen prompt
ebenfalls für einfache klassen
aktuell umgesetzt





Test Design Space:
What to test
Scope
state
algebraic
-> sollte zu orthogonalen test führen
Design Space abhängig vom Scope:
Enfachste ene Methode:
Art der Objecte (Variabilität) und String, Objecttrees (z.B. Template..)
Aufruf anderere Methoden innerhlab der Methode
z.B. logging
testen von crosscutting?
State Methode oder ohne State?


dann Methoden Einer Klasse (State)


dann Module







bei testtreiber und gherkin tests können die tests auch über llm
oder andere tools generiert werden
wobei hier die änderungs/updatre problematik entsteht e.g. wenn über llm
100 testgenerieert wurden und dann llm neu generiert
müssen alle geprüft werden


ziel muss es sein die tests schnell lesen zu können 
und schnell zu verstehen/zu prüfen
Daher darf es auch nicht zu viele tests gegeben
relativ high level
-> hierfür gibt es techniken z.B, szenario grundrisse
-> ähnlich bei java normalisierte pattern based struktur
offen: wie am besten modellieren
wahracheinlich man hat n eingabe daten und generiert dafür dann einen paramterisierten test
vielleicht führt das auch dazu dass man kombinatori tsts mit gherkin
oder unit tests verbindet um nicht soviel testdaten generieren zu müssen?
oder einzelne gherkin tests generieren lassen um kombinatorik zu testen?
wahrscheinlich geschickter -> ähnlich wie source code generiereung




sollte wahrscheinlich zu einer ausgewogen struktur führen




later parametrized tests


alternative sind template basierte tests


in der ersten iteration über prompts umsetzen
danach einer der da immer sehr einfache struktur 
interessant das über template umzusetzen


wie testen
abhängig von art der zu testenden klasse

unit test: 
Erzeugen:
Eigener Prompt mit includes
pattern based (create pre condition post condition.. model bases):
Basis Strutkur
Given
When
Then

we create n methods with this structure:
Given
When
Then
each of those blocks is either java or a prompt

Given: list of options
When: List of options

Then: prompt/
function based of given/when?
does it make sense to support tables similar to fitnesse?






Ziele:
Einfach
Input/Output und beziehungen zu erkennen
Test, prüfung des design der klasse
hohe testabdeckung
test bei nuer Klasse
Regressionstest bie refactoring
Refactoring bei refactoring der zugrunde liegenden klasse
-> teilweise erreichbar durch pattern


Unit tests zeigen welche input daten es gibt
und die beziehung zwichen input zu output
-> Beziehung zu abstrakten, high level regeln, konzepten





was mocken
problem eingabe daten/test builder...
ggf combinatorik (mehrere methoden hintereinander)


zwei fälle:
    from source
    from modell (description what to test)

Start with from Source



Test Types:
    Unit Tests
    Modul/Component Tests
    Integration Tests
    E2E Tests

Initial test structure

given
   statement
   prompt
   statement
when
   statement
   prompt   
   statement
then
predicate
loop?

open java
template ?
activity oder elf
what about assignment



Unit Tests:
Always at the class/Unit it is used
    NoTest
    LLMMtest: Prompt
    RuleBased: Open

the test model should not specify specific tests
but how to generate multiple tests
for example how to create variations of input data

based on and and or:
based on sets (combinatoric)
names: ...
methods:
combinatoric...

Test builder 
   standard test builder 
   test builder für domäne 
   teile der tests vorgenerieren + anderen teil z.b. prüfungen ergänzen lassen
   pattern für test mithlfe pattern detection erkennen und erweitern


first pattern
given/when/then tests based on testbuilder
assertions and probably mocks


probably easy to formulate checks for rule based:
1) No Exception, pure, complete
2) if value x than result y based on good data structures on the input and output
3) 


Open: How to check the Texts
Types of checks
How to implement the other types:


Unit Tests: One Method/One Class propably multiple Objects

All other additional:
one verb/Method multiple Nouns
one Noun multiple verbs (order of verbs)
Combination of multiple Nouns and verbs


So we have:
UnitTest:
single method
multiple Methods

UnitTest Multiple Classes (where to describe?)
single Methods multiple Classes (classes implementing interfaces)
multiple classes, one scenario



Basically Tests are based on other models
+ Variation
+ Data Creation

so mock x

Drei Fragen:
Was wird getestet
Wie wird getestet
Wo wird getestet

Nach möglichkeit was von den beiden anderen fragen getrennt beantworten
Was: Beispiele
Meta Daten (Propety besd Tests)

offen beispiele im modell oder später im source code?
nehme n beispiele im modell, eigentliche veispiele im Source code (nur meta data)

Refactoringsmöglichkeit der Tests wenn sich die Implementierung ändert!
e.g. klassen verschieben, neue paramete hinukommen...

Test stufen: Unit/Integration...
Scope: Modul/System/einzelne Methode einer Klasse..
e.g. Scope des Tests (wo und wie definieren?)

Vielleicht macht es Sinn die ganz einfachen Unit Test pro Methode jeweils an der Klasse zu spezifizieen
Was -> Testabdeckung sollte einfach erkennbar sein

wenn man meta modell, meta daten hat sollten. beide wege funktionieren
meta -> instanzen
instanz -> meta

offen: brauchen wir mehre modelle für tests
oder nur eine art?

benötigen wir stereotypes?


invariants, übergänge inpit -> output als relations
oder functions

rules um testdaten zu generieren -> variationen
vielleicht aus produktlinien


kombinatiorik: unit test testet x dann muss im modult test dies getestet werden
tests als doku -> für die nutzung von klassen, modulen

vielleicht input und output als relational data modellieren
und normalisieren

wie teststufen, testabhnängigkeiten modellieren?


model of the seperation of the different tests test a test unit from a to b
test b from .. to ...
test aufteilung (scope überlappung)

alle tests haben eine sehr reguläre meta struktur
input + sit erzeugen
methoden aufrufen
ausgabe, state prüfen

offen welche teile als teil von agentelf
welcher teil teil der application/getrennt?

zusammenhang mit bdd
andere statische checks?

combining statische checks, model checks and tests
hypotheses <-> test

how to test/how to mock for example gradle tool api

vielleicht test ergänzen+
kombinatorik aus modell erzeugen list scenarios -> scenario llm
am einfachsten e/r domain model und adt

schwierig text/yaml...
vielleicht erst kombinatorik erzeugen lassen?
property based testen?


Classification:
Type of CIT
Scope: what to mock
Input -> Output/State
do i have a model for input output?
relation to other tests
what happens at refactoring 

relation to static checks?


the following relations exist:
input -> output
input -> input (not every data neccessary, possible)
test a -> test b
test -> SIT


basically it would be good if there were good defaults which can be overriden

check for concept -> what can go wrong
how is it tested?
how can tests be reviewed?
tests as examples, for easy review!!
easy to understand
and flexibility: refactoring should not change the test
desribed from business perspective
examples
but also all inputs can be exeuted -> complete coverage
all scenarios are tested


basicsally two dimensional
1 scope
2 sit


vielleicht erstmal wie man modellieren. will
und was das ziel ist
erst dann die umsetzung


wir haben das update -> refactoring problem
keine abstraction, viele variationen nicht einfach zu prüfen

bestimmen was für test verwenden (über llm?)
similar to rules in claude code?
+ regel basiert?
+ was mocken?


