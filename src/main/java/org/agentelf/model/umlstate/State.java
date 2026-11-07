package org.agentelf.model.umlstate;

import java.util.Set;

public record State(Set<Transition> transitions, Set<StateMethod> methods,
                    Set<AbstractState> extendsState) implements AbstractOrConcreteState {
}
