package org.agentelf.javatype;

import org.agentelf.graph.InheritanceGraph;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javatype.referencetypedescription.ReferenceTypeDescription;
import org.agentelf.javatype.referencetypedescription.RelationDescription;
import org.agentelf.model.function.MethodWithPrompt;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *  Used for the following tasks:
 *  get full qualified name
 *  lookup classes which needs to be included
 *  methods witch needs to be implemented
 *
 */
public class ReferenceTypeRepo {

    private final InheritanceGraph inheritanceGraph = new InheritanceGraph();
    private final Map<String, Set<ReferenceTypeHandle>> nameToHandle = new HashMap<>();
    private final Map<ReferenceTypeHandle, ReferenceTypeDescription> handleToSource = new HashMap<>();

    public PackageLookupResult lookup(String name) {
        Set<ReferenceTypeHandle> result = nameToHandle.get(name);
        if(result == null) {
            return new PackageLookupResult.NoPackageFound();
        }
        if(result.isEmpty()) {
            return new PackageLookupResult.NoPackageFound();
        }
        if(result.size() > 1) {
            return new PackageLookupResult.MultipleResults(result);
        }
        return new PackageLookupResult.OneResult(result.stream().findFirst().get());
    }

    /**
     * this method is used during the creation of the model
     * to allow package lookup during creating the model classes
     * so we need this as extra step since we do not have created the ToSource Model yet.
     *
     * @param handle
     */
    public void addForImportLookupOnly(ReferenceTypeHandle handle) {
        nameToHandle.computeIfAbsent(handle.name(), k -> new HashSet<>()).add(handle);
    }

    public void add(ReferenceTypeDescription referenceTypeDescription) {
        addForImportLookupOnly(referenceTypeDescription.getHandle());

        referenceTypeDescription.asRelationDescription().ifPresent(this::addToInheritanceTree);
        ReferenceTypeDescription current = handleToSource.get(referenceTypeDescription.getHandle());
        if(current == null) {
            handleToSource.put(referenceTypeDescription.getHandle(),referenceTypeDescription);
        } else {
            current.update(referenceTypeDescription);
        }
    }

    public ReferenceTypeDescription getReferenceTypeDescription(ReferenceTypeHandle handle) {
        return handleToSource.get(handle);
    }

    public Map<MethodHandle, MethodWithPrompt> getAllMethodsToBeImplemented(ReferenceTypeHandle handle) {
        MethodsToBeImplemented methodsToBeImplemented = new MethodsToBeImplemented();
        inheritanceGraph.addToMethodsToBeImplemented(handle,methodsToBeImplemented,this);
        return methodsToBeImplemented.getMethodHandleToPrompt();
    }

    private void addToInheritanceTree(RelationDescription relationDescription) {
        inheritanceGraph.addType(relationDescription.getHandle());
        for(ReferenceTypeHandle parent : relationDescription.getImplementedTypes()) {
            inheritanceGraph.addInheritance(parent,relationDescription.getHandle());
        }
    }

}
