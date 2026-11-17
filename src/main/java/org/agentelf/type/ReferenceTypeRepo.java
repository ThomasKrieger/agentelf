package org.agentelf.type;

import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.StaticJavaParser;
import lombok.extern.slf4j.Slf4j;
import org.agentelf.graph.InheritanceGraph;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.MethodHandle;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.model.function.MethodWithPrompt;
import org.agentelf.prompt.PromptType;
import org.agentelf.type.referencetypedescription.FromSource;
import org.agentelf.type.referencetypedescription.ReferenceTypeDescription;
import sootup.java.core.JavaSootClass;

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
@Slf4j
public class ReferenceTypeRepo {

    private final InheritanceGraph inheritanceGraph = new InheritanceGraph();
    private final Map<String, Set<ReferenceTypeHandle>> nameToHandle = new HashMap<>();
    /**
     * ReferenceTypeDescription
     *      used for getting not implemented classes
     *      lookup from classes which are not known to the llm
     *
     *  ReferenceTypeDescription : FromSource | TypeToSource | FromClass
     *
     */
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

    public void putAll(Map<String, Set<ReferenceTypeHandle>>  putNameToHandle,
                       Map<ReferenceTypeHandle, ReferenceTypeDescription> putHandleToSource) {
        for(Map.Entry<String, Set<ReferenceTypeHandle>> elem : putNameToHandle.entrySet()) {
            if(nameToHandle.containsKey(elem.getKey())) {
                nameToHandle.get(elem.getKey()).addAll(elem.getValue());
            } else {
                nameToHandle.put(elem.getKey(),elem.getValue());
            }
        }
        handleToSource.putAll(putHandleToSource);
    }

    public void put(ReferenceTypeHandle handle, String source) {
        StaticJavaParser.getParserConfiguration()
                .setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_21);
        nameToHandle.computeIfAbsent(handle.name(), k -> new HashSet<>()).add(handle);
        if(handleToSource.containsKey(handle)) {
            handleToSource.get(handle).update(StaticJavaParser.parse(source));
        } else {
            handleToSource.put(handle, new FromSource(handle,StaticJavaParser.parse(source)));
        }
    }

    public void put(ReferenceTypeHandle handle , ReferenceTypeDescription referenceTypeDescription) {
        StaticJavaParser.getParserConfiguration()
                .setLanguageLevel(ParserConfiguration.LanguageLevel.JAVA_21);
        nameToHandle.computeIfAbsent(handle.name(), k -> new HashSet<>()).add(handle);
        handleToSource.put(handle, referenceTypeDescription);
    }

    public void put(ReferenceTypeHandle handle) {
        nameToHandle.computeIfAbsent(handle.name(), k -> new HashSet<>()).add(handle);
    }

    public void update(JavaSootClass sootClass) {
        String fqn = sootClass.getName();
        int lastDot = fqn.lastIndexOf('.');
        String packageName = lastDot >= 0 ? fqn.substring(0, lastDot) : "";
        String simpleName = fqn.substring(lastDot + 1);
        ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,simpleName);
        if(! handleToSource.containsKey(handle)) {
            log.warn("not found:" + handle);
            return;
        }
        handleToSource.get(handle).set(sootClass);
    }

    public void addInheritanceRelation(ReferenceTypeHandle superType,
                                       ReferenceTypeHandle subType) {
        inheritanceGraph.addInheritance(superType,subType);
    }

    public void addType(ReferenceTypeHandle type) {
        inheritanceGraph.addType(type);
    }

    public ReferenceTypeDescription getModelOrSource(ReferenceTypeHandle handle) {
        return handleToSource.get(handle);
    }

    public Map<MethodHandle, MethodWithPrompt> getAllMethodsToBeImplemented(ReferenceTypeHandle handle, PromptType promptType) {
        MethodsToBeImplemented methodsToBeImplemented = new MethodsToBeImplemented();
        inheritanceGraph.addToMethodsToBeImplemented(handle,methodsToBeImplemented,this,promptType);
        return methodsToBeImplemented.getMethodHandleToPrompt();
    }

}
