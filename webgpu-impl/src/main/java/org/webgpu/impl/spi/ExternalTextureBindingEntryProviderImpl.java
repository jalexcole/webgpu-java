package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.ExternalTexture;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.ExternalTextureBindingEntryProvider;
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'externalTexture'");
    }

    @Override
    public void externalTexture(MemorySegment structPtr, ExternalTexture externalTexture) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'externalTexture'");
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
