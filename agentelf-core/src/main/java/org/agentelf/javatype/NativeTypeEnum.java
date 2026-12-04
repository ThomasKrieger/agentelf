package org.agentelf.javatype;

import com.palantir.javapoet.TypeName;
import lombok.Getter;

public enum NativeTypeEnum {
    VOID(TypeName.VOID,""),
    BOOLEAN(TypeName.BOOLEAN,"false"),
    BYTE(TypeName.BYTE,"0"),
    SHORT(TypeName.SHORT,"0"),
    INT(TypeName.INT,"0"),
    LONG(TypeName.LONG,"0"),
    CHAR(TypeName.CHAR,"''"),
    FLOAT(TypeName.FLOAT,"0"),
    DOUBLE(TypeName.DOUBLE,"0");

    @Getter
    private final TypeName typeName;
    @Getter
    private final String undefinedValue;


    NativeTypeEnum(TypeName typeName, String undefinedValue) {
        this.typeName = typeName;
        this.undefinedValue = undefinedValue;
    }

}
