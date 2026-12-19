package org.agentelf.llm.outputformat;

import org.agentelf.json.GenericJSONParser;
import org.agentelf.model.functional.FunctionalModel;
import org.agentelf.yaml.GenericYAMLParser;

import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;

public class OutputFormatFunctionalModel implements LLMOutputFormat {

    public static <MODEL>String fromJsonToYaml(String source, Class<MODEL> format) throws IOException {
        source = source.replaceAll("(?m)^```.*$", "");

        GenericJSONParser<MODEL> parser = new GenericJSONParser<>(format);
        MODEL model = parser.parse(new StringReader(source));
        StringWriter stringWriter = new StringWriter();

        GenericYAMLParser<MODEL> yamlParser = new GenericYAMLParser<>(format);
        yamlParser.writeYaml(model,stringWriter);
        return stringWriter.toString();
    }

    public static String addToPrompt(String prompt, String resource) throws IOException {
        try(InputStream input = OutputFormatFunctionalModel.class.getResourceAsStream(resource)) {
            String example = new String(input.readAllBytes(), StandardCharsets.UTF_8);
            return prompt +
                    System.lineSeparator() + "Use Json output format same as"  + System.lineSeparator() + example +
                    System.lineSeparator() + "Output exactly one Json File and nothing else.";
        }
    }

    @Override
    public String addToPrompt(String prompt) throws IOException {
        return addToPrompt(prompt,"FunctionalModel.json");

    }

    @Override
    public String toText(String llmResponse) throws IOException {
     return fromJsonToYaml(llmResponse, FunctionalModel.class);
    }

}
