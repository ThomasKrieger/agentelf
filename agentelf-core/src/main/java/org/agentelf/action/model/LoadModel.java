package org.agentelf.action.model;

import org.agentelf.api.Action;
import org.agentelf.model.ModelContainer;
import org.agentelf.yaml.AgentelfModelParser;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

@Component
public class LoadModel {

    @Action(arguments = {"modelPath"},
            returnVariable = "model")
    public ModelContainer loadSourceModel(String modelPath) throws IOException {
        try(InputStream stream = new FileInputStream(modelPath)) {
            return new AgentelfModelParser().load(stream);
        }
    }

}