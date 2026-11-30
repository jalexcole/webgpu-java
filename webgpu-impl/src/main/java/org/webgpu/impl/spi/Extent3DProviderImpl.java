package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.webgpu.api.spi.Extent3DProvider;
import org.webgpu.panama.WGPUExtent3D;

/**
 * Extent3DProviderImpl
 */
public class Extent3DProviderImpl implements Extent3DProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUExtent3D.allocate(arena);
    }

    @Override
    public int width(MemorySegment structPtr) {
        return WGPUExtent3D.width(structPtr);
    }

    @Override
    public int height(MemorySegment structPtr) {
        return WGPUExtent3D.height(structPtr);
    }

    @Override
    public int depthOrArrayLayers(MemorySegment structPtr) {
        return WGPUExtent3D.depthOrArrayLayers(structPtr);
    }

    @Override
    public void width(MemorySegment structPtr, int width) {
        WGPUExtent3D.width(structPtr, width);
    }

    @Override
    public void height(MemorySegment structPtr, int height) {
        WGPUExtent3D.height(structPtr, height);
    }

    @Override
    public void depthOrArrayLayers(MemorySegment structPtr, int depthOrArrayLayers) {
        WGPUExtent3D.depthOrArrayLayers(structPtr, depthOrArrayLayers);
    }

}
