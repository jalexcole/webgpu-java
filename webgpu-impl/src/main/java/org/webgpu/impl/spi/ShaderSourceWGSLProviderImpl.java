package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Objects;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.SType;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.ShaderSourceWGSLProvider;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUShaderSourceWGSL;
import org.webgpu.panama.webgpu_h;

public class ShaderSourceWGSLProviderImpl implements ShaderSourceWGSLProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        final MemorySegment structPtr = WGPUShaderSourceWGSL.allocate(arena);
        WGPUChainedStruct.sType(WGPUShaderSourceWGSL.chain(structPtr), webgpu_h.WGPUSType_ShaderSourceWGSL());
        WGPUShaderSourceWGSL.code(structPtr, StringViewMapper.map("", arena));
        return structPtr;
    }

    @Override
    public String code(MemorySegment structPtr) {
        return StringViewMapper.map(WGPUShaderSourceWGSL.code(structPtr));
    }

    @Override
    public void code(MemorySegment structPtr, String code) {
        final MemorySegment codeSegment = StringViewMapper.map(code, arena);
        WGPUShaderSourceWGSL.code(structPtr, codeSegment);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
                SType sType = chainedStruct.sType();
        Extensionable extensionable = chainedStruct.struct();

        var chainedStructPtr = WGPUChainedStruct.allocate(arena);

        WGPUChainedStruct.sType(chainedStructPtr, sType.value());
        WGPUChainedStruct.next(chainedStructPtr, Objects.requireNonNullElse(StructTools.fetchSegment((WGPUStruct) extensionable), MemorySegment.NULL));
        
        WGPUShaderSourceWGSL.chain(structPtr, chainedStructPtr);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> Optional<ChainedStruct<T>> getChainedStruct(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getChainedStruct'");
    }

}
