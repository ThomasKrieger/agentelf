
package org.agentelf.sourcebuilder;

import com.palantir.javapoet.AnnotationSpec;
import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.MethodSpec.Builder;
import org.agentelf.javatype.ReferenceType;

import java.util.ArrayList;
import java.util.List;

public class AbstractMethodBuilder {

    private final Builder builder;
    private final WithReferencedTypes parentBuilder;
    private final List<AnnotationSpec.Builder> pendingAnnotationBuilder = new ArrayList<>();

    public AbstractMethodBuilder(Builder builder, WithReferencedTypes parentBuilder) {
        this.builder = builder;
        this.parentBuilder = parentBuilder;
    }

    public AnnotationSpec.Builder addAnnotation(ReferenceType referenceType) {
        parentBuilder.add(referenceType.toHandle());
        AnnotationSpec.Builder annotationBuilder =
                AnnotationSpec.builder(ClassName.get(referenceType.getPackageName(), referenceType.getName()));
        pendingAnnotationBuilder.add(annotationBuilder);
        return annotationBuilder;
    }

    public MethodSpec build() {
        for (AnnotationSpec.Builder annotationBuilder : pendingAnnotationBuilder) {
            builder.addAnnotation(annotationBuilder.build());
        }
        return builder.build();
    }
}
