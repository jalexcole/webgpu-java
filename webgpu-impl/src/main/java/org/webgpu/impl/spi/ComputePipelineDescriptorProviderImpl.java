package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.ComputeState;
import org.webgpu.api.Extensionable;
import org.webgpu.api.PipelineLayout;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.ComputePipelineDescriptorProvider;
import org.webgpu.panama.WGPUComputePipelineDescriptor;
import org.webgpu.panama.WGPUComputeState;

import org.webgpu.impl.util.StructTools;
import org.webgpu.impl.PipelineLayoutImpl;
import org.webgpu.impl.util.StringViewMapper;

/**
 * ComputePipelineDescriptorProviderImpl
 */
public class ComputePipelineDescriptorProviderImpl implements ComputePipelineDescriptorProvider {

    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUComputePipelineDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        return StringViewMapper.map(WGPUComputePipelineDescriptor.label(structPtr));
    }

    @Override
    public PipelineLayoutImpl layout(MemorySegment structPtr) {
        var ptr = WGPUComputePipelineDescriptor.layout(structPtr);
        return new PipelineLayoutImpl(ptr);
    }

    @Override
    public ComputeState compute(MemorySegment structPtr) {
        var seg = WGPUComputePipelineDescriptor.compute(structPtr);
        return StructTools.placeSegment(seg, ComputeState.class);
    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        WGPUComputePipelineDescriptor.label(structPtr, StringViewMapper.map(label, arena));
    }

    @Override
    public void layout(MemorySegment structPtr, PipelineLayout layout) {
        WGPUComputePipelineDescriptor.layout(structPtr, ((PipelineLayoutImpl) layout).ptr());
    }

    @Override
    public void compute(MemorySegment structPtr, ComputeState compute) {
        var seg = StructTools.fetchSegment(compute);
        WGPUComputePipelineDescriptor.compute(structPtr, seg);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addChainedStruct'");
    }

    @Override
    public <T extends Extensionable & WGPUStruct> Optional<ChainedStruct<T>> getChainedStruct(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getChainedStruct'");
    }

}
