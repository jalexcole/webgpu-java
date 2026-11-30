package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.webgpu.api.Future;
import org.webgpu.api.spi.FutureProvider;
import org.webgpu.panama.WGPUFuture;
import org.webgpu.panama.WGPUFuture;

/**
 * FutureProviderImpl
 */
public class FutureProviderImpl implements FutureProvider {

    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUFuture.allocate(arena);
    }

    @Override
    public long id(MemorySegment structPtr) {
        return WGPUFuture.id(structPtr);
    }

    @Override
    public void id(MemorySegment structPtr, long id) {
        WGPUFuture.id(structPtr, id);
    }

    
}
