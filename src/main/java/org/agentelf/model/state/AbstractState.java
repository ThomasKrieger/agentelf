package org.agentelf.model.state;

import java.util.List;
import java.util.Set;
import org.agentelf.model.FieldDeclaration;

public record AbstractState(List<FieldDeclaration> fields, Set<Transition> transitions,
    Set<TypeMethod> methods, Set<AbstractState> extendsState) implements AbstractOrConcreteState {
}
