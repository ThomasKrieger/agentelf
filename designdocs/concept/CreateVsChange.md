We have model -> source and source -> model

when going from model to source we do not use all possibilities of the source
for example abstract classes are currently not used

going from source -> model is similar to decompiling
not always clear what abstraction/type of model to use

solution use type model as first destination which also contains extends class 
and abstract classes 
since we currently do not create abstract classes and extends of classes we can skip this in the
first iteration


we can then use normailze to transfer between abstract classes/classes exending other classes 
to only interfaces and classes implementing interfaces
