package org.agentelf.model.umlstate;

import java.lang.String;

public record Transition(String trigger, String activity, String nextState) {
}
