clonen sourcebuilder
dann umbau auf neue struktur
testtemplate
test über test modell für typerepo
2 methoden testen/2 modelle


methods:
override
final/default
als modifier (weitere modifier?)
oder methods
und default-methods:
name
arguments:
we need a two step approach for
methods with argument calculation
and override 
perhaps first override than tests than
method argument calculation





test für modelToSourceWithoutLLM


InterfaceBuilder ... umbauen (add builder)

getter
setter
data at interface

templates/pattern über functional programming
functional programming anschauen
modell lenses...

refactoring
either static or by llm
llm could use a recording test generator (replacing implementation)
this requires llm multi file update support
or one file after the other llm refactoring?

update

report

module


extractedinterfaces

functions 
   final flag
   implements, extra method?
   auf methoden gehen?
   ohne functions?
   implements, overrides
   was ist mit orthogonalität?
   änderungen?
   function selection über apply?
   needs field
   bzw methods... (automatic interface/field genrations)
traits sollten damit funktionieren
double dispatch später
dependent types (basierend auf daten) klären

gherkin: uml/type like syntax
refactoring/retransfarmation von gherkin?
sollte ja einfach verständlich sein
daher nicht so kritisch wenn beim übersetzen durch llm fehler auftreten
sollte auch nicht soviele tests geben


modul struktur + tests
test modelle/modul struktur/test zu implementierung zu modul struktur <-> beziehungen/orthogonalität


logische/algebraiche Beziehungebn zwischen den Daten/methoden
Techniken zum reasoning wie darstellen
welches modell
logik: datalog oder ontologie
vielleicht auch sql?



Design Space
Verb/Obeject/Noun vs function/domain
vs
1. How it is structured as a set of implementation units
2. How it is structured as a set of elements that have runtime
   behavior and interactions
3. How it relates to nonsoftware structures in its environmen
vs di
vs c4


explizit and implizit dependencies
Concept	What it describes
Temporal coupling	A component must be called before or after another component.
Common coupling	Components share global state.
Content coupling	One component depends on the internal implementation of another.
Semantic coupling	Components depend on common domain assumptions.
Behavioral coupling	Components depend on another component's behavior or side effects.
Control coupling	One component influences the execution path of another.
Configuration coupling	Configuration properties influence each other's behavior.



trennen diagnostisch und user facing logging macht wahrscheinlich 
keinen sinnn --> nach und nach werden diagnostische melungen auch zu
user facing (villeicht contwxt... bei fehlern ) -> report um alternativen aufzuzeigen?
später -> prüfen ob das sonnvoll ist, wie umsetzen?
entshciedungslogik in den logs?
test über logback mechanismen


spring component struktur
    -> sowenig wie möglich components
    -> nur wenn notwendig z.B. wegen test
AgentelfModelToSourceModelTest tests mit llm erweitern
include auch für folder + sub folder
sequence modell
test modell -> alternativen, multi step
test steps basierend auf gherkin erzeugen
modul modell
jeweils schauen was das für erweiterungen bei adt und type modell mit sich zieht
support für tdd/bdd?

othogonalität der modelle aufzeichnen
-> tests orthogonal machen
dependecy modell

search/filter

test refactoring schwierig
andere refactorings sollten einfacher sein?
bzw wahrscheinlich test fest source refactoring und dann
source fest test refactoring

do we need include fields?
structural types when we generate the classes by llm
-> type independence/
whichntechniques allo orthogonal solutions?
make the models orthogonal
techniken um orthogonal zu formulieren
what do we want to describe
what do we want not describe
vielleicht erstml starten und dann nach und nach abtrennen/themen entfernen?
und auch von abstract zu concrete und umgekehrt

metriken machen nur auf source code ebene mit 
code der alle tests erfüllt sinn
heuristiken und regeln um modelle zu erstellen 
macht das finden einer lauffähigen/guten lösung schneller
offen ob das notwendig ist
offen wie viele lokal optimale lösungen es gibt
und wie groß der lösungsraum ist

vielleicht bei multiple file änderungen erst plan
dann änderung durchführen

FromClass
    @Override
    public void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented) {

    }

retry bei sequence diagrammen?
d.h. loops...
vielleicht ausserhalb des sequence diagramms
über prompts ? (als methoden ?)


skills/prompts/variations/pattern/multi steps/api design/search/filter/growing <-> components
context zusammenbauen -> filter, suche
pattern beziehen sich auf struktur -> enatehen durch modell


drei formate: Human facing/ llm facing/ rule facing


plan 
bottom up
top down

eigentlich im wesentlichen zwei anforderung:
für menschen gut verständlich
kleine schritte für llm
wahrscheinlich trennen:
für llm context größe, quelle -> ziel nah beianeinander
für mensch -> größe der dateien, concepte
menge zu schreiben -> shortcuts
d.h. klare trewnnung zwischen llm Formaten und Mensch lesbaren formaten 
ziel ist es ein menschen lesbares format zu erzeugen
bei llm wichtig dass n alternativen ereugt werden (alle möglichen alternativen)
tests gegen llm schwierig -> offen ob und wann das notwendig ist



die api problematik e.g. wenn api schlecht definiert ist auch der code schlecht definiert 
-> mögliche lösung mache tests unabhängig von api
-> code einfacher änderbar machen
-> prompts + tests unabhängig von api
-> api refactor bar machen



getAllMethodsToBeImplemented
default method and implemented abstract classes stop getAllMethodsToBeImplemented
erst bdd test dann implementieren
support für default methods bei variants
und types (über property?)


config/sring struktur und packages
welche packages sollten spring beans enthalten?
ci buch durchgehen
aktuell zuviele?

sequence diagramm design überlegen
 wie return werte definieren, wie damit umgehen?


tests für steps

create Mock classes


wie mit änderungen in mehreren dateien umgehen?

wie wahreheitsgehalt definieren z.b bei Hypothesen über die daten
oder prompt/doku vs test vs source


da ja grow by test vor llms kam
wird es hier erweiterungen/änderungen geben



test arten: externer input/output
logging (cross cutting)
abhängig von complexeer datenstruktur -> daten problematik
welche test arten/probleme gibt es
wie können diese gelöst werden?


promptToPrompt list
oder eher bdd modell
im moment wahrscheinlich einfacher
geschickter


tasks über sequence diagramm
llm response parser


in .agentelf/build  erzeugte dateien ablegen



cucumber tests anhand n testfälle erzeugen und dann pro testfall cucumber file erzeugen
    dafür bdd test modell
modul/conceptual modell:
conceptual model for agentelf
explicitly define which packages contain spring components
-> easier for test
implement class with comments?
test arten


vielleicht modul modell -> zu plantuml?
verschiedene typen von modulen
erstmal ein modul modell dann zusammensuchen, in jedem modell/package
arten von modulen:
ddd/objecte/aggregate root
Services
one service and external interfaces
internal
jeweils wie gesamt komponente testen/testarten?
stereotypen für tests
relations/links


wenn man davon ausgeht dass llm gut alternativen erzeugen kann?
categorisieren?
-> eher metriken?
vielleicht techniken um context zu verändern
weitere aöternativen
x, ausprobieren?
variabilität zu erhöhen?
sicherlich auch tests entscheidend
bedeutet wir benötigen eine gute heuristik:
komplexität, nicht linear
verständlichkeit

die einzelnen module/componenten beschreiben
jeweils definieren wie sie getestet werden
-> test regeln und pattern aufschreiben


functions aus adt in extra modell
-> auch für types functions nutzen
-> später





prompt -> model for tests


modul modell später 
aktuell schwierig daraus code zu generieren
das wirklich praktisch zu nuzen



test infrastruktur
  benötige ich ein modell was wo getestet wird?
  vielleicht modul modell

sequence diagramme
     beschreibt jeweils ein scenario
     d.h. mergen von mehren sequence diagrammen
     später

functional
    higher order
source -> model
report
update:
erweitern
ändern



