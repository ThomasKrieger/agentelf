package org.agentelf.yaml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.agentelf.model.ModelContainer;
import org.agentelf.model.javamodel.JavaModel;

import java.io.IOException;
import java.io.InputStream;


public class AgentelfModelParser {

    private final ObjectMapper mapper =
            new ObjectMapper(new YAMLFactory());

    public ModelContainer load(InputStream input) throws IOException {
        JsonNode root = mapper.readTree(input);
        String type = root.get("type").asText();

        Class<? extends ModelContainer> modelClass = switch (type) {
            case "java" -> JavaModel.class;
            default -> throw new IllegalArgumentException(
                    "Unknown model type: " + type
            );
        };

        return mapper.treeToValue(root, modelClass);
    }


}