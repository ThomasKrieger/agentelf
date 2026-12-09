package org.agentelf.javatype.referencetypedescription;

import lombok.Getter;
import org.agentelf.graph.MethodsToBeImplemented;
import org.agentelf.handle.ReferenceTypeHandle;
import sootup.core.jimple.common.Value;
import sootup.core.jimple.common.constant.ClassConstant;
import sootup.core.jimple.common.constant.MethodHandle;
import sootup.core.jimple.common.constant.MethodType;
import sootup.core.jimple.common.expr.*;
import sootup.core.jimple.common.ref.JFieldRef;
import sootup.core.jimple.common.stmt.Stmt;
import sootup.core.model.Body;
import sootup.core.signatures.FieldSignature;
import sootup.core.signatures.MethodSignature;
import sootup.core.types.ArrayType;
import sootup.core.types.ClassType;
import sootup.core.types.Type;
import sootup.java.core.AnnotationUsage;
import sootup.java.core.JavaSootClass;
import sootup.java.core.JavaSootField;
import sootup.java.core.JavaSootMethod;

import java.util.*;


public class FromClass implements ReferenceTypeDescription, RelationDescription {

    @Getter
    private final ReferenceTypeHandle handle;
    private final JavaSootClass javaSootClass;
    private SourceDescription sourceDescription;

    public FromClass(JavaSootClass javaSootClass) {
        this.javaSootClass = javaSootClass;
        String fqn = javaSootClass.getName();
        int lastDot = fqn.lastIndexOf('.');
        String packageName = lastDot >= 0 ? fqn.substring(0, lastDot) : "";
        String simpleName = fqn.substring(lastDot + 1);
        this.handle = new ReferenceTypeHandle(packageName,simpleName);
    }

    @Override
    public void update(ReferenceTypeDescription referenceTypeDescription) {
        referenceTypeDescription
                .asSourceDescription()
                .ifPresent(  sourceDescription -> this.sourceDescription = sourceDescription);
    }

    @Override
    public Optional<RelationDescription> asRelationDescription() {
        return Optional.of(this);
    }

    @Override
    public Optional<SourceDescription> asSourceDescription() {
        return Optional.ofNullable(sourceDescription);
    }

    @Override
    public Set<ReferenceTypeHandle> getImplementedTypes() {
        Set<ReferenceTypeHandle> result = new HashSet<>();
        javaSootClass.getSuperclass().ifPresent(superClass -> addType(result, superClass));
        for (ClassType interfaceType : javaSootClass.getInterfaces()) {
            addType(result, interfaceType);
        }
        return result;
    }

    @Override
    public void addToMethodsToBeImplemented(MethodsToBeImplemented methodsToBeImplemented) {

    }

    @Override
    public Set<ReferenceTypeHandle> getReferencedClasses() {
        Set<ReferenceTypeHandle> result = new HashSet<>();

        // Extended superclass
        javaSootClass.getSuperclass().ifPresent(superClass -> addType(result, superClass));

        // Outer class
        javaSootClass.getOuterClass().ifPresent(outerClass -> addType(result, outerClass));

        // Implemented interfaces
        for (ClassType interfaceType : javaSootClass.getInterfaces()) {
            addType(result, interfaceType);
        }

        // ClassModel annotations
        for (AnnotationUsage annotation : javaSootClass.getAnnotations()) {
            addAnnotation(result, annotation);
        }

        // Fields and their annotations
        for (JavaSootField field : javaSootClass.getFields()) {
            addType(result, field.getType());
            for (AnnotationUsage annotation : field.getAnnotations()) {
                addAnnotation(result, annotation);
            }
        }

        // Methods: return type, parameters, exceptions, annotations, and body statements
        for (JavaSootMethod method : javaSootClass.getMethods()) {
            addType(result, method.getReturnType());

            for (Type paramType : method.getParameterTypes()) {
                addType(result, paramType);
            }

            for (ClassType exceptionType : method.getExceptionSignatures()) {
                addType(result, exceptionType);
            }

            for (AnnotationUsage annotation : method.getAnnotations()) {
                addAnnotation(result, annotation);
            }


            if (method.hasBody()) {
                Body body = method.getBody();
                body.getLocals().forEach(local -> addType(result, local.getType()));


                for (Stmt stmt : body.getStmts()) {
                    stmt.getUses().forEach(value -> addValue(result, value));
                    stmt.getDef().ifPresent(value -> addValue(result, value));

                    if (stmt.isJInvokeStmt()) {
                        List<Value> usedValues = new LinkedList<>();
                        stmt.asJInvokeStmt().collectUses(usedValues);
                        usedValues.forEach( value ->    addValue(result, value));
                    }
                    if (stmt.containsFieldRef()) {
                        addValue(result, stmt.getFieldRef());
                    }
                    if (stmt.containsArrayRef()) {
                        addValue(result, stmt.getArrayRef());
                    }
                }
            }
        }

        return result;
    }

