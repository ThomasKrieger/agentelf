package org.agentelf.model.state;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.agentelf.model.ModelTypeToJavapoetType;
import org.agentelf.sourcebuilder.SourceBuilder;

import java.util.Set;

public record AbstractState(Set<Transition> transitions,
                            Set<StateMethod> methods,
                            @JsonProperty("extends") Set<AbstractState> extendsState) implements AbstractOrConcreteState {
    @Override
    public void addToBuilder(String packageName,
                             SourceBuilder sourceBuilder,
                             ModelTypeToJavapoetType modelTypeToJavapoetType) {

    }
}
