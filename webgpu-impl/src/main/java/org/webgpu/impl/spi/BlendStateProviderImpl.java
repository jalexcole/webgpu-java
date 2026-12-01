package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.webgpu.api.BlendComponent;
import org.webgpu.api.spi.BlendStateProvider;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUBlendState;

/**
 * BlendStateProviderImpl
 */
public class BlendStateProviderImpl implements BlendStateProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUBlendState.allocate(arena);
    }

    @Override
    public BlendComponent color(MemorySegment structPtr) {
        return StructTools.placeSegment(WGPUBlendState.color(structPtr), BlendComponent.class);
    }

    @Override
    public BlendComponent alpha(MemorySegment structPtr) {
        return StructTools.placeSegment(WGPUBlendState.alpha(structPtr), BlendComponent.class);
    }

    @Override
    public void color(MemorySegment structPtr, BlendComponent color) {
        WGPUBlendState.color(structPtr, StructTools.fetchSegment(color));
    }

    @Override
    public void alpha(MemorySegment structPtr, BlendComponent alpha) {
        WGPUBlendState.alpha(structPtr, StructTools.fetchSegment(alpha));
    }

}
