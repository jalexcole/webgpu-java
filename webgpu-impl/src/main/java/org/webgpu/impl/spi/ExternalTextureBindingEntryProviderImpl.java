package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.ExternalTexture;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.ExternalTextureBindingEntryProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUExternalTextureBindingEntry;

/**
 * ExternalTextureBindingEntryProviderImpl
 */
public class ExternalTextureBindingEntryProviderImpl implements ExternalTextureBindingEntryProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUExternalTextureBindingEntry.allocate(arena);
    }

    @Override
    public ExternalTexture externalTexture(MemorySegment structPtr) {
        MemorySegment texture = WGPUExternalTextureBindingEntry.externalTexture(structPtr);
        return texture.equals(MemorySegment.NULL) ? null : new org.webgpu.impl.ExternalTextureImpl(texture);
    }

    @Override
    public void externalTexture(MemorySegment structPtr, ExternalTexture externalTexture) {
        WGPUExternalTextureBindingEntry.externalTexture(structPtr,
                externalTexture == null ? MemorySegment.NULL : ((org.webgpu.impl.ExternalTextureImpl) externalTexture).ptr());
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for ExternalTextureBindingEntry");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUChainedStruct.next(WGPUExternalTextureBindingEntry.chain(structPtr)));
    }

}