zur daten spezification:
https://github.com/cel-expr/cel-spec/tree/master
vielleicht functional
+ weitere?
oder: https://cuelang.org/?utm_source=chatgpt.com

  


wie tests für seams erzeugen
tests mit adapter für refactoring?


Die Datenmodell truktur wird entweder über 
class modell, e/r modell, ADT beschrieben
die inhalte dann über n aus x...
und regeln x < 2
und functional beziehung (links)
erforder wahrschienlich eine integration von begrenzungen (könnte funktional erfolgen)
um n daten zu erzeugen
oder Beispiele
vieleicht kann man die constraints schon im builder hinterlegen?
aktuell setzt man das nicht um da zu aufwendig
mit llm wahrscheinlich machbar
offen wie als hypothese kennzeihen (llm im hintergrund angelegt)



es ist schwierig zu beschreiben welche fälle unmöglich sind
eigentlich ist es nicht schlimm wenn eine klasse mehr erlaubt als eigentlich aktuell 
auftreten kann
z.B. TypeRepo unterstützt mehr update cases als aktuell möglich
macht aber wenig sinn das explizit einzuschränken wenn es möglich wäre
tests die die bisser nicht möglichen fälle testen macht aber auch keinen sinn
vielleicht kann man an den vorglegartne testd it schneiden was für fälle 
mölch sind und dann prüfen ob der nachgelagerte type repo tests
diese test fälle auch abbildet?


rollen bei create:
z.B. auch key/value


change Model/refactoring/growing
eigentlich darstellung nicht so stark typen basiert da man ja die typen verändern will
neu gruppieren
vielleicht erst neu gruppieren und dann neue methoden 
sollten implizite abhängigkeiten erkennbar sein
und seams/borders
auch daten abhängikeiten/test trennungen...
wenn man vom growing bild ausgeht
gibt es äste/skelett also zentral punkte von denen dann die leafs 
abhängen
diese sind konzeptionell/explizit zu markieren
vielleicht makieren von methoden/labelen und dann nue zu ordnen
umsorrtierungstechniken verwenden
herauslösen/
vielleicht erstmal neu gruppieren (anhand labelen oder neue znetrale stelle 
mit neuen interfaces und dann bestehende struktur darauf aufbauen)



gherkin tests aus prompts erzeugen muss ich noch analysieren
was da die beste vorgehensweise ist

wie funtkioniert x für änderung modell mit hilfe llm erzuegen

