package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.VertexFormat;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.VertexAttributeProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUVertexAttribute;

/**
 * VertexAttributeProviderImpl
 */
public class VertexAttributeProviderImpl implements VertexAttributeProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUVertexAttribute.allocate(arena);
    }

    @Override
    public VertexFormat format(MemorySegment structPtr) {
        return VertexFormat.values()[WGPUVertexAttribute.format(structPtr)];
    }

    @Override
    public long offset(MemorySegment structPtr) {
        return WGPUVertexAttribute.offset(structPtr);
    }

    @Override
    public int shaderLocation(MemorySegment structPtr) {
        return WGPUVertexAttribute.shaderLocation(structPtr);
    }

    @Override
    public void format(MemorySegment structPtr, VertexFormat format) {
        WGPUVertexAttribute.format(structPtr, format.value());
    }

    @Override
    public void offset(MemorySegment structPtr, long offset) {
        WGPUVertexAttribute.offset(structPtr, offset);
    }

    @Override
    public void shaderLocation(MemorySegment structPtr, int shaderLocation) {
        WGPUVertexAttribute.shaderLocation(structPtr, shaderLocation);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        final MemorySegment extensionPtr = StructTools.fetchSegment(chainedStruct.struct());
        WGPUChainedStruct.sType(extensionPtr, chainedStruct.sType().value());
        WGPUChainedStruct.next(extensionPtr, WGPUVertexAttribute.nextInChain(structPtr));
        WGPUVertexAttribute.nextInChain(structPtr, extensionPtr);
    }

    @Override
    public Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUVertexAttribute.nextInChain(structPtr));
    }

}
