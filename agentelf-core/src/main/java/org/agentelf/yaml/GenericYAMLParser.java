package org.agentelf.yaml;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

public class GenericYAMLParser<RESULT> {

    private final ObjectMapper mapper;
    private final Class<RESULT> classOfResult;

    public GenericYAMLParser(Class<RESULT> classOfResult) {
        this.classOfResult = classOfResult;
        this.mapper = new ObjectMapper(new YAMLFactory());
    }

    public RESULT parse(Reader reader) throws IOException {
        return mapper.readValue(reader, classOfResult);
    }

    public void writeYaml(RESULT object, Writer writer) throws IOException {
        mapper.writeValue(writer, object);
    }

}