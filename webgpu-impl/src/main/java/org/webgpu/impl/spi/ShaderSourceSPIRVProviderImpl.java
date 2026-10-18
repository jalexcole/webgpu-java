package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Objects;
import java.util.Optional;

import org.webgpu.impl.util.StructTools;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.SType;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.ShaderSourceSPIRVProvider;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUShaderSourceSPIRV;

/**
 * ShaderSourceSPIRVProviderImpl
 */
public class ShaderSourceSPIRVProviderImpl implements ShaderSourceSPIRVProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUShaderSourceSPIRV.allocate(arena);
    }

    @Override
    public int codeSize(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'codeSize'");
    }

    @Override
    public int code(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'code'");
    }

    @Override
    public void codeSize(MemorySegment structPtr, int codeSize) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'codeSize'");
    }

    @Override
    public void code(MemorySegment structPtr, int code) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'code'");
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        SType sType = chainedStruct.sType();
        Extensionable extensionable = chainedStruct.struct();

        var chainedStructPtr = WGPUChainedStruct.allocate(arena);

        WGPUChainedStruct.sType(chainedStructPtr, sType.value());
        WGPUChainedStruct.next(chainedStructPtr, Objects.requireNonNullElse(StructTools.fetchSegment((WGPUStruct) extensionable), MemorySegment.NULL));

        WGPUShaderSourceSPIRV.chain(structPtr, chainedStructPtr);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> Optional<ChainedStruct<T>> getChainedStruct(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getChainedStruct'");
    }

}
