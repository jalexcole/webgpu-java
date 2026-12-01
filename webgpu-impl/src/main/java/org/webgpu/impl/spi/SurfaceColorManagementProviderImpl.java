package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.PredefinedColorSpace;
import org.webgpu.api.ToneMappingMode;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceColorManagementProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUSurfaceColorManagement;

/**
 * SurfaceColorManagementProviderImpl
 */
public class SurfaceColorManagementProviderImpl implements SurfaceColorManagementProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceColorManagement.allocate(arena);
    }

    @Override
    public PredefinedColorSpace colorSpace(MemorySegment structPtr) {
        return PredefinedColorSpace.values()[WGPUSurfaceColorManagement.colorSpace(structPtr)];
    }

    @Override
    public ToneMappingMode toneMappingMode(MemorySegment structPtr) {
        return ToneMappingMode.values()[WGPUSurfaceColorManagement.toneMappingMode(structPtr)];
    }

    @Override
    public void colorSpace(MemorySegment structPtr, PredefinedColorSpace colorSpace) {
        WGPUSurfaceColorManagement.colorSpace(structPtr, colorSpace.value());
    }

    @Override
    public void toneMappingMode(MemorySegment structPtr, ToneMappingMode toneMappingMode) {
        WGPUSurfaceColorManagement.toneMappingMode(structPtr, toneMappingMode.value());
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for SurfaceColorManagement");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUChainedStruct.next(WGPUSurfaceColorManagement.chain(structPtr)));
    }

}
