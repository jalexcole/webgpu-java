package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Objects;
import java.util.Optional;

import org.jspecify.annotations.NullMarked;
import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.SType;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceSourceMetalLayerProvider;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUSurfaceSourceMetalLayer;

/**
 * SurfaceSourceMetalLayerProviderImpl
 */
@NullMarked
public class SurfaceSourceMetalLayerProviderImpl implements SurfaceSourceMetalLayerProvider {

    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceSourceMetalLayer.allocate(arena);
    }

    @Override
    public MemorySegment layer(MemorySegment structPtr) {
        return WGPUSurfaceSourceMetalLayer.layer(structPtr);
    }

    @Override
    public void layer(MemorySegment structPtr, MemorySegment layer) {
        WGPUSurfaceSourceMetalLayer.layer(structPtr, layer);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {

        SType sType = chainedStruct.sType();
        Extensionable extensionable = chainedStruct.struct();

        var chainedStructPtr = WGPUChainedStruct.allocate(arena);

        WGPUChainedStruct.sType(chainedStructPtr, sType.value());
        WGPUChainedStruct.next(chainedStructPtr, Objects.requireNonNullElse(StructTools.fetchSegment((WGPUStruct) extensionable), MemorySegment.NULL));
        
        WGPUSurfaceSourceMetalLayer.chain(structPtr, chainedStructPtr);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> Optional<ChainedStruct<T>> getChainedStruct(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getChainedStruct'");
    }

}