aktuell:
TypeRepo add inhertiance bei agentelf -> tosouce model
offen ob ich ein löschen usw wirklich benötige
und cachen
aktuell fehlt jars einlesen und hierfür inheritance tree bauen
prüfen beim einlesen über klassenb`




1) prompts für unit tests/feature files/step functions, hierfür modell ohne llm speicehrn
2) test modell -> e.g. erst modell erzeugen und dann daruas unit tests oder step functions
3) functional/sequence: automatische berechnung der argumente
4) backwards tomodel


neue art methoden zu spezifizieren:
name
arguments
statements:
prompt
call
...
arg....
call support for dot notation
automatische zuweisung (context)



die drei wesentlchen punkte 
abhängigkeiten
und darstellung
komplexität
-> module um abhängikeiten explizit zu modellieren
und dependent types und typestates
wie könnte ein explizites modell dieser abhängigkeiten aussehen?




Andersformuliert:
Ziel Lose gekoopelte anzahl von Komponenten die in sich wieder aus lsoe gekoppelten 
einzehl teilten bestehen (rekursiv)
ausgewogenhe lösung
-> welche technik wann wie nutzen um das ziel zu erreichen
z.B. schon beim erzeugen mit modulen und grenzen arbeiten
oder erstmal mit tests/szenarien
was jeweils genereieren lassen?
e.g. beim erzeugen hat bman jeweils ein start eingabe -> generirtes ziel
haupt technik growing also nicht top down oder bottom up
sondern mit kleinen zentralen komponenten starten und dann weiter eintwickeln
aslo module erst später defineiren, ggf auch automatisch vorschöagen lassen
creqte im wesentlcxihen auf adt/type oder beispiele und beispiele über prompt 
erzeugen (hierfür vielleicht noch einfaches modell)
-> einfaches ausmultiplizieren?
-> welce variablen?
templates/struktur vorgeben (offen ob dsa notwendig ist?)
vielelicht ein einfaches mustache tempalte?
erstmal für jede funktion e.g. create/change eigene techniken
eigene actions -> offen ein bisschen bei modellen?
auch jeweils eigene modelle?


add generated sources/classes z.B. antlr from target to
LoadSourceAndClassFolder


generate for an adt all possible values
dependent/independent -> test
potential values
nicht immer interfaces aber eine function benötigt z.b. 
nur n variablen
oder auch reihenfolge unabhängig
-> implizites wissen
welche informationen muss man vorgeben wie z.B. potential values
welche können berechnet werden wie z.b. abhängigkeiten?


abhängigkeiten sind wahrscheinlcih die entscheidende 
information für verständnis/änderungen 
am besten über analyse des byte codes
+ moddule/grenzen/seams
+ wir haben allerdings mehrere arten von abhängigkeiten:
+ statische abhängigkeieten a uses imports extens call b
+ dynamisch a muss vor b aufgereufen werden
+ daten abhängigkeiten wenn wert x dann ist variable y = 5
d.h. wir benötigen techniken um auch die dynamischen und daten abhängigkeiten
explizit zu machen


structural types:
a class uses an interface and there is maping of other classes if they have
the same methods as the interface expects to this interface using an adapter




if a test on unti test level is enough depends on 
if they are independent e.g. if we kow all input constellation for the class
and all constellations occour
first the class could work with more than actually needed
basically meaning/definition of orthogonal
(e.g. based on interfaces)
perhaps with llm easier to achieve
documentation
tests dependent on all possible values
intresting especially forbiddne values
values which can actually not happen?
how to reason about this
how to represent dependent types in java


modelle mit target
speichern action
     file-output
     ouput bei 

target handling:
    prompt target = file 
    model target src folder (root dir either test or main)



action prompt für gherkin tests (multiple files)
step functions
    offen step functions struktur
    wie step functions testen?
multiple classes
hierfür end to end test:
   pro task ein test
   call llm und save überschreiben



usage modell -> verbindung mit concepts und bdd tests
perhaps a very easy model?



delegate pattern
z.b. projekt struktur
oder context
änderungs erweiterungs problematik

bei methoden aufruf usammenbau vielleicht context object einführne zum kennzeichnen
das dies zusammengebaut werden soll oder @missing
irgendwie muss man kennzeichen was benötigt wird
vielleich wirklich context objekte?

g( context , needed: a,b,c )
irgendwie kennzeichen das context verwendet wird

target in yaml für action (complete path)
src and class folder as list
later jars

-> beschreibung z.B.
typerepo
generate gherkin tests
   -> neue action pipeline
use step functions:
missing seperated 
each test in...
<TEST>
</TEST>

-> kombination mehrere llm aufrufe
-> welche daten wurden wo geschrieben
-> verarbeitung der daten (untersxchiedliche parser, fehler fälle)


target wahrscheinlich in model(oder defaults in model/from action)
depending on model type
aber z.B. create Step Tests normales typemodel
extra config für bdd tests



design of delegate template
for example for using for default values:
Class -> default + loaded values
if loaded value = null return default



prüfenb calculation of methods parameters-> induced parameters
propably similar/also to need solve 
function based on structure/make function independent on specific parts of the structure




modelling der verben:
test driven oder normal
verb: state, object input -> following state, output
can be modeled by algebraic laws: 
    abstract data type
    functional laws
composition
decision?
input/output table
state model?
invariants
ist die frage ob wir die parameter der methodem generieren können
wie immer n optionen


We basically have the following use cases/processes
requirements (promt/text) -> BDD/TDD tests + Model -> Source
Model -> Source -> Test
Source -> Model -> Test/Model -> Source
auch Model -> Test -> Source?


kategorien von tests
wasi sit einfach was ist kompliziert zu testen
test techniken sammeln (unter concet/test)
builder nicht alleine testen da wenig logik und schwierig input/output zusammen zu bauen
builder eher strukturell -> rule based generaton
TypeRepo dagegen relativ einfache eingabe daten (Handles)
und einfache ausgabe daten -> gut zu testen



bedeutet dass wir auch andere vormate untertützen müssen
feature file
tables...





llm kann/muss mehrmals aufgereufen werden:
z.B. prompt is x
then use this action pipeline


test modell:
was wird wo wie getestet (aus welchem modell wird das erzeugt?)
wie erzeugen -> wie daraus test implementierung erzueugen


test generieren:
wie currnetly support 3 types:
prompt based
gherkin based
table based/parametrized tests






collecting stuff which needs to be added to the prompt
treat prompt more like a context not only as string
thos makes testing and changing and so on easier
-> also think about decision from lmms collectimng to make it cacheable...
and to let it override




gherkin tests
unit tests mit tables (parametrized tests)
von llm tabelle über tags oder multiline erzeugen lassen
und dann in md tabelle oder csv.. umwandeln (gut lesbares format)
neue projekt struktur
auch regelbasiert erzeugen?
aktuelle these:
gherkin tests für komplexe klassen und csv md tabellen basiert
diese gherkin tests und tabellen über llm erzeugen lassen
und step funktionen erzeugen
macht die tests leicht lesbar
gleichzeitig wenig aufwand diese zu erzeugen
-> defineiren der prompts
erstmal über prompts, regelbasiert später
interesaanst dabei what to include
grouping of step functions
modell für step functions


refactoring/uodate support planen
modell typen (type vs adt was fehlt noch)
was wofür verwenden?

nicht plan sondern modelle...



endtoend test
eigenes projekt 
nicht als agent jar sondern über unit test -> wird nicht funktionieren?
könnte sogar in bestehenden projekt funtkionieren
nur dass ich test klassen dann im projekt habe
später kann man auch einen eigen maven task verwenden
extra beans für llm sufruf und für das speichern
am besten erwarteten prompt aus test utils zusammenbauen e.g. erwarttung
aus source builder + model... ?


logging
error handling
validation
-> crosscutting design




sequence diagramme/funktionale diagramme
wie umsetzen
auch für gherkin tests?
using tdd is propably less effort than first implemtation
and then test generation
sequence diagramme auch für tests nutzen?
macht das sinn
wie könnte dasaussehen?


prompt aucb bei immutables


type umbenennen
TypeRepo aufteilen import calculation and source for
llm auftrennen?



jar einlesen
package lookup
TypeRepo beschreiben:
package lookup
resolve classes



usage model
depenency usage for gherkin tests
improvement usage for code generation



Builder as pattern



multi step pipelines
combine pipelines


Klären sequence Modell/funktionale Modelle 
für testfälle
wie generieren: source -> model
für codegenerierung


tdd modell
start simple
we propably do not have so many cases?
as part of type
similar to type

tdd modell similar to toSource
Modell propably only intermediate?


macht es sinn stärker auf bdd/cucumber zu setzen
step funktionen erzeugen lassen und dann tests schreiben
da ja code schreiben einfacher wird?
propably works good with usage model


pattern/template:
generate classes though builder




concepts auflisten
mapping auf klassen
wie kann es bei erzeugen von tests und
klassen helfen?
zwei richtungen modell -> concept
concept -> modell
perhaps only necessary for second demension
or what is modeled in multiple parts
based on ontology but propablyalso on algebra (properties of functions)
builder for models
e.g. high level -> low level model -> source code
small steps


method
   existing?
or simply missing no prompt

call:
  - method:
    class
    prompt

  - function:



type resolution:
   als sequence diagram
   -> update mechanism basierend auf java parser
   -> add method to x
   offen wie call (wie modelieren?)



process by prompt erlaubt eruegen des prompt als vorstufe

sourcebuilder also for update
dow we need merge?

add given when then
extend test?


default method in interfaces
needsFields bei Interfaces

end to end test wahrscheinlich am besten über eigenes projekt
wobei das auch schwierig ist insbesondere wenn man mehrere yaml files/tasks ausprobieren will
vielleicht eigenes maven plugin das n mal ein jar ausführt von der commando zeile?
und zwei konfigs checkClass insted save (date name im task
und noop for llm
oder in tasks zwei properties check against
llm prompt
class file ? propably not necessary?



change:
createModel
invalidate dependent tests
edit prompts
support for refactoring -> änderungen im modell in source nachziehen



handling from
java.lang.reflect
Interface Type

better name for Type -> javatype


remove
ProcessPrompt
look at
forEachSourceModelCallCreateClass
process dokumentieren, als actions (high granular)
Basic Process:
MdelToSource
For each Model
createPrompt (all methods, class)
add additional Classes
add additional Prompt (only on class)
call llm



klären welches modell für method calls
functionale aufteilung#
macht es sinn actions zu modellieren?



the problem we currently hav is that we can not process 
the prompt
e.g. includes inside the prompt



create model:
method, felder usw über soot
wenn man source ins model hinzufügen will benötigt man javaparser
soot kann man eigentlich auch für die prüfung der felder/methoden usw verwenden.
Macht wahrscheinlich sinn ein ToModel package zu verwenden






variationen bei sequence diagrammen

prompt erzeugung für die unterschiedlichen Arten:
hierfür sequence diagramm + variationen
Test
   bei test reicht es wahrscheinloch wenn prompt nicht vorhsanen einen satz zu erzeugen
Class From Model
(From source macht wahscheinlich erstmla keinen sinn)
report
+ tests
mit all den vorgelagerten teilen load context, icludes...

pattern für tests

update mechanismus


model aus classes erzeugen
query mechanismus für java code?

bei Test path auswerten
path:  "/Users/thomas/workspace/agentelf/src/main/java/org/agentelf/sourcebuilder/ClassBuilder.java"


bei includes klassen erkennen und benötigte andere Klassen hinzufügen
(templates)


Dokumentation warum:
regeln machen sinn basierend auf warum
wenn hohe variablitität dann wende regel x an
d.h. man kann diese gründe als eigenschaften formulieren + anwendung regel
ggf überschreibung von regel mit begründung?
einfach warum zu beschreiben hat nur relativ wenig operative auswirkung




ToSource beinhaltet alle methoden -> zu ADT um die Funktion zu bauen
und den SourceBuilder
SourceBuilder nur verwantwortlich um methoden und klassen über java poet zu bauen
und alle typen zurückzugeben

ToSource hat im wesentlichn die Aufgabe methoden den Typen zu zuodnen
daher die Frage ob man das wirklich vorher über das type modell macht?
Vielleicht auch ToSource -> serialierung als TypeModel


bei context erzeugen


Abbildung gemeinsame Funktionalität:
über Interface default methods
im Interface list aus getter/setter for field
verzicht auf abstract classes
oder needed fields


error handling

packages:
  - name
für report?
speziell für types
  - 2 arten e.g. package + packagelist


model für toSource
toTest...

sequence diagram
-> reihenfolge
aufteilung der funktionen
start bei action


Support für inner classes like:
TypeSpec.Builder

Constructor
   erstmal über add comment
static methods
creation
ToSource und JavaPoet über einen Builder erzeugen
Annotations
implements
später state machine/buider über stereotyp -> benötigt method stereotypes 
wenn state machine
macht aClassModel modell mit interfaces und classes... wirklich sinn?
behandlung von abstract class und class extends class:
wahrscheinlich später bie refactoring benötigt?
erstmal weglassen
extends external class (string)
wenn als ziel von transformation vielleicht anderes format für declaration 
mixin support?

statt umltypes ontology?


check lombok builder
to create models through llm+
or better use yaml?
use action for this


combine multiple tasks


imports
mixins 
sowohl bei adt als auch state
include on method and class ebener
um dateien oder klassen in den context aufzunehemen


MethodBodyBuilder:
addMethodCall
for composing method calls (complete rule based)
open for sequence diagram (only include?)
variable binding
literals for example for tests



higher order functions:
beispiel actions
mathematische strukturen?
typen von functionen?
apply
signatur der methoden vorgegeben


refactoring:
besser Source -> Source -> ggf Model
oder Source -> Model -> Model -> Source?
für context vielleicht auch automatic include of static methods
delombok?



modell für function decomposition
f(A,B,C) =   calculate( get(A) )
higher order functions are simply functions which have function as input parameter
or output parameter
macros are also higher order functions which get applied during code generation


createUnitTest
types:
calculteType Action
createPrompt Action


uml aClassModel diagram um struktur/verantwortungen zu dokumentieren
wie einzelne klassen definieren:
state diagram
... offen/klären


building prompts:
usage model
selection/templates for test
category
welche infos habe ich:
modell
class (für test)

AbstractState/Interfaces für State
erfordert InheritanceGraph
oder stereotype create interface for x...
stereotype: model -> ToSource
und dann apply toSource
or operations bzw action: createInterface: a, b, c


Code Generation with Report:
Model -> Source
Source -> Model
diff Model and if o.k. update



overview:
when to use which model?
not one or n standard models
but many types of models
where are missing models?


test

external view/modules

update mechanism


include/uses bei modellen


offen: wie einzelne klassen spzefizieren?
komplexe klassen vs uml aClassModel modell
+ inside/outside?


pattern/template/stereotyp
wir verwenden keine templates sondern builder und transformationen
und llm prompts 
pattern machen wahrscheinlich als adt sinn
erzeuugt über llm
über stereotypen können pattern ausgewähtl werden z.B.
service -> annotation x
pattern können für usage modell verwendet werden
erkennen von pattern über bestehende modelle
transformation von pattern zu template über llm




adt -> builder basierend auf templates
model zu model transformation

compiler fehler für refactoring benutzen

erstmal prompt/template based
nicht sequence diagram nachbilden!
eher macro + template + prompt
sequence gut für dokumentation nicht gut zur code generierung
sequence diagram (ohne loops..) vielleicht mit macros?

offen:
activity diagram
bpmn diagrams
für services?

support für crc like design
(responsibility + collaboration)

wie previous state konfigurierbar machen + state machine
wie erzeugen?



doku als report generierung:
overview
how is x used?


bestehndes projekt
beispiel deka bank
tabelle, feld, wert
TableFieldDescription -> mehrere (ADT based)
llm aufrufe integrieren



include mechanismus
multiple groups -> similar to skills


mixin + interface(trait)
zwei unterschiedliche konzepte

function composition


wenn keine methode zugeordnet wurde utility klasse erzeugen (static?)


meta functions
functions between data for example for test
f# types
e/r model

schema for external data

verschiedene arten von Klassen/Use Cases/Design Space

test modell:
alternativen:
   prompt: ggf mitgeben was gemockt werden soll (initial prompt) -> createTest
   erzeugen (adt, builder) -> testModelToSource / ermöglicht auch tdd?
   kann ergänzt werden um sourceToTestModel
what to specify what to let open
depends on the aClassModel of class to be tested
and the aClassModel of test
variations dokumentieren
where to specify
not so much about function calls but data generation
different input output types and usage of methods -> usage model
open session types?
algebra?
new conceptual model for test?
abstraction based
function based?
classification based?
first based on specific types?
categorien der class under test basierend auf cateogien der klassen/modelle selber
pro klasse/modell typ eigener test (so zusagen pro dimension)
categories of abstractions als extra thema
refactoring of tests
wenn man weiss was man modelliert, welcher modell typ dann weiß man auch wie man testet?
classification for test:
statefull/stateless
dependencies on other classes (service/orchestration)
input -> output (graphs, strings simple types)
wahrscheinlich doch getrennte classification nicht eins zu eins von modell?
todo beispiele suchen
wenn typ x -> verwende technik y
mit einfacher technik starten -> wann funktioniert nicht/wie verbessern
ertmal test und class trennen
eigene prompts
statische regeln erlernen (improvement...)
eigenes modell insbesondere für refactoring
input/output
output 1 -> input 2
auch für mocks



prompt builder
Context Builder
incopapation to class builder (aClassModel builder)
currently scope method
later method parts
could be that is is better to add it directyl inside/before the method
-> part of source builder


was will ich testen: function, multiple functions


yaml für stereotypen



usage model
   declarative description how to use (and test) a class


alternative zu yaml über übergabe parameter


reverse e.g. yaml,json -> adt



prüfen: adt -> builder automatisch erzeugen
oder builder -> adt?
selbe klassen namen andere bedeutung, andere struktur (nicht feldern sondern methoden...)


modell/adt für transformationen


state modell zum erzeugen von builder (adt basiert)


model selection -> darstellungsproblme
llm regeln defineiren
bzw llm auswählen lassen welches modell gewählt wird


llm <-> reuse
bzw neue art des reuse
da ja nicht libaries verwendet werden sondern kopiert werden
reuse through copy
reuse of desing ideas -> see no silver bullet
reuse of design decisions, + how to use
-> wie scope definieren, was wird genau wiederverwendet
teil übernehem anderen teil weglassen (orthogonalität)





builder für source code
für
    activity
    state modell (builder/fluent)
    adt

source builder:
    alle imports sammeln
    regeln (prüfungen)
    methoden aus mehreren teilen zusammen bauen z.B. für tests


source -> model







pattern sammeln
pattern struktur überlegen
wie am besten beschreiben (e.g. einfach call + standard exception handling?)
automatic transformation constructor transformation
call automatic creation (also for asser?)
call/block
adt
als yaml



adt for source
to be able to add multiple functions to the adt

stateful for target
to be able to change result
replacement of builder?
one interface for diagram/source code?


Builder erweitern add needed classes to prompt for model

llm calls umbauen


Replace In Prompt (generiert) +
Add Source/class folder generiert

Modelle:
State
Fluent -> UML + @this
oder als state machine
Test/BDD
Activity
UML
Functional (higher order)
Doku Report 


techniken zur code generierung:
llm
prüfung der ergebnis
regel basiert (builder)
template based






Später
Add external jars (from maven)





get all needed types:
        add model
        addSources (class and source + test)
        addJars (later)
@File
oder @{{}}
in prompts



getNeededClasses -> Model
                    byte code
SourceBuilder erweitern um typebuilder



assumption:
   currently only important based on the class
   support for seams and so on later

add annotation (rule based for actions)



Get all needed types in action (ForEachSourceModelCallCreateClass)
last step after method calculation
based on extensions,fields and methods

modell für adt basiertes modell zu tosource model (wahrscheinlich uml basiert-ß)


for createClassFromSource
we expect all methods in the class
and we aad the classes using bynary class code from class
and jar
need to get all needed classes

llm um klassen/modelle aus anderen daten zu erzeugen: siehe deka bank
vielleicht für user stories
vielleicht für modell aus source code
nicht so sehr für neue modelle



Support für 5 use cases aufbauen
create test for class
implement class
adt to source (mit function binding)
create report
end to end tests

function binding adt

-> 
test modell (über adt für adt/functional modell)
claude/chatgpt (llm configurierbar)
update
report 
scope
retry
benötigte klassen berechnen
maven project auswerten



uml modellierung:
activity diagram
uml types
(methods)
activity diagram
Subtask (zwischen speichern und wieder aufsetzen)



ReferenceTypeRepo als refactoring example




Spricht einiges für viele aufgaben an llm zu übergeben für hohe flexibiliät
nicht unnötig resourcen zu verwenden
auf der anderen seite ist code hoffentlich nicht mehr so aufwendig zu generieren ->
spricht dafür viel über code zu lösen -> wo flexibilität, wo statische regeln?
wobei man auch viel durch agent neu generieren lösen sollte
selbe mechanismen wie für die eigentliche software entwicklung
retry mechanism implementieren
invoke function similar to
https://github.com/swe-agent/mini-swe-agent
allow generation of java tasks
action calls from agent
detecting and encoding mathematical structure
mathematical structure -> mathematical structure
defining of new models, new mathematicsl structure

orthogonalität von prompt und modell
llm sollte modell erzeugen können
klären wie alternativen abbilden
entweder/oder (eigener workspace oder selber workspace?

spezifizieren welche regeln angewendet werden
und editierbar machen
wenn nicht funktioniert constraint öffnen
oder explizit durch nutzer überschreiben
scope einer regel z.B, in diesem modul
oder für tests



an welchen stellen flexibilität
task struktur welche aktionen werden ausgeführt?
wie wird context zusammengebaut



deka
zurückübersetzen über modell?

Design space (Problem,Solution) für Prompts
Design Spacde für Combinatoric regeln und LLM (Sprache und Mathematic)
Es ist nich alles als Sprache formulierbar
Sprache <-> Mathematik
(Übersetzung)
-> Peüfung pb besethende regeln eingehlaten werden
in welchen Teil der Mathematik übersetzrn?
Mensch (explizit) LLM Regel werk
user context erkennen
wobei der context ja schon relativ vile ist und aus sehr viel spezieleln infos (source
code modell) besteht
user die möglichkeit geben den context zu definieren und zu gestalten 
zu entwickenl
z.B. version des libaries
pattern für tests..


support für experimente
-> lernen was wurde ausprobiert
auch menschen lernbar

Vereinfachen:
https://github.com/swe-agent/mini-swe-agent
https://github.com/SWE-agent/SWE-ReX


testen der methodik?
llm sind nicht reproduzirbar,abhängig vom modell und auch zeitpunkt?

mehrere durchläufe-> maven ausführen

https://github.com/allanj/repo-level-codegen-papers



prompt erzeugung
fähigkeiten der einzelnen llms
multiple llm class -> logging
wiederaufsetzen/ändern
explizite save points muss ja menschen lesbar sein und 
änderbar
serialisation points
combination from n steps
Wie soll prompt erzeugt werden:
wovon hängt das ab
welches infos
Modell/Config

llm konfigurierbar: typ + name (modell)
ganz einfach


vmlens report,
ohne weiteren komplexen report
mit source code
nur fehler über config
fehlende nicht testbare methoden
fehler reporten
auch race conditionsn auswerten und correct reporten
gradle task



1 was ist zu tun
prompt bei modell/in klasse -> User
unbekannte Klassen
zusätzliche Dateien
Template für Test
n schritte
algebraic data aClassModel
functionales modell
oder activity diagramm
einschränken so dass nur eine methode/klasse erzeugt wird
aufteilen der tasks
wo daten speichern (caching)
wie auswerten?
werte zwischen speichern damit man nicht n mal llm fragen muss
objecte über adt
entweder services oer functionale modellierung



extension point in activity aufnehem

bestimmung wofür agent call
-> ableitung beziehung
-> alle methoden berechnen
function bindings
test für logik


modell -> function -> builder für rule based
templates für llm


variationen:
welche bedeutung/priorität wenn sinnvoll

warum wie dokumentieren



function model für model transformations


vmlens:
blog/fehler einstellen/bewerben
pattern für art der testfälle
wie erkennen ob multithreaded genutzt?
-> abhängigkeiten der klassen
reports/improvements über agentelf
https://github.com/bucket4j/bucket4j
prüfung korrektur verbeseerung prompt bei fehlerhaften tests
include von klasses (abfrage an llm)
+ andere llm fragen
+ vielleicht patten detection

pattern vs template


komplexität bezieht sich auf mehrere gebiete:
komplexität der sprache
anzahl sätze benötigt um ein sachverhalt zu beschreiben
anzahl begriffe.

Sprache inherent nicht eindeutig.
immer context abhängig
dagegen mathematik eindeutig
teilweise kann sprache eindeutig gemacht werden
spezailisten sprache, dann aber ehrer nicht mehr 
die funktion von sprache
=> wann regel basiert wann sprache/llm verwenden
wann llm für erzeugung von regeln?



wobei template unterschiedliche grundlagen haben kann:
source code 
modelle

template:
was ist gleich was anders
basis für abstractionen
basis für test erweiterungen?
rules?
ontology




template:
activity
generation function
map?
list of maps...
das wäre dann template based, nicht builder based

select
generate
template

action hierfür
package strukur

composibility


storage of decisions, resolution, cache
multiple llm calls



extension of adt -> add a field to an adt
z.B. activity <-> name



types to source for llm
import statements auswerten und diese hinzufügen
bei CompilationUnitWrapper jeweils den haupt namen
um main aClassModel zu bestimmen

filter abhängig ob von source oder adt, anderes modell
bzw existing ist ja bekann sollte keineneuen klassen und methoden von aussen hinzukommen

anhand imports benötigte klassen bestimmen
macht wahrscheinlich sinn alle methoden aus interfaces in die method hinzuzufügen

vmlens test cases erzeugen
-> pom.xml (oder ein jar contains synchronized, volatile field)
-> create test case:


am beispiel klären ob man reihenfolge benötigt
wahrscheinlich aber schon: 

generics for adt


stereotypes typical need additional infos not only the name



open modeling of rules
decision
logic
(where does this fit into)
-> e.g. Ontology modeling allows for first order logic
where does this make support sense 

testfall genererierung:
reicht erstmal aus synchronized, volatile enthalten.
https://github.com/soot-oss/sootup

language für pattern über 
adt
und builder?
design strategy für builder von adts

und find all needed sources

functionale Modellierung




TestDesignSpace

Erzeugung Rewihenfolge anhand needed -> 
über Queue
Mit erkennen von Cyclen

TypeRepo
     Neu vom modell
     Update vom Modell 
     Existing vom Modell
     Source Code ohne Modell (needed)
     Not needed Source Code
     Binary für refactoring...


probably it makes sense to store everything here and not use multiple hash maps
private final Map<ReferenceTypeHandle, CompilationUnit> handleToSource = new HashMap<>();
TypeDescription contains info inside/outside project -> editable
ReferenceTypeSource -> for LLM lookup
+ pattern + ...
everything related to a Type
large class (later context..)

Reverse:
Byte Code oder Source Code -> Pattern/Andere Technik
für Refactoring, Doku/Modelle/Test/Usage
klären braucht man sowohl source als auch bytecode?
bytecode für struktur refactoring sollten nur kleine änderungen
sein wie z.b. umbenennen 
Themen wie z.B. methoden herausziehen basierend auf modell?
e.g. auf byte code -> modell -> source?



pattern:
um von byte code -> modell zu kommen
für refactoring
nutzung von klassen 
testfälle für klassen 
und tests als pattern um auzsufüllen
auch für vmlens
pattern language
builder 
pattern langusge auch für code gen?
für refactoring?



uml bzw ontology models


adt:
  array support
  generic support



methodhandle zu prompt wird man spätestens bei rule based techniques benötigen

InheritanceTree ?

TypeHandle without generic
Type with generic

Method/Function -> Type
MehodHandle -> TypeHandle
Function Method which is not bound


hier prompt berechnung: TypeToSource
only imlement for record or class or (later default methods!)
interface Variation {
String method(Variation variation);
}

package org.agentelf;

interface VariationOne extends Variation {
}
implement: MethodHandle[name=method]
create class

do we need the default prompt for methods?
or only when a prompt is available?
do we need to order the classes?
if we have a prompt for the super class does it make sense to add it 
add the implementing class?


uml/onology -> source
reverse: source zu diagram


config für StaticJavaParser (zentrale stelle, aus yaml)
StaticJavaParser.getParserConfiguration()
.setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_21);


uml diagramme wann einsetzen?
vielleicht multi extension, without interface def?
im wesentlichen darstellung usage/containment/inheritance
beziehung abstract data types?
für module?
für design pattern/tempaltees e.g. needs structure ... -> how to translate
und befüllen 

service -> Interface <- implementing classes
benötigt activity diagram!
oder nur ableitungsbeziehung
oder genau definition was -> bedeutet?



decision vielleicht bei property tests schauen 
generator
wobei double book keeping sinn macht, e.g.
decision + generator getrennt
test + impl getrennt

UpdateTypeRepoWithByteCodeFromJar


grammar based generation
pattern detection based on grammar -> + builder for transfoming/chnaging pattern


tosource anders aufteilen?


plugin möglichkeit für stereotypes und models und transformationen
json parser prüfen


Nächstes:
Ableitungsbeziehung -> wie modellieren
wahrscheinlich als klasse mit prompt

Prompt erzeugung -> wie modellieren
modell für abstact data types -> Container, (mathematic für liste/set als steroryp) algebraic modellierung
modell für activities
Update Mechanismus
Test Modellierung
Konfig/Rules -> Skills/Rule based
wie konfigurieren

nicht über templates sondern durch erzuegung, builder
functions source code erzeugen


config mechanism später



adt as selaed mit permits


abstract data types gut zum test generieren
offen auch gut um implementierung zu erzeugen?
sozusagen ergänzun für abstract data types (gegenstück)

mutliple different types of llm support

logging
definieren
test for logging

Test generieren
wie sollen tools später aussehen?
aufruf/command für tests?
test only (append test)
-> basierend auf source!
auch möglich über update

benötigte actions auflisten

support for arrays

test modell
interface/abstract data aClassModel modell/modul
simple class vs complex modul

TypeRepo -> defaultPackage
load add the beginning


all needed classes
if from implemt class always call llm

service classes in adt for stereotypes
but we also could use test add to x
implements 
stereotypes

tosource design

no test/ art der unit tests über stereotypes
aClassModel/aClassModel resolution/
opoen stereotypes in classes/tags (meta data?)
commands?

test struktur + templates
später teile generisch, macros?
existing source als template?
template based auch bei anderen sachen?
pattern?
module?
test classes
how to get info from tests

ask llm what classes are missing


function definition:
   Function
    declaraiton
    prompt
adt?
auflösung (bestimmung function, welche methoden für welche klassen)
aClassModel repo

existing/source code -> tosource model
vielleicht mit prompt annotation
oder genrate ähnlich toDo
existing/generated -> tosource + add prompts
adt + functions -> tosource model

for variable resolution we need types with generics

test?
unitest
    extra modell (tosource) totest?
    wahrscheinlich/ template basiert
    extend/fill ?
    types of test -> vielleicht erstmal basierend auf templates?
    welche infos habe ich, was will ich spezifizieren?



schon jetzt auftrennen
adt + function -> totest?

tosourcemodel
TypeToSource
String source
MethodHandleToPrompt
implements/extends
create prompt/prompt resolution
without generic since variables method resolution generics get stripped
away
for resolution 


aClassModel zu abstract aClassModel (generischer)
auch für module allerdings hier internal/external


modul/compnent diagramm


module als abstract data types -> interface description
internal andere darstellung
wie erzeugen
wie nutzen


module/comonent  modell
adt

end to end test über test modell

functions/functional erweitern

weitere modelle für types ausser abstract types
und algebraic types

weitere modelle für functional decomposition wie activity diagrams und functions


ToDo/Fixme Tags


mutable algebraic data types

adt -> llm -> source
(existing class) 
JavaParser -> ToSource


schwierigkeit bei code gen jeweils alle fälle/kombinationen abbilden zu können
-> vielleicht duch stereotypen?
-> freitext felder..
-> to source basierend auf source code
-> kann natürlich immer per hand angepasst werden 
-> javaparser behält zusatz infos (aufbau) ->frei tedt additional text support (als add one?)
z.B. bei refactoring..
aktuell haupstächlich annotations


annotations/comments für meta tasks/prompts?


abstractions, views as function?


wahrscheinlich wird implementClass am anfang recht häufig benutzt?
prompt über annotation
alternative zu aClassModel model
prompt über annotation
wie aClassModel model erweitern, verbessern?
wenn man mit uml diagramm startet direkt classes erzeugen
welche fragen bei types nicht beantworten?
oder besser abstract data types?
e.g policies + design pattern
see responsibiltiy driven design?


doku erzeugen: 
nicht nur diagramme sondern auch texte/tabellen
vielleicht reports
todoc
fromdoc



composibility
was macht klassen composable
pipe and filter?


ilities wie compisibility
extensibility
tesitiblity

neue struktur:
strucure:
seperation of concerns -> diagrams
pro diagram tpy wha for function/data seperation
function -> composibility
seperation: function/data/state
(e.g. Noun: state)
data: Object
function Noun verb object

eigentlich diese aufteilung:
function/data/state -> mapping auf modelle/diagramme
+
function/data/state -> ilities wie jeweils erreicchen +
dann innerhalb eines modells

+ abstraction als extra kapitel


weg gehen von types eher hin zu abstract data types und implement class?
usability in context x/y/z wie modellieren?


implementClass
CreateUnitTest
CreateClassTest to implementClassTest

ForEachSourceModelCallCreateTest zusammenfassen (abstract class)
    hier 2 arten von actions: save class und createClass
    entscheidung innerhalb ForEachSourceModelCallCreateTest
    stereotypes (rule based) sollten auch bei saveClass möglcie sein
 
ADT -> JavaPoet (onhe source builder)
daher source code -> source modell (entscheidet ob llm aufgerufen werden muss) -> prozessieren
innerhalb source model statischen und llm teil trennen
source builder wenn wir methoden erzeugen


annotation parsen und hinzufügen -> wie testen, wo testen
see AddExistingClassesToPrompt
sowohl für implementClass als auch model to source
import auswerten
ReferenceTypeRepo filled by model and existing classes
later: implementClass -> ExistintgClass -> ToSourceModel
d.h.alle code generierung kann über tosourcemodel laufen

views ausarbreiten
was ist zu sehen
wie zu ändernde nicht passende klassen erkennen
reasoning suppoor
neue struktur erkennen?
Sprung?
Was passiert wo
debug support
hinzulerenen


composibility:
über welches modell am besten abbilden
welche arten von composiblity?
functional (auch daten)
reuse


model to model
das erlaubt lernen, neue abstraktionen zu bilden
andere stereotypen...
Mathemak der einzelnen Modelle
innerhalb Modell von A nach B
wie warum dokumentieren was alles bei warum dokumnetieren
welche warums?



zwei modelle tosource 
fromsource

todiagram
fromdiagramm

ask llm for missing classes
resolution of imports * import?
use modul x/y
+ automatic resolution using llm


end to end test über agentelf
was teil des modells was teil der implementierung/source code
wie so etwas entscheiden?
z.B. verwendung von paramterieten tests
spezifische themen wie z.B. vmlens synchronized
oder deka bank cucumber zu erzeugen



vielleicht source block für aClassModel -> mit java parser parsen
und daraus tosource erzeugen
für arbitrary constructor...
source übernehmen
z.B. annotations bei param


offen: welche teile innerhal agentelf welche teile ausserhalb
z.B. bei testfall generierung und themen für deka bank



erstmal nur ein spezifisches modell 
     model variable als object
erst bei update refactoren mehrere modelle notwendig

Type -> Source
    1) hinzufügen existing classes
TypeRepo -> ReferenceTypeRepo
if not a primitive aClassModel
TypeRepo manuell
ReferenceTypeRepo manuell
InitializeReferenceTypeRepo (Action)
generieren über aClassModel
    3) prompt templates (search)
    5) inheritance
    wir können hier auch functions erzeugen (selbe technik wie bei functions und activity)
    interesting for example for visitor -> ADT
erweitern aClassModel:
    zwei arten von methoden
      1) von llm generieren
      2) nicht von llm generieren da existing oder generiert über rule based mechanism
This aClassModel of method:
public SaveClass(FileOutput fileOutput, @Value("${src-main}") Path targetDir) {
this.fileOutput = fileOutput;
this.targetDir = targetDir;
}

ADT, Function -> Source
    2) ADT -> Source (Builder + Classes)
          offen erstmal direkt erzeugen?
          Builder über lombok
          benötigt source builder
    4) Functional Model -> Source
            das ermöglicht mapping
    Generics for ADT
adding methods over llm to adt similar to update

Literal
StringLiteral
Boolean
long
#create();
val x = new builder(); #create
#foreach(child(x),(c) -> y(x,c));
builderParam.add(x.build());

same for activity

Activity ->  Source
    5) Model -> Source

General
    Model einlesen in Repo
    Update

DeKa: ADT -> Template (erfordert 2)


Test


Model -> Report/Diagram


Refactoring:
was lässt sich alles durch Surce -> Model -> Source abbilden






adt + builder + functions
apply für pattern matching mit binding
builder erzeugen (source builder)
current state als übergabe parameter (builder)

model adt records
builder erzeugen

model functions records
aClassModel resolution binding für function calls
   macros


antlr erweitern
mapping für nutzung, transformation über adt
visitor -> builder -> adt -> builder(source model)


typische methoden auflisten und jeweils wie diese modellieren
umsetzen: create, map, validate...


Generic make, remove eogentlich relativ einfach über all Typ durch
X erstetzen
allerdings nicht vollständig inversible kann sein
das nicht alle stellen ersetzt werden dürfen



Select LLM
vielleicht erstmal über config


schwierig template z.b. mustache
json
xml...

Action
LoadJavaClasses

update -> filter der prompts für schon bestehnde methoden
see AbstractTypeSource setIncludePrompt


vielleicht ein modell in ein anderes übertragen um refactoring zu ermöglichen
z.B. anhand prompt/doku erzeugt dann in activity diagramm übertragen
ähnlich auch für tests: source code in allgemeines modell um zu erweitern/refactoren


models für plans



alle dateine für context suchen (v1)
    java project durchgehen -> vorhandene klassen speichern und in repo ablegen
    repo -> KlassName ohne full qualified name -> Handle
    Handle -> String?
    was ist mit model, source, binary unterscheidung
    was ist mit meta daten (methoden..)

annotations auch in template mit aufnehmen


problematik unterschiedliche ergebnisse bei unterschiedlichen llms
nicht reproduzirebar

aber erstmal viel über llm süäter prüfungen erewitern


activity diagramm alle benötigten klassen zusammen suchen
Context zusammenbauen + inlining
sources: Model, Source, Jars, JavaDoc, external files
user stories?
später Jira...
start at prompt builder



activity diagramm update mechanism


activity diagramm init
     cache update








strategien sammeln/lösungen/pattern


add comment (in doku but not for llm)
für variations... open issues
später draus aus higher level model extra potential iomplementations
implementation alternatives


inititialize project

support for final fields
what about constructors?
and all args annotation from lombok?

struktur:
    module 
        types
        activity
    system activities?
    cross cutting?
      or
    modul 
       api
          service activities?
    layer structure?

how would it look like if we have a feature seperation

features as modeling construct?

next: 
     tasks -> simple list of actions
     actions as activities/and or types
 
find and add existing and classes from model


refactoring typen aufzählen

modeling of meta prozesses
   for example all models go from a to x and have the following structure

models for architecture/layers/components
    look at c4?

MethodHanlde: when equals, what infos needed
    when to infer the types -> TypeHandle conversion?
    use TypeHanldle? 
    how to inject aClassModel mapping?
TypeRepo
MethodRepo
   -> thransforms a java parsed method to an method handle

model of spring beans -> modules, d.i. replaceable


model for how used, where used (which context)


support for completly generated classes without llm calls

activity 
   binding to existing class or genrate new one if it does not exist
   parser for activity, antlr?
      var x... can also be done by javaparser
      how to define binding?
      do i need a.method call also?
      visitor + builder?
      ast for this language?
      how to define higher order functions
           simply function calls but lookup in special map
           if found we can use it if the other parts are labels
           perhaps use upper case?
           #if
           as macros
      antlr for other cases (only call.. without binding...)
   variable resolution
   aClassModel resolution
   add parameter to method
         for generation?
   create method call
       also later class builder
       method builder
       probably based on javapoet
       sourcebuilder 
   algorithm for activity -> source model
    imports in models
aClassModel
    inheritance
    add annotation
    add documentation
    PromptBuilder
model -> diagram (mermaid or plantuml)
test/test types

Use the smallest abstraction that provides the required cross-cutting behavior while keeping dependencies and control flow understandable.
perhaps meaning refactoring -> change...
something like add
remove
replace...


perhaps cahce using lucene:
updateDocuments(Term delTerm, Iterable<? extends Iterable<? extends IndexableField>> docs)
Atomically deletes documents matching the provided delTerm and adds a block of documents with sequentially assigned document IDs, such that an external reader will see all or none of the documents.

support for incremental updates?
define queries, which methods needed?

extension through scripts/kotlin:
new actions like git commit
replace maven through gradle
new sterotypes/pattern
new data formats
mutliple different types
new data sources (jira..)
create jira ticket

Modern software engineering generally moved toward:
Make dependencies explicit.
AOP often moves in the opposite direction:
Make dependencies implicit so the primary code stays clean.
That trade-off became less attractive as systems became larger.

Report generation

two dimensional relations
for example component/used in scenario x

show for scenario x what is used which classes are used?

new parameter -> requires change of test and all calling
methods (not so easy)

perhaps default values
moving fields easier (e.g. context)
binding easier


check if possible useful:
   move change model x -> leads to refactoring of classes


The biggest conceptual problem: AOP optimizes for locality of code, not locality of reasoning


variable resolution
aClassModel resolution

when to use algebaric data types when absrtract data types


method handle 
field handle
    used for refactoring
    not used for method resolution


für tests klassen typen und arten der tests aufschreiben + wie tests beschreinben
bezug zu bestehnden modellen -> activity diagram aClassModel diagram
sprezifische testarten je nach modell!

vielleicht auch noch modell/test modell für abstract data types?
invariants
pre post conditions 
vielleicht als beschreibung


visitor as basis/typical operation
similar to builder for collecting
and factory for building?


process folder of model files
if we want to process activity files we need also process types
we can start with one service class bind everything to one class


builder/dsl for types/activity to allow llm and rule based genration
of models from use cases

templates/meta data
design pattern as constraints/templates?

open/to be defined:
    extra test model?
    scenario model auf ebene use case model
    problem frame model?
    test
    update
    refactoring (where, how to translate from model to source?)
    especially test refactoring
    test independent on x change operation
    variation = change?
    scenarios, abstract scenarios (use cases?)
    resolution/checks by datalog/tree based?
    incoporation of datalog/flix?


Refactoring/Dokumentation
some models are independent os specific questions for example
where
so we can translate the documentation here
propably refactorinmg must
allow for seperating/moving/adding and removing parameters
poropably transformation in higher levevel model and change here
probably seperatijg (for erxample large methods in activity diagram)
and then refactoring based on activity diagram
jeweils indepence des models klären und dann
darauf basierend refactoring
probably seperation of methods
and combining methods
inlining methods


documentation of higher level classes needs to be translated
to lower level models


for useage/source model
going to scenarios/use cases (+ domain model description)
allows us to specify new use cases new types of usages based on scenarios
use cases...
propbable not for all for example sql stuff like this need special model support!




über modelToSource:
Action updateGeneratedSource
    annotation anwenden
    doku anwenden
GeneratedType -> setDocumentaion
                 setAnnotation



first aClassModel resolution for method calls
second aClassModel checking

import

model -> diagram

support for scripting/kotlin
   for example transform all files cucumber


variable resolution
aClassModel resolution



prompt extra package
graph or relation package
      key 
      link aClassModel (inheritance...)
      how to build
file reader?
    encapsulate file sytem access
detect aClassModel?
     basically a detecting file, yaml and also per types potential actions
     xml, json, yaml...


diagram -> model?
wie am besten umsetzen?
   direkt aus model`
   extra diagram file?
   extra diagram  elemen in modell
   eher diagramm aus modell generieren
   ggf. mit update mechanismen für ui infos?
   manuellem änderungen im diagramm
 

