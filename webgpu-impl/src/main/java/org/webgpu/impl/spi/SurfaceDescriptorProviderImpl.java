package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceDescriptorProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.panama.WGPUSurfaceDescriptor;

/**
 * SurfaceDescriptorProviderImpl
 */
public class SurfaceDescriptorProviderImpl implements SurfaceDescriptorProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        return StringViewMapper.map(WGPUSurfaceDescriptor.label(structPtr));
    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        final MemorySegment labelSegment = StringViewMapper.map(label, arena);
        WGPUSurfaceDescriptor.label(structPtr, labelSegment);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for SurfaceDescriptor");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUSurfaceDescriptor.nextInChain(structPtr));
    }

}
