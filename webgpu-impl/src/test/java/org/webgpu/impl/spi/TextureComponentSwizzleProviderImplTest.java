package org.webgpu.impl.spi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.junit.jupiter.api.Test;
import org.webgpu.api.ComponentSwizzle;
import org.webgpu.panama.WGPUTextureComponentSwizzle;

class TextureComponentSwizzleProviderImplTest {

    @Test
    void initializerAllocatesTextureComponentSwizzle() {
        var provider = new TextureComponentSwizzleProviderImpl();

        assertEquals(WGPUTextureComponentSwizzle.sizeof(), provider.initializer().byteSize());
    }

    @Test
    void mapsAllComponentSwizzleFields() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment struct = WGPUTextureComponentSwizzle.allocate(arena);
            var provider = new TextureComponentSwizzleProviderImpl();

            provider.r(struct, ComponentSwizzle.ZERO);
            provider.g(struct, ComponentSwizzle.ONE);
            provider.b(struct, ComponentSwizzle.R);
            provider.a(struct, ComponentSwizzle.A);

            assertEquals(ComponentSwizzle.ZERO, provider.r(struct));
            assertEquals(ComponentSwizzle.ONE, provider.g(struct));
            assertEquals(ComponentSwizzle.R, provider.b(struct));
            assertEquals(ComponentSwizzle.A, provider.a(struct));
            assertEquals(ComponentSwizzle.ZERO.value(), WGPUTextureComponentSwizzle.r(struct));
            assertEquals(ComponentSwizzle.ONE.value(), WGPUTextureComponentSwizzle.g(struct));
            assertEquals(ComponentSwizzle.R.value(), WGPUTextureComponentSwizzle.b(struct));
            assertEquals(ComponentSwizzle.A.value(), WGPUTextureComponentSwizzle.a(struct));
        }
    }
}
