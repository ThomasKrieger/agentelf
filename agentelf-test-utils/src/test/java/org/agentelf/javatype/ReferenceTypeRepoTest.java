package org.agentelf.javatype;

import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.referencetypedescription.FromClassMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReferenceTypeRepoTest {

    @Test
    void addAndLookup() {
        ReferenceTypeHandle handle = new ReferenceTypeHandle("expected.package", "SearchedClass");
        FromClassMock fromClass = new FromClassMock(handle);
        ReferenceTypeRepo referenceTypeRepo = new ReferenceTypeRepo();
        referenceTypeRepo.add(fromClass);
        assertEquals(new PackageLookupResult.OneResult(handle),referenceTypeRepo.lookup(handle.name()));
    }


}