    private void addValue(Set<ReferenceTypeHandle> result, Value value) {
        if (value == null) {
            return;
        }
        addType(result, value.getType());

        if (value instanceof AbstractInvokeExpr invokeExpr) {
            addMethodSignature(result, invokeExpr.getMethodSignature());
            if (invokeExpr instanceof JDynamicInvokeExpr dynamicInvokeExpr) {
                addMethodSignature(result, dynamicInvokeExpr.getBootstrapMethodSignature());
                for (Value arg : dynamicInvokeExpr.getBootstrapArgs()) {
                    addValue(result, arg);
                }
            }
        } else if (value instanceof JFieldRef fieldRef) {
            addFieldSignature(result, fieldRef.getFieldSignature());
        } else if (value instanceof JCastExpr castExpr) {
            addType(result, castExpr.getType());
        } else if (value instanceof JInstanceOfExpr instanceOfExpr) {
            addType(result, instanceOfExpr.getCheckType());
        } else if (value instanceof JNewArrayExpr newArrayExpr) {
            addType(result, newArrayExpr.getBaseType());
        } else if (value instanceof JNewMultiArrayExpr newMultiArrayExpr) {
            addType(result, newMultiArrayExpr.getBaseType());
        } else if (value instanceof ClassConstant classConstant) {
            addClassConstant(result, classConstant);
        } else if (value instanceof MethodHandle methodHandle) {
            if (methodHandle.getReferenceSignature() instanceof MethodSignature methodSig) {
                addMethodSignature(result, methodSig);
            } else if (methodHandle.getReferenceSignature() instanceof FieldSignature fieldSig) {
                addFieldSignature(result, fieldSig);
            }
        } else if (value instanceof MethodType methodType) {
            addType(result, methodType.getReturnType());
            for (Type paramType : methodType.getParameterTypes()) {
                addType(result, paramType);
            }
        }
    }

    private void addMethodSignature(Set<ReferenceTypeHandle> result, MethodSignature methodSignature) {
        if (methodSignature == null) {
            return;
        }
        addType(result, methodSignature.getDeclClassType());
        addType(result, methodSignature.getType());
        for (Type paramType : methodSignature.getParameterTypes()) {
            addType(result, paramType);
        }
    }

    private void addFieldSignature(Set<ReferenceTypeHandle> result, FieldSignature fieldSignature) {
        if (fieldSignature == null) {
            return;
        }
        addType(result, fieldSignature.getDeclClassType());
        addType(result, fieldSignature.getType());
    }

    private void addAnnotation(Set<ReferenceTypeHandle> result, AnnotationUsage annotation) {
        if (annotation == null) {
            return;
        }
        addType(result, annotation.getAnnotation());
        if (annotation.getValues() != null) {
            for (Object val : annotation.getValues().values()) {
                addAnnotationValue(result, val);
            }
        }
    }

    private void addAnnotationValue(Set<ReferenceTypeHandle> result, Object val) {
        if (val instanceof AnnotationUsage nestedAnnotation) {
            addAnnotation(result, nestedAnnotation);
        } else if (val instanceof Type type) {
            addType(result, type);
        } else if (val instanceof ClassConstant classConstant) {
            addClassConstant(result, classConstant);
        } else if (val instanceof FieldSignature fieldSignature) {
            addFieldSignature(result, fieldSignature);
        } else if (val instanceof Value v) {
            addValue(result, v);
        } else if (val instanceof Collection<?> collection) {
            for (Object item : collection) {
                addAnnotationValue(result, item);
            }
        } else if (val instanceof Object[] array) {
            for (Object item : array) {
                addAnnotationValue(result, item);
            }
        }
    }

    private void addClassConstant(Set<ReferenceTypeHandle> result, ClassConstant classConstant) {
        String val = classConstant.getValue();
        while (val.startsWith("[")) {
            val = val.substring(1);
        }
        if (val.startsWith("L") && val.endsWith(";")) {
            val = val.substring(1, val.length() - 1);
        }
        if (val.length() == 1 && "ZBCSIFJD V".contains(val)) {
            return;
        }
        String fqn = val.replace('/', '.');
        int lastDot = fqn.lastIndexOf('.');
        if (lastDot != -1) {
            result.add(new ReferenceTypeHandle(fqn.substring(0, lastDot), fqn.substring(lastDot + 1)));
        } else if (!fqn.isEmpty()) {
            result.add(new ReferenceTypeHandle("", fqn));
        }
    }

    private void addType(Set<ReferenceTypeHandle> result, Type type) {
        if (type instanceof ArrayType arrayType) {
            addType(result, arrayType.getBaseType());
        } else if (type instanceof ClassType classType) {
            if( !(classType.getPackageName().getName().equals("java.lang") && classType.getClassName().equals("Object"))) {
                result.add(new ReferenceTypeHandle(classType.getPackageName().getName(), classType.getClassName()));
            }
        }
    }

}
