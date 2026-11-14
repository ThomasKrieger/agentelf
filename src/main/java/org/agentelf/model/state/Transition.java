package org.agentelf.model.state;

import java.lang.String;

public record Transition(String trigger,
                         String activity,
                         String nextState) {
}
