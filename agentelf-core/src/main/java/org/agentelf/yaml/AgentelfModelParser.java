package org.agentelf.yaml;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import org.agentelf.model.AgentelfModel;
import org.agentelf.model.functional.FunctionalModel;
import org.agentelf.model.typemodel.TypeModel;

import java.io.IOException;
import java.io.InputStream;

public class AgentelfModelParser {

    private final ObjectMapper mapper =
            new ObjectMapper(new YAMLFactory());

    public AgentelfModel load(InputStream input) throws IOException {
        JsonNode root = mapper.readTree(input);
        String type = root.get("type").asText();

        Class<? extends AgentelfModel> modelClass = switch (type) {
            case "functional" -> FunctionalModel.class;
            case "type" -> TypeModel.class;
            default -> throw new IllegalArgumentException(
                    "Unknown model type: " + type
            );
        };

        return mapper.treeToValue(root, modelClass);
    }


}
