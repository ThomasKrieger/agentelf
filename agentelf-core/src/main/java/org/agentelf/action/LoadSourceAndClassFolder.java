package org.agentelf.action;

import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.nodeTypes.NodeWithName;
import lombok.AllArgsConstructor;
import org.agentelf.api.Action;
import org.agentelf.config.ConfigRepository;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.javaparser.JavaParserWrapper;
import org.agentelf.javatype.JavaTypeRepo;
import org.agentelf.javatype.ReferenceTypeRepo;
import org.agentelf.javatype.referencetypedescription.FromClass;
import org.agentelf.javatype.referencetypedescription.FromSource;
import org.springframework.stereotype.Component;
import sootup.core.inputlocation.AnalysisInputLocation;
import sootup.core.model.SourceType;
import sootup.java.bytecode.frontend.inputlocation.JrtFileSystemAnalysisInputLocation;
import sootup.java.bytecode.frontend.inputlocation.PathBasedAnalysisInputLocation;
import sootup.java.core.views.JavaView;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Stream;

@Component
@AllArgsConstructor
public class LoadSourceAndClassFolder {

    private final ConfigRepository configRepository;


    @Action(arguments = {"typeRepo"})
    public void loadSourceAndClassFolder(JavaTypeRepo typeRepo) throws IOException {
        projectRoots().forEach( projectRoot -> {
            try {
                processProjectSource(projectRoot,typeRepo);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        List<AnalysisInputLocation> list = new LinkedList<>();
        projectRoots().forEach( root -> appendClassFolder(root, list));
        AnalysisInputLocation runtime =
                new JrtFileSystemAnalysisInputLocation();
        list.add(runtime);
        JavaView view = new JavaView(list);
        view.getClasses().forEach(sootClass -> {
            typeRepo.getReferenceTypeRepo().add(new FromClass(sootClass));
        });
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

    private void processProjectSource(Path projectRoot, JavaTypeRepo typeRepo) throws IOException {
        JavaParserWrapper javaParserWrapper = new JavaParserWrapper();
        processSrc(projectRoot.resolve("src/main/java"),javaParserWrapper,typeRepo.getReferenceTypeRepo());
        processSrc(projectRoot.resolve("src/test/java"),javaParserWrapper,typeRepo.getReferenceTypeRepo());
    }

    private void appendClassFolder(Path projectRoot, List<AnalysisInputLocation> list) {
        list.add(PathBasedAnalysisInputLocation.create(projectRoot.resolve("target/classes"), SourceType.Application));
        list.add(PathBasedAnalysisInputLocation.create(projectRoot.resolve("target/test-classes"), SourceType.Application));
    }

    private List<Path> projectRoots() {
        List<String> projects = configRepository.getConfig().projects();
        if(projects == null) {
            return List.of(Path.of("."));
        }
        return projects.stream().map(Path::of).toList();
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
                referenceTypeRepo.add(fromSource);

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

}
