package org.agentelf.action.model;

import org.agentelf.api.Action;
import org.agentelf.model.source.SourceModel;
import org.agentelf.yaml.GenericYAMLParser;
import org.springframework.stereotype.Component;

import java.io.*;

@Component
public class LoadModel {

    @Action(arguments = {"modelPath"},
            returnVariable = "model")
    public SourceModel loadStateModel(String modelPath) throws IOException {
        try(Reader stream = new InputStreamReader(new FileInputStream(modelPath))) {
            return new GenericYAMLParser<>(SourceModel.class).parse(stream);
        }
    }

}