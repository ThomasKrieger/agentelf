
package org.agentelf.sourcebuilder;

import com.palantir.javapoet.AnnotationSpec;
import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.MethodSpec.Builder;
import org.agentelf.type.ReferenceType;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MethodBuilder {

    private final Builder builder;
    private final WithReferencedTypes parentBuilder;
    private final List<AnnotationSpec.Builder> pendingAnnotationBuilder = new ArrayList<>();
    private final MethodBodyBuilder methodBodyBuilder;

    public MethodBuilder(Builder builder, WithReferencedTypes parentBuilder) {
        this.builder = builder;
        this.methodBodyBuilder = new MethodBodyBuilder(builder);
        this.parentBuilder = parentBuilder;
    }

    public com.palantir.javapoet.AnnotationSpec.Builder addAnnotation(ReferenceType referenceType) {
        parentBuilder.add(referenceType.toHandle());
        AnnotationSpec.Builder annotationBuilder = AnnotationSpec.builder(
                ClassName.get(referenceType.getPackageName(), referenceType.getName()));
        pendingAnnotationBuilder.add(annotationBuilder);
        return annotationBuilder;
    }

    public MethodSpec build() {
        for (AnnotationSpec.Builder annotationBuilder : pendingAnnotationBuilder) {
            builder.addAnnotation(annotationBuilder.build());
        }
        return builder.build();
    }

    public Optional<MethodBodyBuilder> methodMethodBodyBuilder() {
        return Optional.of(methodBodyBuilder);
    }
}
