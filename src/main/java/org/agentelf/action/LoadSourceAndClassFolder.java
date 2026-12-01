package org.agentelf.action;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.nodeTypes.NodeWithName;
import org.agentelf.api.Action;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.UpdateTypeRepoWithClassesFromRuntime;
import org.agentelf.javatype.referencetypedescription.FromSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import sootup.core.model.SourceType;
import sootup.java.bytecode.frontend.inputlocation.PathBasedAnalysisInputLocation;
import sootup.java.core.views.JavaView;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

@Component
public class LoadSourceAndClassFolder {

    private final Path sourceMainDir;
    private final Path sourceTestDir;
    private final Path classMainDir;
    private final Path classTestDir;

    public LoadSourceAndClassFolder(@Value("${src.main}") Path sourceMainDir,
                                    @Value("${src.test}") Path sourceTestDir,
                                    @Value("${class.main}") Path classMainDir,
                                    @Value("${class.test}") Path classTestDir) {
        this.sourceMainDir = sourceMainDir;
        this.sourceTestDir = sourceTestDir;
        this.classMainDir = classMainDir;
        this.classTestDir = classTestDir;
    }

    @Action(arguments = {"typeRepo"})
    public void loadSourceAndClassFolder(JavaTypeRepo typeRepo) throws IOException {
        JavaParserWrapper javaParserWrapper = new JavaParserWrapper();
        processSrc(sourceMainDir,javaParserWrapper,typeRepo.getReferenceTypeRepo());
        processSrc(sourceTestDir,javaParserWrapper,typeRepo.getReferenceTypeRepo());

        JavaView view = new JavaView(
                List.of(PathBasedAnalysisInputLocation.create(classMainDir,SourceType.Application),
                        PathBasedAnalysisInputLocation.create(classTestDir,SourceType.Application)));

        view.getClasses().forEach(sootClass -> {
            typeRepo.getReferenceTypeRepo().update(sootClass);
        });
        new UpdateTypeRepoWithClassesFromRuntime().update(typeRepo.getReferenceTypeRepo());
    }

    private void processSrc(Path dir,
                        JavaParserWrapper javaParserWrapper,
                        ReferenceTypeRepo referenceTypeRepo) throws IOException {
        try (Stream<Path> paths = Files.walk(dir)) {
            paths.filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".java"))
                    .forEach( javaFile ->  parseFile(javaFile,javaParserWrapper,referenceTypeRepo) );
        }
    }

    private void parseFile(Path javaFile,
                           JavaParserWrapper javaParserWrapper,
                           ReferenceTypeRepo referenceTypeRepo) {
            try {
                CompilationUnit result =
                        javaParserWrapper.parse(javaFile);
                String packageName = result.getPackageDeclaration()
                        .map(NodeWithName::getNameAsString)
                        .orElse("");
                String className = result.getPrimaryTypeName().get();
                ReferenceTypeHandle handle = new ReferenceTypeHandle(packageName,className);
                FromSource fromSource = new FromSource(handle,result);
                referenceTypeRepo.put(handle,fromSource);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

}
