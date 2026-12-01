package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.webgpu.api.Future;
import org.webgpu.api.spi.FutureWaitInfoProvider;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUFutureWaitInfo;

/**
 * FutureWaitInfoProviderImpl
 */
public class FutureWaitInfoProviderImpl implements FutureWaitInfoProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUFutureWaitInfo.allocate(arena);
    }

    @Override
    public Future future(MemorySegment structPtr) {
        return StructTools.placeSegment(WGPUFutureWaitInfo.future(structPtr), Future.class);
    }

    @Override
    public boolean completed(MemorySegment structPtr) {
        return WGPUFutureWaitInfo.completed(structPtr) != 0;
    }

    @Override
    public void future(MemorySegment structPtr, Future future) {
        WGPUFutureWaitInfo.future(structPtr, StructTools.fetchSegment(future));
    }

    @Override
    public void completed(MemorySegment structPtr, boolean completed) {
        WGPUFutureWaitInfo.completed(structPtr, completed ? 1 : 0);
    }

}
