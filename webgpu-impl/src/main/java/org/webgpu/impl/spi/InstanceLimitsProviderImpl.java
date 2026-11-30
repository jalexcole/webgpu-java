package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.InstanceLimitsProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPUInstanceLimits;

/**
 * InstanceLimitsProviderImpl
 */
public class InstanceLimitsProviderImpl implements InstanceLimitsProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUInstanceLimits.allocate(arena);
    }

    @Override
    public long timedWaitAnyMaxCount(MemorySegment structPtr) {
        return WGPUInstanceLimits.timedWaitAnyMaxCount(structPtr);
    }

    @Override
    public void timedWaitAnyMaxCount(MemorySegment structPtr, long timedWaitAnyMaxCount) {
        WGPUInstanceLimits.timedWaitAnyMaxCount(structPtr, timedWaitAnyMaxCount);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for InstanceLimits");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUInstanceLimits.nextInChain(structPtr));
    }

}
