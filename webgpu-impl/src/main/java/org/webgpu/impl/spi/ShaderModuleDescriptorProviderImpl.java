package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Objects;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.SType;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.ShaderModuleDescriptorProvider;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUShaderModuleDescriptor;

/**
 * ShaderModuleDescriptorProviderImpl
 */
public class ShaderModuleDescriptorProviderImpl implements ShaderModuleDescriptorProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUShaderModuleDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        final MemorySegment labelSegment = WGPUShaderModuleDescriptor.label(structPtr);
        return StringViewMapper.map(labelSegment);

    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        final MemorySegment labelSegment = StringViewMapper.map(label, arena);
        WGPUShaderModuleDescriptor.label(structPtr, labelSegment);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        SType sType = chainedStruct.sType();
        Extensionable extensionable = chainedStruct.struct();

        var chainedStructPtr = WGPUChainedStruct.allocate(arena);

        WGPUChainedStruct.sType(chainedStructPtr, sType.value());
        WGPUChainedStruct.next(chainedStructPtr, Objects.requireNonNullElse(StructTools.fetchSegment((WGPUStruct) extensionable), MemorySegment.NULL));

        WGPUShaderModuleDescriptor.nextInChain(structPtr, chainedStructPtr);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> Optional<ChainedStruct<T>> getChainedStruct(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getChainedStruct'");
    }

}
