package org.agentelf.sourcebuilder;

import org.agentelf.handle.ReferenceTypeHandle;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


public class SourceBuilder {

    private final Map<ReferenceTypeHandle,JavaTypeBuilder> map = new HashMap<>();

    public ClassBuilder newClass(String packageName, String name) {
        ReferenceTypeHandle referenceTypeHandle = new ReferenceTypeHandle(packageName,name);
        ClassBuilder classBuilder = new ClassBuilder(referenceTypeHandle);
        map.put(referenceTypeHandle,classBuilder);
        return classBuilder;
    }

    public InterfaceBuilder newInterface(String packageName, String name) {
        ReferenceTypeHandle referenceTypeHandle = new ReferenceTypeHandle(packageName,name);
        InterfaceBuilder interfaceBuilder = new InterfaceBuilder(referenceTypeHandle);
        map.put(referenceTypeHandle, interfaceBuilder);
        return interfaceBuilder;
    }

    public RecordBuilder newRecord(String packageName, String name) {
        ReferenceTypeHandle referenceTypeHandle = new ReferenceTypeHandle(packageName,name);
        RecordBuilder recordBuilder = new RecordBuilder(referenceTypeHandle);
        map.put(referenceTypeHandle,recordBuilder);
        return recordBuilder;
    }

    public JavaTypeBuilder get(String packageName,String name) {
        return map.get(new ReferenceTypeHandle(packageName,name));
    }

    public List<ReferenceTypeHandleAndSource> build() {
        List<ReferenceTypeHandleAndSource> result = new LinkedList<>();
        for(Map.Entry<ReferenceTypeHandle,JavaTypeBuilder> entry : map.entrySet()) {
            result.add(new ReferenceTypeHandleAndSource(entry.getKey(),entry.getValue()));
        }
        return result;
    }

}
