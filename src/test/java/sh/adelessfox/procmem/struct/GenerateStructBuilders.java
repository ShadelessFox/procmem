// SPDX-License-Identifier: MIT
// SPDX-FileCopyrightText: 2026 ShadelessFox

package sh.adelessfox.procmem.struct;

import com.squareup.javapoet.*;
import sh.adelessfox.procmem.Type;

import javax.annotation.processing.Generated;
import javax.lang.model.element.Modifier;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.IntStream;

public final class GenerateStructBuilders {
    private static final int MAX_FIELDS = 63;
    private static final String PACKAGE_NAME = "sh.adelessfox.procmem.struct";

    private static final ClassName BUILDER_NAME = ClassName.get(PACKAGE_NAME, "StructBuilder");
    private static final ClassName FIELD_NAME = ClassName.get(StructMember.Field.class);
    private static final ClassName STRUCT_TYPE_NAME = ClassName.get(StructType.class);
    private static final ClassName TYPE_SIZED_NAME = ClassName.get(Type.Sized.class);
    private static final ClassName FUNCTION_NAME = ClassName.get(Function.class);
    private static final TypeVariableName T_NAME = TypeVariableName.get("T");
    private static final TypeName DEFINITION_TYPE = ParameterizedTypeName.get(ClassName.get(StructDefinition.class), T_NAME);

    static void main(String[] args) throws IOException {
        if (args.length > 1) {
            throw new IllegalArgumentException("Usage: GenerateStructBuilders [source-directory]");
        }
        generate().writeTo(args.length == 0 ? Path.of("src/main/java") : Path.of(args[0]));
    }

    static JavaFile generate() {
        var builder = TypeSpec.classBuilder(BUILDER_NAME)
            .addJavadoc(
                """
                    An immutable staged builder for structures with up to $L fields.
                    
                    @param <T> the constructed value type
                    """, MAX_FIELDS)
            .addAnnotation(AnnotationSpec.builder(Generated.class)
                .addMember("value", "$S", GenerateStructBuilders.class)
                .build())
            .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT, Modifier.SEALED)
            .addTypeVariable(T_NAME)
            .addField(String.class, "name", Modifier.FINAL)
            .addField(DEFINITION_TYPE, "layout", Modifier.FINAL)
            .addMethod(MethodSpec.constructorBuilder()
                .addParameter(String.class, "name")
                .addParameter(DEFINITION_TYPE, "layout")
                .addStatement("this.name = name")
                .addStatement("this.layout = layout")
                .build())
            .addMethod(MethodSpec.methodBuilder("of")
                .addModifiers(Modifier.PUBLIC, Modifier.STATIC)
                .addTypeVariable(T_NAME)
                .addParameter(String.class, "name")
                .returns(stageType(0))
                .addStatement("return new $T<>(name, $T.empty(name))", stageName(0), StructDefinition.class)
                .build());

        for (int arity = 0; arity <= MAX_FIELDS; arity++) {
            builder.addType(stage(arity));
        }

        for (int arity = 1; arity <= MAX_FIELDS; arity++) {
            builder.addType(constructorType(arity));
        }

