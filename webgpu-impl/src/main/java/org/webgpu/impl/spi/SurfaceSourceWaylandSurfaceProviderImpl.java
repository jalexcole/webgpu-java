package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceSourceWaylandSurfaceProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUSurfaceSourceWaylandSurface;

/**
 * SurfaceSourceWaylandSurfaceProviderImpl
 */
public class SurfaceSourceWaylandSurfaceProviderImpl implements SurfaceSourceWaylandSurfaceProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceSourceWaylandSurface.allocate(arena);
    }

    @Override
    public MemorySegment display(MemorySegment structPtr) {
        return WGPUSurfaceSourceWaylandSurface.display(structPtr);
    }

    @Override
    public MemorySegment surface(MemorySegment structPtr) {
        return WGPUSurfaceSourceWaylandSurface.surface(structPtr);
    }

    @Override
    public void display(MemorySegment structPtr, MemorySegment display) {
        WGPUSurfaceSourceWaylandSurface.display(structPtr, display);
    }

    @Override
    public void surface(MemorySegment structPtr, MemorySegment surface) {
        WGPUSurfaceSourceWaylandSurface.surface(structPtr, surface);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("addChainedStruct is not implemented for SurfaceSourceWaylandSurface");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUChainedStruct.next(WGPUSurfaceSourceWaylandSurface.chain(structPtr)));
    }

}
