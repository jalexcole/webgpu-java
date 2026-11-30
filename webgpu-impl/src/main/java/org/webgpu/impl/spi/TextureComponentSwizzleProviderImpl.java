package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.webgpu.api.ComponentSwizzle;
import org.webgpu.api.spi.TextureComponentSwizzleProvider;
import org.webgpu.panama.WGPUTextureComponentSwizzle;

/**
 * TextureComponentSwizzleProviderImpl
 */
public class TextureComponentSwizzleProviderImpl implements TextureComponentSwizzleProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUTextureComponentSwizzle.allocate(arena);
    }

    @Override
    public ComponentSwizzle r(MemorySegment structPtr) {
        return ComponentSwizzle.values()[WGPUTextureComponentSwizzle.r(structPtr)];
    }

    @Override
    public ComponentSwizzle g(MemorySegment structPtr) {
        return ComponentSwizzle.values()[WGPUTextureComponentSwizzle.g(structPtr)];
    }

    @Override
    public ComponentSwizzle b(MemorySegment structPtr) {
        return ComponentSwizzle.values()[WGPUTextureComponentSwizzle.b(structPtr)];
    }

    @Override
    public ComponentSwizzle a(MemorySegment structPtr) {
        return ComponentSwizzle.values()[WGPUTextureComponentSwizzle.a(structPtr)];
    }

    @Override
    public void r(MemorySegment structPtr, ComponentSwizzle r) {
        WGPUTextureComponentSwizzle.r(structPtr, r.value());
    }

    @Override
    public void g(MemorySegment structPtr, ComponentSwizzle g) {
        WGPUTextureComponentSwizzle.g(structPtr, g.value());
    }

    @Override
    public void b(MemorySegment structPtr, ComponentSwizzle b) {
        WGPUTextureComponentSwizzle.b(structPtr, b.value());
    }

    @Override
    public void a(MemorySegment structPtr, ComponentSwizzle a) {
        WGPUTextureComponentSwizzle.a(structPtr, a.value());
    }

}
