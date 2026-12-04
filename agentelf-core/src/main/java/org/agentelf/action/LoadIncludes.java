package org.agentelf.action;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.nodeTypes.NodeWithName;
import com.github.javaparser.ast.nodeTypes.NodeWithSimpleName;
import org.agentelf.api.Action;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;


@Component
public class LoadIncludes {

    @Action(arguments = {"prompt", "includes", "processedTypes"},
            returnVariable = "prompt")
    public String loadIncludes(String prompt, List<String> includes, Set<ReferenceTypeHandle> processedTypes) throws Exception {
        JavaParserWrapper javaParserWrapper = new JavaParserWrapper();
        StringBuilder result = new StringBuilder();
        if (includes != null) {
            for (String include : includes) {
                result.append(System.lineSeparator());
                try (InputStream inputStream = Files.newInputStream(Path.of(include))) {
                    if(include.endsWith(".java")) {
                        CompilationUnit compilationUnit = javaParserWrapper.parse(Path.of(include));
                        String packageName = compilationUnit.getPackageDeclaration()
                                .map(NodeWithName::getNameAsString)
                                .orElse("");
                        compilationUnit.getTypes().stream()
                                .map(NodeWithSimpleName::getNameAsString)
                                .forEach( name -> processedTypes.add(new ReferenceTypeHandle(packageName,name)));
                    }
                    result.append(new String(inputStream.readAllBytes(), StandardCharsets.UTF_8));
                }
            }
        }
        result.append(System.lineSeparator());
        result.append(prompt);
        return result.toString();
    }

}