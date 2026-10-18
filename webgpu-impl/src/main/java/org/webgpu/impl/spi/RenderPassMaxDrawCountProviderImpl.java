package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RenderPassMaxDrawCountProvider;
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'maxDrawCount'");
    }

    @Override
    public void maxDrawCount(MemorySegment structPtr, long maxDrawCount) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'maxDrawCount'");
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
