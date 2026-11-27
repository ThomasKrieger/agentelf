All Models implement from AgentelfModel
and are processed by one action pipeline

we have eiher
prompt/incorrect java where we need to call llm
or
rule based genration without llm calls
needs also correct import resolution/rule based resolution of imports

load Model
CreateToSource
Model AgentelfModel works with source builder
source builder is always created new
Prompts gets replaced by do not implement



in one:
recreate source builder and update to source
call llm




