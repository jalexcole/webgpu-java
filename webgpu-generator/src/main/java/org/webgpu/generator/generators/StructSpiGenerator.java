package org.webgpu.generator.generators;

import java.lang.foreign.MemorySegment;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import javax.lang.model.element.Modifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.webgpu.generator.domain.GpuStruct;
import org.webgpu.generator.domain.YamlModel;

import com.palantir.javapoet.ClassName;
import com.palantir.javapoet.JavaFile;
import com.palantir.javapoet.MethodSpec;
import com.palantir.javapoet.ParameterSpec;
import com.palantir.javapoet.ParameterizedTypeName;
import com.palantir.javapoet.TypeName;
import com.palantir.javapoet.TypeSpec;
import com.palantir.javapoet.TypeVariableName;

public class StructSpiGenerator {
    private final YamlModel yamlModel;
    private final String packageName;
    private static final String SPI_PACKAGE = "spi";

    private static final Logger logger = LoggerFactory.getLogger(StructSpiGenerator.class);

    public StructSpiGenerator(YamlModel yamlModel, String packageName) {
        this.yamlModel = yamlModel;
        this.packageName = packageName;
    }

    public Set<JavaFile> generate() {
        return yamlModel.getStructs().stream().map(this::create)
                .map(t -> JavaFile.builder(packageName + "." + SPI_PACKAGE, t).build()).collect(Collectors.toSet());
    }

    private TypeSpec create(final GpuStruct struct) {
        final ClassName structSPIName = ClassName.get(packageName + "." + SPI_PACKAGE,
                Utils.toPascalCase(struct.getName()) + "Provider");
        final TypeSpec.Builder typeSpecBuilder = TypeSpec.interfaceBuilder(structSPIName.simpleName());
        typeSpecBuilder.addModifiers(javax.lang.model.element.Modifier.PUBLIC);
        typeSpecBuilder.addMethod(MethodSpec.methodBuilder("initializer")
                .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                .returns(MemorySegment.class)
                .build());

        // creating getter methods for each member of the struct
        for (var member : struct.getMembers()) {
            typeSpecBuilder.addMethod(MethodSpec.methodBuilder(Utils.toCamelCase(member.getName()))
                    .addParameter(ParameterSpec.builder(MemorySegment.class, "structPtr")
                            .build())
                    .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                    .returns(Utils.map(member.getType()))
                    .build());
        }

        // creating setter methods for each member of the struct.
        struct.getMembers().forEach(m -> {
            typeSpecBuilder.addMethod(MethodSpec.methodBuilder(Utils.toCamelCase(m.getName()))
                    .addParameter(ParameterSpec.builder(MemorySegment.class, "structPtr")
                            .build())
                    .addParameter(Utils.map(m.getType()), Utils.toCamelCase(m.getName()))
                    .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                    .build());
        });

        this.addChainedStruct(Map.of(structSPIName, typeSpecBuilder));
        this.getChainedStruct(Map.of(structSPIName, typeSpecBuilder));
        return typeSpecBuilder.build();
    }

    private void addChainedStruct(Map<ClassName, TypeSpec.Builder> structBuilders) {
        List<String> extensibles = this.yamlModel.getStructs().stream()
                .filter(struct -> struct.getType().equals("extensible") || struct.getType().equals("extension"))
                .map(s -> Utils.toPascalCase(s.getName())).map(e -> e + "Provider").toList();

        Set<Map.Entry<ClassName, TypeSpec.Builder>> extensibleStructs = structBuilders.entrySet().stream()
                .filter(s -> extensibles.contains(s.getKey().simpleName()))
                .collect(Collectors.toSet());

        TypeName chainedStructType = ParameterizedTypeName.get(
                ClassName.get(packageName, "ChainedStruct"),
                TypeVariableName.get("T"));

        TypeName extensibleType = ClassName.get(packageName, "Extensionable");
        TypeName wgpuStruct = ClassName.get(packageName, "WGPUStruct");

        MethodSpec addChainedStruct = MethodSpec.methodBuilder("addChainedStruct")
                .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                .addTypeVariable(TypeVariableName.get("T", extensibleType, wgpuStruct))
                .returns(TypeName.VOID)
                .addParameter(MemorySegment.class, "structPtr")
                .addParameter(chainedStructType, "chainedStruct")
                .build();

        for (Map.Entry<ClassName, TypeSpec.Builder> entry : extensibleStructs) {
            entry.getValue().addMethod(addChainedStruct);
        }

    }

    private void getChainedStruct(final Map<ClassName, TypeSpec.Builder> structBuilders) {
        final List<String> extensibles = this.yamlModel.getStructs().stream()
                .filter(struct -> struct.getType().equals("extensible") || struct.getType().equals("extension"))
                .map(s -> Utils.toPascalCase(s.getName())).map(e -> e + "Provider").toList();

        final Set<Map.Entry<ClassName, TypeSpec.Builder>> extensibleStructs = structBuilders.entrySet().stream()
                .filter(s -> extensibles.contains(s.getKey().simpleName()))
                .collect(Collectors.toSet());

        TypeName extensibleType = ClassName.get(packageName, "Extensionable");
        TypeName wgpuStruct = ClassName.get(packageName, "WGPUStruct");
        TypeName chainedStructType = ParameterizedTypeName.get(
                ClassName.get(packageName, "ChainedStruct"),
                TypeVariableName.get("?"));
        MethodSpec getChainedStruct = MethodSpec.methodBuilder("getChainedStruct")
                .addModifiers(Modifier.PUBLIC, Modifier.ABSTRACT)
                .addParameter(ParameterSpec.builder(MemorySegment.class, "structPtr").build())
                // .addTypeVariable(TypeVariableName.get("T", extensibleType, wgpuStruct))
                .returns(
                        ParameterizedTypeName.get(ClassName.get(Optional.class),
                                chainedStructType))
                .build();

        for (Map.Entry<ClassName, TypeSpec.Builder> entry : extensibleStructs) {
            entry.getValue().addMethod(getChainedStruct);
        }

    }

}
