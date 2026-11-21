A Function is either a 
    Prompt
    A sequence
    composition l = f(g(h)) and higher order functions and macros
    F A -> B = uses a, b, c,
    Activity diagram?
    data flow?


would be good if this could also created in reverse



open if we have f(interface) how to define if we need one generic
function or a function for each variant

open: visitor pattern as generic sequence diagram ?
or builder syle without sequence diagram?


f( A ) : V

for functions scala notation -> look and kotlin for another notation

Resolution the nearest first
Explizit Resolution
implicit Transforms (Adpater Pattern)

f: A -> B
F: f -> g

Regeln
fg = gf
ff = f


N Arten eine funktion zu definieren
auch über uses
F A -> B = uses a, b, c,
dadurch eindeutig e
defineirt wenn klar ist welche reihenfolge besteht

immer möglichkeit explizit zu definieren:
l = f(g(h))


zu definieren wie verhalten bei Exception definieren?

perhaps simple add to class  x and remove from parameter list
open synthetic method generation e.g. call.. replacement

two tasks:
create method in class (correct class)
create method call
+ visitor/double dispatch

Basic resolution


data A
fieldA
data B
fieldB

data repo


interface I

call(repo,I)


call(repo,A)  {
store("",a.fieldA")
}

call(repo,B)  {

}

call(client,repo,I) {

}


not defined in which class the method resides



Visitor vs normal method call


with and without return values
functional visitor pattern

Wrapper/Delegate


Context

intresting:
test data
call the right function for dats, method definition
rule based tests

