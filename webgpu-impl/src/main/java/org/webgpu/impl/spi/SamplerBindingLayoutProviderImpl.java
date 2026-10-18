package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.SamplerBindingType;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SamplerBindingLayoutProvider;
import org.webgpu.panama.WGPUSamplerBindingLayout;

/**
 * SamplerBindingLayoutProviderImpl
 */
public class SamplerBindingLayoutProviderImpl implements SamplerBindingLayoutProvider {

    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSamplerBindingLayout.allocate(arena);
    }

    @Override
    public SamplerBindingType type(MemorySegment structPtr) {
        return SamplerBindingType.values()[WGPUSamplerBindingLayout.type(structPtr)];
    }

    @Override
    public void type(MemorySegment structPtr, SamplerBindingType type) {
        WGPUSamplerBindingLayout.type(structPtr, type.value());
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
