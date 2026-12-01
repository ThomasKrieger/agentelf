UML Class diagrams are based on boxes and links
and the menaing of links varies, is highly flexibe
for example function calls create, containment and so on
so we use stereotypes for links to define whta a link means for a specific model

ontology properties can be implemented by stereotypes and mixins
but propably would mean that we have the possibility to define 
stereotypes as uml models
but a property binds to the class externally 
e.g. implements(a,b)
vs a implements b



packages:  
    name:
    types:
        name
        stereotypes
        methods
        fields
        extends
        links


sterotypes:
   immutable
   mixin (does not lead to a class (perhaps interface?) leads to fields in the child classes
   either default methods or static?


UML Types zur beschreibung der beziehung inhomogener klassen
z.B. Service Struktur
für einzelne Klassen bzw homogene Klassen eher uml state oder adt...
oder algebraic data types






No Definition of interface/abstract class or record

only classes 
and relations between classes
through calculation decison between class/interface

models the structure of nouns and objects no verbs
allows modeling of different concepts not like adt which is related to one aClassModel of variation

additive not like adt whiche are closed
open world assumption

new relations can be added outside of the curent definition

support for 
stereotypes
containment
implements
open: fields?
   vieleich property(class, field)
   oder sowohl bei klasse als auch addition
open: methods?

prüfen gegen Design Pattern
ob sich das gut als template modellieren läßt
z.B. strategy pattern
