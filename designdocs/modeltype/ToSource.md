MethodBuilder:
and AbstractMethodBuilder

BodyBuilder: Option

FieldBuilder später
ConstructorBuilder später


addJava
addComment

rule based building 
requires context 
probably external mechanism
for the builder the statement will then added by using add statement
perhaps wuth the help of java poet?
we propably need all fields an method arguments in the context



Der SourceBuilder wird nach dem hinzufügen der Prompts Verworfen
D.h. SourceBuilder wird zweimal erstellt.

ToSouce -> create first
setFiles
createSecond (other Prompts)
process LLM

Body Builder
  nicht AST basiert
  higher level:
    add function call
    add varaíable declariation
    addblock




wie imports kalkulieren?
vielleicht llm für java fragen
wie needed typeds kalkulieren?



wie variable auflösung... umsetzen
wie modellieren


ToSource serialisierbar machen
lösung für n LLM Aufrufe serialiseien problem finden

wahrscheinlich refactoring und neu generierung trennen
d.h. SourceBuilder arbeitet erzeugt immer mindestens neue methoden
nicht der versuch methoden über JavaParser zu updaten

wahrscheinlcih am besten generischer diff und update über JavaParser
