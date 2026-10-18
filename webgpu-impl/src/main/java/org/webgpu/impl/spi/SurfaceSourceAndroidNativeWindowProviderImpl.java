package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceSourceAndroidNativeWindowProvider;
import org.webgpu.panama.WGPUSurfaceSourceAndroidNativeWindow;

/**
 * SurfaceSourceAndroidNativeWindowProviderImpl
 */
public class SurfaceSourceAndroidNativeWindowProviderImpl implements SurfaceSourceAndroidNativeWindowProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceSourceAndroidNativeWindow.allocate(arena);
    }

    @Override
    public MemorySegment window(MemorySegment structPtr) {
        return WGPUSurfaceSourceAndroidNativeWindow.window(structPtr);
    }

    @Override
    public void window(MemorySegment structPtr, MemorySegment window) {
        WGPUSurfaceSourceAndroidNativeWindow.window(structPtr, window);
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
