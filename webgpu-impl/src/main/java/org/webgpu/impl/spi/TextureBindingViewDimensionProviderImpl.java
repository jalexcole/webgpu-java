package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.TextureViewDimension;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.TextureBindingViewDimensionProvider;
import org.webgpu.panama.WGPUTextureBindingViewDimension;

/**
 * TextureBindingViewDimensionProviderImpl
 */
public class TextureBindingViewDimensionProviderImpl implements TextureBindingViewDimensionProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUTextureBindingViewDimension.allocate(arena);
    }

    @Override
    public TextureViewDimension textureBindingViewDimension(MemorySegment structPtr) {
        final int value = WGPUTextureBindingViewDimension.textureBindingViewDimension(structPtr);
        return TextureViewDimension.values()[value];

    }

    @Override
    public void textureBindingViewDimension(MemorySegment structPtr,
            TextureViewDimension textureBindingViewDimension) {
        WGPUTextureBindingViewDimension.textureBindingViewDimension(structPtr, textureBindingViewDimension.value());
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
