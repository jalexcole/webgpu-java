package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceSourceWindowsHWNDProvider;
import org.webgpu.panama.WGPUSurfaceSourceWindowsHWND;

/**
 * SurfaceSourceWindowsHWNDProviderImpl
 */
public class SurfaceSourceWindowsHWNDProviderImpl implements SurfaceSourceWindowsHWNDProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceSourceWindowsHWND.allocate(arena);
    }

    @Override
    public MemorySegment hinstance(MemorySegment structPtr) {
        return WGPUSurfaceSourceWindowsHWND.hinstance(structPtr);
    }

    @Override
    public MemorySegment hwnd(MemorySegment structPtr) {
        return WGPUSurfaceSourceWindowsHWND.hwnd(structPtr);
    }

    @Override
    public void hinstance(MemorySegment structPtr, MemorySegment hinstance) {
        WGPUSurfaceSourceWindowsHWND.hinstance(structPtr, hinstance);
    }

    @Override
    public void hwnd(MemorySegment structPtr, MemorySegment hwnd) {
        WGPUSurfaceSourceWindowsHWND.hwnd(structPtr, hwnd);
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
