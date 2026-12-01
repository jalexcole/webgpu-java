package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceSourceXlibWindowProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUSurfaceSourceXlibWindow;

/**
 * SurfaceSourceXlibWindowProviderImpl
 */
public class SurfaceSourceXlibWindowProviderImpl implements SurfaceSourceXlibWindowProvider {
    private Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceSourceXlibWindow.allocate(arena);
    }

    @Override
    public MemorySegment display(MemorySegment structPtr) {
        return WGPUSurfaceSourceXlibWindow.display(structPtr);
    }

    @Override
    public long window(MemorySegment structPtr) {
        return WGPUSurfaceSourceXlibWindow.window(structPtr);
    }

    @Override
    public void display(MemorySegment structPtr, MemorySegment display) {
        WGPUSurfaceSourceXlibWindow.display(structPtr, display);
    }

    @Override
    public void window(MemorySegment structPtr, long window) {
        WGPUSurfaceSourceXlibWindow.window(structPtr, window);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("addChainedStruct is not implemented for SurfaceSourceXlibWindow");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUChainedStruct.next(WGPUSurfaceSourceXlibWindow.chain(structPtr)));
    }

}
