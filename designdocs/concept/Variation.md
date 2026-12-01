a variation consists of 
the variation name and the variants
and than the extension ppints where the varianrts have different configuration

variant 1 -> extensoin A = 0 , extension B = 1




variations can appear in every model.
abstract formulation so that the different models work together

we have real variations and potential variations, for example replacing a database
or changing, extending the implementation

sometimes tests add a variation which  in production is only a potential for example replacing a database
a variation requires one ore more extension/variations point for examle replacing database requires variation in 3 classes

Third Topic multiple implementation options unclear which to take
LLM could help here by providing multiple variations for example in different workspaces
we could use one main workspace and n child/test workspaces on the same level

Try x,y,z
especially when llm generates the model

So that we have the following 4 Variation tpyes:
1) Real Variation (Data, Functional)
2) Potential with variation for test
3) Potential without variation in test but with decided implementation aClassModel
4) Potential with undecided implementation aClassModel
