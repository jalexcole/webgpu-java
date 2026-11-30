package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.DepthStencilState;
import org.webgpu.api.Extensionable;
import org.webgpu.api.FragmentState;
import org.webgpu.api.MultisampleState;
import org.webgpu.api.PipelineLayout;
import org.webgpu.api.PrimitiveState;
import org.webgpu.api.VertexState;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RenderPipelineDescriptorProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.PipelineLayoutImpl;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUDepthStencilState;
import org.webgpu.panama.WGPUFragmentState;
import org.webgpu.panama.WGPURenderPipelineDescriptor;

/**
 * RenderPipelineDescriptorProviderImpl
 */
public class RenderPipelineDescriptorProviderImpl implements RenderPipelineDescriptorProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPURenderPipelineDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        return StringViewMapper.map(WGPURenderPipelineDescriptor.label(structPtr));
    }

    @Override
    public PipelineLayout layout(MemorySegment structPtr) {
        MemorySegment layout = WGPURenderPipelineDescriptor.layout(structPtr);
        return layout.equals(MemorySegment.NULL) ? null : new PipelineLayoutImpl(layout);
    }

    @Override
    public VertexState vertex(MemorySegment structPtr) {
        return StructTools.placeSegment(WGPURenderPipelineDescriptor.vertex(structPtr), VertexState.class);
    }

    @Override
    public PrimitiveState primitive(MemorySegment structPtr) {
        return StructTools.placeSegment(WGPURenderPipelineDescriptor.primitive(structPtr), PrimitiveState.class);
    }

    @Override
    public DepthStencilState depthStencil(MemorySegment structPtr) {
        MemorySegment depthStencil = WGPURenderPipelineDescriptor.depthStencil(structPtr);
        return depthStencil.equals(MemorySegment.NULL) ? null
                : StructTools.placeSegment(
                        WGPUDepthStencilState.reinterpret(depthStencil, 1, arena, ignored -> {
                        }),
                        DepthStencilState.class);
    }

    @Override
    public MultisampleState multisample(MemorySegment structPtr) {
        return StructTools.placeSegment(WGPURenderPipelineDescriptor.multisample(structPtr), MultisampleState.class);
    }

    @Override
    public FragmentState fragment(MemorySegment structPtr) {
        MemorySegment fragment = WGPURenderPipelineDescriptor.fragment(structPtr);
        return fragment.equals(MemorySegment.NULL) ? null
                : StructTools.placeSegment(WGPUFragmentState.reinterpret(fragment, 1, arena, ignored -> {
                }),
                        FragmentState.class);
    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        WGPURenderPipelineDescriptor.label(structPtr, StringViewMapper.map(label, arena));
    }

    @Override
    public void layout(MemorySegment structPtr, PipelineLayout layout) {
        WGPURenderPipelineDescriptor.layout(structPtr,
                layout == null ? MemorySegment.NULL : ((PipelineLayoutImpl) layout).ptr());
    }

    @Override
    public void vertex(MemorySegment structPtr, VertexState vertex) {
        WGPURenderPipelineDescriptor.vertex(structPtr, StructTools.fetchSegment(vertex));
    }

    @Override
    public void primitive(MemorySegment structPtr, PrimitiveState primitive) {
        WGPURenderPipelineDescriptor.primitive(structPtr, StructTools.fetchSegment(primitive));
    }

    @Override
    public void depthStencil(MemorySegment structPtr, DepthStencilState depthStencil) {
        WGPURenderPipelineDescriptor.depthStencil(structPtr,
                depthStencil == null ? MemorySegment.NULL : StructTools.fetchSegment(depthStencil));
    }

    @Override
    public void multisample(MemorySegment structPtr, MultisampleState multisample) {
        WGPURenderPipelineDescriptor.multisample(structPtr, StructTools.fetchSegment(multisample));
    }

    @Override
    public void fragment(MemorySegment structPtr, FragmentState fragment) {
        WGPURenderPipelineDescriptor.fragment(structPtr,
                fragment == null ? MemorySegment.NULL : StructTools.fetchSegment(fragment));
    }

    @Override
    public Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        throw new UnsupportedOperationException("getChainedStruct is not implemented for RenderPipelineDescriptor");
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addChainedStruct'");
    }

}
