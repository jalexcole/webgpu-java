package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RenderPassMaxDrawCountProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPURenderPassMaxDrawCount;

/**
 * RenderPassMaxDrawCountProviderImpl
 */
public class RenderPassMaxDrawCountProviderImpl implements RenderPassMaxDrawCountProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPURenderPassMaxDrawCount.allocate(arena);
    }

    @Override
    public long maxDrawCount(MemorySegment structPtr) {
        return WGPURenderPassMaxDrawCount.maxDrawCount(structPtr);
    }

    @Override
    public void maxDrawCount(MemorySegment structPtr, long maxDrawCount) {
        WGPURenderPassMaxDrawCount.maxDrawCount(structPtr, maxDrawCount);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for RenderPassMaxDrawCount");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUChainedStruct.next(WGPURenderPassMaxDrawCount.chain(structPtr)));
    }

}
