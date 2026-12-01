package org.agentelf.action;

import org.agentelf.api.Action;
import org.agentelf.model.typemodel.TypeModel;
import org.agentelf.yaml.GenericParser;
import org.springframework.stereotype.Component;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;

@Component
public class LoadTypeModel {

    @Action(arguments = {"modelPath"},
            returnVariable = "model")
    public TypeModel loadStateModel(String modelPath) throws IOException {
        try(Reader reader = new FileReader(modelPath)) {
            return new GenericParser<>(TypeModel.class).parse(reader);
        }
    }

}