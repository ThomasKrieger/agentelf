Tasks and Subtask

We basically have the following two cases:
Prompt -> X
Model -> y
later:
source -> model

For Prompt -> X it is unclear what will be genrated and where we should 
store it

for model this is clear from the action an the model type

prompt -> x:
promptToSingleFile
target: file
promptToMultipleFiles
target: directory

Model -> y
saveModelAsSource
createSourceFromModel
jeweils im modell welches project und op test oder main oder resources
also target: project/src oder test / resource bzw erstmal einfach kompletter pfad

y kann source/trsts classes/gherkin tests später auch alloy und andere formate sein
z.B testdaten



a task can be easily seperated in multiple sub tasks when
it is a linear process for example create model and then create classes

transformation of multiple elements for example one model is still open

later
SubTasks and stopping 
e.g. after aech llm call the potential to stop
we can serialize the complete model an then override the model after each iteration:
for example
current: class 1
other classes x

next iteariton
current: class 2
other classes x - 2



logging/messages/help