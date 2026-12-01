package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RequestAdapterWebXROptionsProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPURequestAdapterWebXROptions;
import org.webgpu.panama.webgpu_h;

/**
 * RequestAdapterWebXROptionsProviderImpl
 */
public class RequestAdapterWebXROptionsProviderImpl implements RequestAdapterWebXROptionsProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPURequestAdapterWebXROptions.allocate(arena);
    }

    @Override
    public boolean xrCompatible(MemorySegment structPtr) {
        return WGPURequestAdapterWebXROptions.xrCompatible(structPtr) != 0;
    }

    @Override
    public void xrCompatible(MemorySegment structPtr, boolean xrCompatible) {
        WGPURequestAdapterWebXROptions.xrCompatible(structPtr, xrCompatible ? webgpu_h.WGPU_TRUE() : 0);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for RequestAdapterWebXROptions");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUChainedStruct.next(WGPURequestAdapterWebXROptions.chain(structPtr)));
    }

}
