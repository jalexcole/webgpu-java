package org.webgpu.sdl;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.webgpu.api.Instance;
import org.webgpu.api.InstanceDescriptor;
import org.webgpu.api.Surface;
import org.webgpu.api.SurfaceSourceMetalLayer;
import org.webgpu.api.WGPU;
import org.webgpu.api.exceptions.WGPUException;
import org.webgpu.sdl.panama.SDL_h;

public class WindowTester {
    

    public static void main(String[] args) {
        InstanceDescriptor instanceDescriptor = new InstanceDescriptor();;
        Instance instance = WGPU.createInstance(new InstanceDescriptor());
        boolean result = SDL_h.SDL_Init(SDL_h.SDL_INIT_VIDEO());

        SurfaceSourceMetalLayer surfaceSourceMetalLayer = new SurfaceSourceMetalLayer();


        final MemorySegment title = Arena.ofAuto().allocateFrom("Learn WebGPU");
        final var window = SDL_h.SDL_CreateWindow(title, 640, 480, 0);
    }

    public static Surface getWGPUSdlSurface(Instance instance, MemorySegment window) {
        var props = SDL_h.SDL_GetWindowProperties(window);
        MemorySegment nsWindow = SDL_h.SDL_GetPointerProperty(props, window, MemorySegment.NULL);

        if (nsWindow != MemorySegment.NULL) {
           throw new WGPUException("Failed to get NSWindow from SDL window properties");
        }

        SurfaceSourceMetalLayer surfaceSourceMetalLayer = new SurfaceSourceMetalLayer();
        surfaceSourceMetalLayer.layer(nsWindow);
        return instance.createSurface(surfaceSourceMetalLayer);
        
    }
}