diagram
   plantuml
   mermaid
   graohviz...
   layout algo?


open
   source model for all?
   or only for model -> source
   e.g. also for source -> model and bytecode?

link


external data (jira tickets, confluence) -> user stories
  lässt sich wahrscheinlich über import und links lösen

performance/caching?
wahrscheinlich muss mand dependencies cachen 
die eigentlichen modelle/modell transformationen sind ja eher klein
jeweils kleine actionen



GeneratedType
ExistingType
interfaces
method calculation from interfaces + override
where prompt class

test prompt in config

logging
what to log?
> is this crosscutting?
> action, variable?
> outside of action?

e/r modell?
für deka bank?
relation/functions also useful for e/r model
relations in functional programming?

init command (erstmal replace)

perhaps an intermediate diagram model?

Module.


tdd/test modelle

schwierig alles was kein Java ist?
bzw was ist schwierig zu formultiern
warum?


variationen: als teil vomn types finctions?
extra mode.l (wie mit anderen modellen zusammenpspielen)
cross cutting/ darstellungsproblem?
jede variation benötigt standard funktioanlität:
varaition: a | b | c
beihnatlet x extension points
extension points andere modelle (bezug name zu anderen modellen)
variationen dann sammlung aus n extension points wo es zu unterschiedlichem verhalten führt
offen inwieweit regelbasiert -> hnzufügen extension point?
weitere variation?
tests basierend auf variationen
so variation similar to module -> grouping of other classes, functions...


