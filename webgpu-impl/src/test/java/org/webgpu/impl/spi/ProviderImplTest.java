package org.webgpu.impl.spi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.EnumSet;

import org.junit.jupiter.api.Test;
import org.webgpu.api.BlendFactor;
import org.webgpu.api.BlendOperation;
import org.webgpu.api.BufferBindingType;
import org.webgpu.api.ChainedStruct;
import org.webgpu.api.CompareFunction;
import org.webgpu.api.OptionalBool;
import org.webgpu.api.SType;
import org.webgpu.api.ShaderSourceSPIRV;
import org.webgpu.api.ShaderSourceWGSL;
import org.webgpu.api.StencilFaceState;
import org.webgpu.api.TextureFormat;
import org.webgpu.api.TextureUsage;
import org.webgpu.api.TextureViewDimension;
import org.webgpu.api.TextureAspect;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUBlendComponent;
import org.webgpu.panama.WGPUBufferBindingLayout;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUDepthStencilState;
import org.webgpu.panama.WGPURenderPassColorAttachment;
import org.webgpu.panama.WGPUShaderModuleDescriptor;
import org.webgpu.panama.WGPUShaderSourceSPIRV;
import org.webgpu.panama.WGPUShaderSourceWGSL;
import org.webgpu.panama.WGPUStencilFaceState;
import org.webgpu.panama.WGPUStringView;
import org.webgpu.panama.WGPUTextureViewDescriptor;

class ProviderImplTest {

    @Test
    void renderPassColorAttachmentDefaultsDepthSliceToUndefined() {
        var provider = new RenderPassColorAttachmentProviderImpl();

        assertEquals(-1, WGPURenderPassColorAttachment.depthSlice(provider.initializer()));
    }

    @Test
    void bufferBindingLayoutProviderMapsStructFields() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment struct = WGPUBufferBindingLayout.allocate(arena);
            WGPUBufferBindingLayout.type(struct, BufferBindingType.UNIFORM.ordinal());
            WGPUBufferBindingLayout.hasDynamicOffset(struct, 1);
            WGPUBufferBindingLayout.minBindingSize(struct, 512L);

            BufferBindingLayoutProviderImpl provider = new BufferBindingLayoutProviderImpl();

