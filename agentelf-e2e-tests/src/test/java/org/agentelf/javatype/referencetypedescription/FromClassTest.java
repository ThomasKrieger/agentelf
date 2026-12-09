package org.agentelf.javatype.referencetypedescription;

import org.agentelf.handle.ReferenceTypeHandle;
import org.junit.jupiter.api.Test;
import sootup.core.model.SourceType;
import sootup.java.bytecode.frontend.inputlocation.PathBasedAnalysisInputLocation;
import sootup.java.core.views.JavaView;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FromClassTest {

    private static final ReferenceTypeHandle ABSTRACT_CLASS_HANDLE = new ReferenceTypeHandle("org.agentelf.guineapig", "AbstractClass");
    private static final ReferenceTypeHandle INTERFACE_HANDLE = new ReferenceTypeHandle("org.agentelf.guineapig", "Interface");
    private static final ReferenceTypeHandle FIRST_PARENT_INTERFACE_HANDLE = new ReferenceTypeHandle("org.agentelf.guineapig", "FirstParentInterface");


    private final JavaView view = new JavaView(List.of(PathBasedAnalysisInputLocation.create(Path.of("target/classes"), SourceType.Application)));

    private FromClass getFromClass(ReferenceTypeHandle handle) {
        return view.getClasses()
                .map(FromClass::new)
                .filter(  from -> from.getHandle().equals(handle))
                .findFirst()
                .get();
    }


    @Test
    void abstractClass() {
        FromClass cl = getFromClass(ABSTRACT_CLASS_HANDLE);
        assertEquals(Set.of(INTERFACE_HANDLE,FIRST_PARENT_INTERFACE_HANDLE) , cl.getImplementedTypes());
    }

}