action preprocess 
search additional files
action postprocesslass
generated class (String)

clarify
TypeDescriptionIntermediate

add annotation (for action)
add documentation

design pattern als rules

java doc template
+ used by
+ used in

do i need ReferenceTypeDescriptionIntermediate

propbly remove unnecessary tests

next:
javaparser
    get -> methoden liste
           daten für hash code
    set
    check
    add annotation
    add/set java doc

Generated Class
    Method Handle
    Field Handle?
    clear annotations
    add documentation
    reset compltly generated methods


method call creation
     and method creation
     example visitor
     builder...
     example call sequence
     example data flow 

search
implements
prompt
    @ -> map aus commands when function call abc(param)
    @ direct (super.. param) 
    or call()
    or xyz()
    perhaps @{program code}
    parser (regexp)
update
    link
        replace with existing
    tests komliziert -> neu hinzukommende tests
    offen ob erstmal pro class nicht pro methode?
    keep test? -> Refactoring?
    what methods is a test calling? especially unit test?


create model?

end to end test?


run

functional

test für prompt...



Refactoring -> Does doku still fits?
nicht versuchen zu smart zu sein!
eher über refactoring


N small model types:
types -> entprechend uml class diagramm -> record,...
sequence diagram -> propably mostly rule based?
functional 
state diagram
open: variations?
productline views?
test (end to end?)
modules
event based? use case maps?
ddd design techniken?
abstraction
dependency matrix
entity relation ship?
methods also as relation? later
specialiced dsls (actions...)
LLm Req -> Model


