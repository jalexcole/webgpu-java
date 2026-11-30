package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.ExternalTextureBindingLayoutProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUExternalTextureBindingLayout;

/**
 * ExternalTextureBindingLayoutProviderImpl
 */
public class ExternalTextureBindingLayoutProviderImpl implements ExternalTextureBindingLayoutProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUExternalTextureBindingLayout.allocate(arena);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for ExternalTextureBindingLayout");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUChainedStruct.next(WGPUExternalTextureBindingLayout.chain(structPtr)));
    }

}