            assertEquals(BufferBindingType.UNIFORM, provider.type(struct));
            assertTrue(provider.hasDynamicOffset(struct));
            assertEquals(512L, provider.minBindingSize(struct));
        }
    }

    @Test
    void blendComponentProviderMapsStructFields() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment struct = WGPUBlendComponent.allocate(arena);
            WGPUBlendComponent.operation(struct, BlendOperation.ADD.ordinal());
            WGPUBlendComponent.srcFactor(struct, BlendFactor.ONE.ordinal());
            WGPUBlendComponent.dstFactor(struct, BlendFactor.ZERO.ordinal());

            BlendComponentProviderImpl provider = new BlendComponentProviderImpl();

            assertEquals(BlendOperation.ADD, provider.operation(struct));
            assertEquals(BlendFactor.ONE, provider.srcFactor(struct));
            assertEquals(BlendFactor.ZERO, provider.dstFactor(struct));
        }
    }

    @Test
    void chainGettersReadExtensionAndNextNode() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment descriptor = WGPUShaderModuleDescriptor.allocate(arena);
            MemorySegment wgsl = WGPUShaderSourceWGSL.allocate(arena);
            MemorySegment spirv = WGPUShaderSourceSPIRV.allocate(arena);
            WGPUChainedStruct.sType(WGPUShaderSourceWGSL.chain(wgsl), SType.SHADER_SOURCE_WGSL.value());
            WGPUStringView.length(WGPUShaderSourceWGSL.code(wgsl), 42);
            WGPUChainedStruct.sType(WGPUShaderSourceSPIRV.chain(spirv), SType.SHADER_SOURCE_SPIRV.value());
            WGPUChainedStruct.next(WGPUShaderSourceWGSL.chain(wgsl), spirv);
            WGPUShaderModuleDescriptor.nextInChain(descriptor, wgsl);

            var first = new ShaderModuleDescriptorProviderImpl().getChainedStruct(descriptor).orElseThrow();
            assertEquals(SType.SHADER_SOURCE_WGSL, first.sType());
            var shader = assertInstanceOf(ShaderSourceWGSL.class, first.struct());
            assertEquals(42, WGPUStringView.length(WGPUShaderSourceWGSL.code(StructTools.fetchSegment(shader))));

            var second = new ShaderSourceWGSLProviderImpl().getChainedStruct(wgsl).orElseThrow();
            assertEquals(SType.SHADER_SOURCE_SPIRV, second.sType());
            assertInstanceOf(ShaderSourceSPIRV.class, second.struct());
            assertTrue(new ShaderSourceSPIRVProviderImpl().getChainedStruct(spirv).isEmpty());
        }
    }

    @Test
    void chainGetterHandlesEmptyAndUnknownTypes() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment descriptor = WGPUShaderModuleDescriptor.allocate(arena);
            var provider = new ShaderModuleDescriptorProviderImpl();
            assertTrue(provider.getChainedStruct(descriptor).isEmpty());

            MemorySegment header = WGPUChainedStruct.allocate(arena);
            WGPUChainedStruct.sType(header, Integer.MAX_VALUE);
            WGPUShaderModuleDescriptor.nextInChain(descriptor, header);
            assertThrows(IllegalArgumentException.class, () -> provider.getChainedStruct(descriptor));
            WGPUChainedStruct.sType(header, SType.NULL.value());
            assertThrows(IllegalArgumentException.class, () -> provider.getChainedStruct(descriptor));
        }
    }

    @Test
    void depthStencilStateProviderMapsAllFieldsAndChainsExtensions() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment struct = WGPUDepthStencilState.allocate(arena);
            MemorySegment front = WGPUStencilFaceState.allocate(arena);
            MemorySegment back = WGPUStencilFaceState.allocate(arena);
            WGPUStencilFaceState.compare(front, CompareFunction.GREATER.value());
            WGPUStencilFaceState.compare(back, CompareFunction.LESS_EQUAL.value());

            var frontState = StructTools.placeSegment(front, StencilFaceState.class);
            var backState = StructTools.placeSegment(back, StencilFaceState.class);
            var provider = new DepthStencilStateProviderImpl();

            provider.format(struct, TextureFormat.DEPTH32_FLOAT);
            provider.depthWriteEnabled(struct, OptionalBool.TRUE);
            provider.depthCompare(struct, CompareFunction.GREATER);
            provider.stencilFront(struct, frontState);
            provider.stencilBack(struct, backState);
            provider.stencilReadMask(struct, 0x1234);
            provider.stencilWriteMask(struct, 0x5678);
            provider.depthBias(struct, -4);
            provider.depthBiasSlopeScale(struct, 1.25f);
            provider.depthBiasClamp(struct, -0.5f);

            assertEquals(TextureFormat.DEPTH32_FLOAT, provider.format(struct));
            assertEquals(OptionalBool.TRUE, provider.depthWriteEnabled(struct));
            assertEquals(CompareFunction.GREATER, provider.depthCompare(struct));
            assertEquals(CompareFunction.GREATER.value(),
                    WGPUStencilFaceState.compare(StructTools.fetchSegment(provider.stencilFront(struct))));
            assertEquals(CompareFunction.LESS_EQUAL.value(),
                    WGPUStencilFaceState.compare(StructTools.fetchSegment(provider.stencilBack(struct))));
            assertEquals(0x1234, provider.stencilReadMask(struct));
            assertEquals(0x5678, provider.stencilWriteMask(struct));
            assertEquals(-4, provider.depthBias(struct));
            assertEquals(1.25f, provider.depthBiasSlopeScale(struct));
            assertEquals(-0.5f, provider.depthBiasClamp(struct));

            var first = new ShaderSourceWGSL();
            var second = new ShaderSourceSPIRV();
            provider.addChainedStruct(struct, new ChainedStruct<>(first, SType.SHADER_SOURCE_WGSL));
            provider.addChainedStruct(struct, new ChainedStruct<>(second, SType.SHADER_SOURCE_SPIRV));

            var head = provider.getChainedStruct(struct).orElseThrow();
            assertEquals(SType.SHADER_SOURCE_SPIRV, head.sType());
            assertInstanceOf(ShaderSourceSPIRV.class, head.struct());
            var tail = new ShaderSourceSPIRVProviderImpl()
                    .getChainedStruct(StructTools.fetchSegment((ShaderSourceSPIRV) head.struct()))
                    .orElseThrow();
            assertEquals(SType.SHADER_SOURCE_WGSL, tail.sType());
            assertInstanceOf(ShaderSourceWGSL.class, tail.struct());
        }
    }

    @Test
    void textureViewDescriptorProviderMapsAllFieldsAndChainsExtensions() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment struct = WGPUTextureViewDescriptor.allocate(arena);
            var provider = new TextureViewDescriptorProviderImpl();

            provider.label(struct, "shadow-view");
            provider.format(struct, TextureFormat.DEPTH32_FLOAT);
            provider.dimension(struct, TextureViewDimension.TWO_D_ARRAY);
            provider.baseMipLevel(struct, 2);
            provider.mipLevelCount(struct, 4);
            provider.baseArrayLayer(struct, 1);
            provider.arrayLayerCount(struct, 6);
            provider.aspect(struct, org.webgpu.api.TextureAspect.DEPTH_ONLY);
            provider.usage(struct, EnumSet.of(TextureUsage.TEXTURE_BINDING, TextureUsage.STORAGE_BINDING));

            assertEquals("shadow-view", provider.label(struct));
            assertEquals(TextureFormat.DEPTH32_FLOAT, provider.format(struct));
            assertEquals(TextureViewDimension.TWO_D_ARRAY, provider.dimension(struct));
            assertEquals(2, provider.baseMipLevel(struct));
            assertEquals(4, provider.mipLevelCount(struct));
            assertEquals(1, provider.baseArrayLayer(struct));
            assertEquals(6, provider.arrayLayerCount(struct));
            assertEquals(TextureAspect.DEPTH_ONLY, provider.aspect(struct));
            assertEquals(EnumSet.of(TextureUsage.TEXTURE_BINDING, TextureUsage.STORAGE_BINDING),
                    provider.usage(struct));

            var extension = new ShaderSourceWGSL();
            provider.addChainedStruct(struct, new ChainedStruct<>(extension, SType.SHADER_SOURCE_WGSL));
            var head = provider.getChainedStruct(struct).orElseThrow();
            assertEquals(SType.SHADER_SOURCE_WGSL, head.sType());
            assertInstanceOf(ShaderSourceWGSL.class, head.struct());
        }
    }
}