first existing models:
uml class
sequence
state
functional 
use case? -> functional decomposition + ddd techniques








open: one large model
or n different
n different nearer to uml
sequence/state..
easier to develop
especially state
open functional sepreation?
functional part

how to try model?

+ seqquence -> high level
    mostly rule based
    template for visitor
parameter widening


+ functional (adt, very aClassModel based, functions)
gadt?

foreach? functional? (maps...)
ähnlich types nicht direkt uml
@für model typ?

+ functional/


prompt generation and context building
    at
    call...
    super
       -> context building
    logging..
    includes
    uses
    extra prompt?


method resolution
    double dispatch
    visitor pattern 

prompt parer probably best regexp based


difference between service and normal mutable class


UML -> Intermediate oder erst data and functions?
parser for data would be cool
danach alles über X
    use parse method
sequence diagram?
   function list
   wie calls darstellen?

Ids, Streetname...
Types based on only one field based on stereotypes
stereotype definition?

You could call these:
Single-value object
Single-value Value Object
Atomic Value Object
Scalar Value Object
I would probably use Single-Value Value Object if you want the distinction to be explicit.
2. Composite Value Object

One important distinction: Money is often considered a value object even though it might only have two fields (amount, currency). The distinction is therefore not really about the number of fields, but about whether the object's state is atomic or composite from the domain's perspective.
If you're designing a Java aClassModel hierarchy or DSL, I'd use Scalar/Atomic Domain Type vs. Composite Domain Type if the distinction is important to your model.