        return JavaFile.builder(PACKAGE_NAME, builder.build())
            .indent("    ")
            .skipJavaLangImports(true)
            .build();
    }

    private static TypeSpec stage(int arity) {
        var fields = fieldTypes(arity);
        var builder = TypeSpec.classBuilder(stageName(arity))
            .addJavadoc("@hidden")
            .addModifiers(Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL)
            .addTypeVariable(T_NAME)
            .addTypeVariables(fields)
            .superclass(ParameterizedTypeName.get(BUILDER_NAME, T_NAME));

        var constructor = MethodSpec.constructorBuilder()
            .addParameter(String.class, "name")
            .addParameter(DEFINITION_TYPE, "layout")
            .addStatement("super(name, layout)");

        for (var field : fields) {
            var type = ParameterizedTypeName.get(FIELD_NAME, T_NAME, field);
            var name = fieldName(field);
            builder.addField(type, name, Modifier.PRIVATE, Modifier.FINAL);
            constructor.addParameter(type, name).addStatement("this.$L = $L", name, name);
        }
        builder.addMethod(constructor.build());

        if (arity < MAX_FIELDS) {
            var nextField = TypeVariableName.get("F" + arity);
            var arguments = stageArguments(fields, "placement.layout()");
            arguments.add("placement.field()");
            builder.addMethod(MethodSpec.methodBuilder("field")
                .addJavadoc(
                    """
                        Appends $L field to the structure without modifying this builder.
                        <p>
                        The field's offset and alignment are resolved for the target memory layout.
                        
                        @param name the field name, unique within this structure
                        @param getter extracts the field value when writing a structure
                        @param type the field's reader, writer, and layout
                        @param <$L> the field value type
                        @return a new builder including the appended field
                        @throws IllegalArgumentException if a field with the same name already exists
                        """, ordinalNumeral(arity + 1), nextField.name)
                .addModifiers(Modifier.PUBLIC)
                .addTypeVariable(nextField)
                .addParameter(String.class, "name")
                .addParameter(ParameterizedTypeName.get(FUNCTION_NAME, T_NAME, nextField), "getter")
                .addParameter(ParameterizedTypeName.get(TYPE_SIZED_NAME, nextField), "type")
                .returns(stageType(arity + 1))
                .addStatement("var placement = layout.append(name, getter, type)")
                .addStatement("return new $T<>($L)", stageName(arity + 1), String.join(", ", arguments))
                .build());
        }

        builder.addMethod(MethodSpec.methodBuilder("padding")
            .addJavadoc("""
                Appends explicit padding without modifying this builder.
                <p>
                Padding does not add a constructor argument or advance the field stage.
                Subsequent fields still follow their target-specific alignment requirements.
                
                @param bytes the non-negative number of padding bytes
                @return a new builder with the updated layout
                @throws IllegalArgumentException if {@code bytes} is negative
                """)
            .addModifiers(Modifier.PUBLIC)
            .addParameter(long.class, "bytes")
            .returns(stageType(arity))
            .addStatement(
                "return new $T<>($L)", stageName(arity),
                String.join(", ", stageArguments(fields, "layout.padding(bytes)")))
            .build());

        if (arity > 0) {
            var arguments = new ArrayList<TypeName>(fields);
            arguments.add(T_NAME);
            var reads = fields.stream().map(f -> fieldName(f) + ".read(pointer, resolved)").toList();
            builder.addMethod(MethodSpec.methodBuilder("build")
                .addJavadoc("""
                    Builds a structure type using the supplied constructor and field getters.
                    <p>
                    Each read passes the field values to the constructor in declaration order;
                    padding is not passed. Writes obtain field values through the getters and
                    leave explicit padding and alignment gaps untouched.
                    
                    @param constructor constructs a value from the decoded fields
                    @return a structure type retaining this declaration and its target-specific layout
                    """)
                .addModifiers(Modifier.PUBLIC)
                .addParameter(ParameterizedTypeName.get(constructorName(arity), arguments.toArray(TypeName[]::new)), "constructor")
                .returns(ParameterizedTypeName.get(STRUCT_TYPE_NAME, T_NAME))
                .addStatement("return layout.build((pointer, resolved) -> constructor.create($L))", String.join(", ", reads))
                .build());
        }
        return builder.build();
    }

    private static TypeSpec constructorType(int arity) {
        var method = MethodSpec.methodBuilder("create")
            .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
            .returns(T_NAME);
        var fields = fieldTypes(arity);
        for (var field : fields) {
            method.addParameter(field, fieldName(field));
        }
        return TypeSpec.interfaceBuilder(constructorName(arity))
            .addJavadoc("@hidden")
            .addModifiers(Modifier.PUBLIC)
            .addAnnotation(FunctionalInterface.class)
            .addTypeVariables(fields)
            .addTypeVariable(T_NAME)
            .addMethod(method.build())
            .build();
    }

    private static ArrayList<String> stageArguments(List<TypeVariableName> fields, String layout) {
        var arguments = new ArrayList<String>();
        arguments.add("this.name");
        arguments.add(layout);
        for (TypeVariableName field : fields) {
            arguments.add(fieldName(field));
        }
        return arguments;
    }

    private static TypeName stageType(int arity) {
        var arguments = new ArrayList<TypeName>();
        arguments.add(T_NAME);
        arguments.addAll(fieldTypes(arity));
        return ParameterizedTypeName.get(stageName(arity), arguments.toArray(TypeName[]::new));
    }

    private static ClassName stageName(int arity) {
        return BUILDER_NAME.nestedClass("Fields" + arity);
    }

    private static ClassName constructorName(int arity) {
        return BUILDER_NAME.nestedClass("Constructor" + arity);
    }

    private static String fieldName(TypeVariableName field) {
        return field.name.toLowerCase(Locale.ROOT);
    }

    private static List<TypeVariableName> fieldTypes(int arity) {
        return IntStream.range(0, arity).mapToObj(i -> TypeVariableName.get("F" + i)).toList();
    }

    private static String ordinalNumeral(int number) {
        var suffix = switch (number % 100) {
            case 11, 12, 13 -> "th";
            default -> switch (number % 10) {
                case 1 -> "st";
                case 2 -> "nd";
                case 3 -> "rd";
                default -> "th";
            };
        };
        return number + suffix;
    }
}
