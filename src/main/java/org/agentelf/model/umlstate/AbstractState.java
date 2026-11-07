package org.agentelf.model.umlstate;

import java.util.Set;

public record AbstractState(Set<Transition> transitions, Set<StateMethod> methods,
                            Set<AbstractState> extendsState) implements AbstractOrConcreteState {
}