Data:
    Service, Strategy?
    Service and Strategy as extensdion
    without state?

task data to source:
    model file
    functionalModel ->  targetSourceModel
    call intermediateToSource

three actions:
    load model
    functional to targetSourceModel
    call intermediateToSource

später 
   modeltosource






Javadoc klären
perhaps easier to use extra tags and than replace through java doc
+ parsing of java doc 

suche klären
struktur in ordner übernehmen

logging bei hand

Test for Parameters in ParseMethod

clear and test llm config

    
Data, funcition -> Intermediate
define Java Parser as data, function
Action -> Intermediate

logik intermediate:
intermediate model calculate all methods
Inheritance tree
prompt inheritance prompt resolution
-> by intermediate model
aClassModel resolution
-> by intermediate model
    

stereotype for models?:
Model:
   classes
   yaml parser
   model -> intermediate


StopAt X
Restart X
for example first create class
than test 
requires to save the created classes 
and than reload

similar intermediate files
define where it makes sense to stop 
requires a save and reload
for example which classes to include
or the created intermediate model
and support for multiple variations 
    workspace a contains variation one
    workspace b contains variation two
stuff like inline static methods
delombok yes/no

makes sense to allow the creation, tools used for intermediate as control 
in the higher model/extra model
so it is not neccesary to save the intermediate model?
of course forvexpreimenting?
but propably easier to create the class perhand if really impossibkle?
or extravtool loike implementClass for special, very complicated stuff?

