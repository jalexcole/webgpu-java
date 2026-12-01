package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.BackendType;
import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.FeatureLevel;
import org.webgpu.api.PowerPreference;
import org.webgpu.api.Surface;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RequestAdapterOptionsProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPURequestAdapterOptions;

/**
 * RequestAdapterOptionsProviderImpl
 */
public class RequestAdapterOptionsProviderImpl implements RequestAdapterOptionsProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPURequestAdapterOptions.allocate(arena);
    }

    @Override
    public FeatureLevel featureLevel(MemorySegment structPtr) {
        return FeatureLevel.values()[WGPURequestAdapterOptions.featureLevel(structPtr)];
    }

    @Override
    public PowerPreference powerPreference(MemorySegment structPtr) {
        return PowerPreference.values()[WGPURequestAdapterOptions.powerPreference(structPtr)];
    }

    @Override
    public boolean forceFallbackAdapter(MemorySegment structPtr) {
        return WGPURequestAdapterOptions.forceFallbackAdapter(structPtr) != 0;
    }

    @Override
    public BackendType backendType(MemorySegment structPtr) {
        return BackendType.values()[WGPURequestAdapterOptions.backendType(structPtr)];
    }

    @Override
    public Surface compatibleSurface(MemorySegment structPtr) {
        MemorySegment surface = WGPURequestAdapterOptions.compatibleSurface(structPtr);
        return surface.equals(MemorySegment.NULL) ? null : new org.webgpu.impl.SurfaceImpl(surface);
    }

    @Override
    public void featureLevel(MemorySegment structPtr, FeatureLevel featureLevel) {
        WGPURequestAdapterOptions.featureLevel(structPtr, featureLevel.value());
    }

    @Override
    public void powerPreference(MemorySegment structPtr, PowerPreference powerPreference) {
        WGPURequestAdapterOptions.powerPreference(structPtr, powerPreference.value());
    }

    @Override
    public void forceFallbackAdapter(MemorySegment structPtr, boolean forceFallbackAdapter) {
        WGPURequestAdapterOptions.forceFallbackAdapter(structPtr, forceFallbackAdapter ? 1 : 0);
    }

    @Override
    public void backendType(MemorySegment structPtr, BackendType backendType) {
        WGPURequestAdapterOptions.backendType(structPtr, backendType.value());
    }

    @Override
    public void compatibleSurface(MemorySegment structPtr, Surface compatibleSurface) {
        WGPURequestAdapterOptions.compatibleSurface(structPtr,
                compatibleSurface == null ? MemorySegment.NULL : ((org.webgpu.impl.SurfaceImpl) compatibleSurface).ptr());
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for RequestAdapterOptions");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPURequestAdapterOptions.nextInChain(structPtr));
    }

}
