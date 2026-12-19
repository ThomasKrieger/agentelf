package org.agentelf.json;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.Reader;

public class GenericJSONParser<RESULT> {

    private final ObjectMapper mapper;
    private final Class<RESULT> classOfResult;

    public GenericJSONParser(Class<RESULT> classOfResult) {
        this.classOfResult = classOfResult;
        this.mapper = new ObjectMapper();
    }

    public RESULT parse(Reader reader) throws IOException {
        return mapper.readValue(reader, classOfResult);
    }

}