so:
model (serialized..)
can be generated as multiple alternatives using llm
contains all control directives to create intermediate
allows oveerrides through directives?
for example order?
includes?
perhaps create prompt as intermediate step?

intermediate -> soure
than save and create test

saving intermediate is propably mire useful for debugging
nit so much real usage?



implement assertion in TypeToTextTest

test only for model (reload class)
check

templates from .agentelf template folder

tests on method basis?


module interfaces
module definition


explain, create doku (uml and html or yml)
find usage
 where is x called for example logger.warn
which questions to answer?


extend class
logging

aClassModel resolution
   primitive types
   java.lang... (known types from github)
      open when to include, blacklist based
   newly generated

end to end documentation


modellierung anhand function modell
usage from sequence diagram?
test modell ausarbeiten
variationen?

based on intermediate
action -> intermediate
javaparser
search, include
path, correct dir
uml diagram -> uml description
uml -> Intermediate
extends, implements, uses
based on graph sorting

-> resolve prompts
-> super in prompts?
resolve @ in prompt
pattern support?


data -> Intermediate
function call resolution
based on graph

unit tests for actions


next: Usage Model, Change Model, Update mechanism, modules, model for e2e test, e2e tests for task
update mechanism


build, retry?
other llm calls?


example based prompts?


Support for utility functions: use for:...
always in context?
extended search?


refactoring suggestions
+ tidy

prompt as part of history/search


variations:
    how to create multiple variations/models?
    from textual description?
    how to try?


stereotypes
@ resolution

LLM -> setMethod
setAnnotation
setDocumentation

checkFields
checkMethods

später: 
    allgemein prüfungen später
    import berechnung
    prüfung felder
    add and checks import

modell für scenarios?
Integratoon Tests...
Examples...