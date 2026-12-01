package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.VertexAttribute;
import org.webgpu.api.VertexStepMode;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.VertexBufferLayoutProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUVertexAttribute;
import org.webgpu.panama.WGPUVertexBufferLayout;

/**
 * VertexBufferLayoutProviderImpl
 */
public class VertexBufferLayoutProviderImpl implements VertexBufferLayoutProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUVertexBufferLayout.allocate(arena);
    }

    @Override
    public VertexStepMode stepMode(MemorySegment structPtr) {
        return VertexStepMode.values()[WGPUVertexBufferLayout.stepMode(structPtr)];
    }

    @Override
    public long arrayStride(MemorySegment structPtr) {
        return WGPUVertexBufferLayout.arrayStride(structPtr);
    }

    @Override
    public VertexAttribute[] attributes(MemorySegment structPtr) {
        final long attributeCount = WGPUVertexBufferLayout.attributeCount(structPtr);
        final MemorySegment attributesPtr = WGPUVertexBufferLayout.attributes(structPtr);
        if (attributeCount == 0) {
            return new VertexAttribute[0];
        }

        final MemorySegment attributes = WGPUVertexAttribute.reinterpret(
                attributesPtr, attributeCount, arena, ignored -> { });
        final VertexAttribute[] result = new VertexAttribute[Math.toIntExact(attributeCount)];
        for (int i = 0; i < result.length; i++) {
            result[i] = StructTools.placeSegment(WGPUVertexAttribute.asSlice(attributes, i), VertexAttribute.class);
        }
        return result;
    }

    @Override
    public void stepMode(MemorySegment structPtr, VertexStepMode stepMode) {
        WGPUVertexBufferLayout.stepMode(structPtr, stepMode.value());
    }

    @Override
    public void arrayStride(MemorySegment structPtr, long arrayStride) {
        WGPUVertexBufferLayout.arrayStride(structPtr, arrayStride);
    }

    @Override
    public void attributes(MemorySegment structPtr, VertexAttribute[] attributes) {
        if (attributes == null || attributes.length == 0) {
            WGPUVertexBufferLayout.attributes(structPtr, MemorySegment.NULL);
            WGPUVertexBufferLayout.attributeCount(structPtr, 0);
            return;
        }

        final MemorySegment attributesPtr = WGPUVertexAttribute.allocateArray(attributes.length, arena);
        for (int i = 0; i < attributes.length; i++) {
            final MemorySegment source = StructTools.fetchSegment(attributes[i]);
            final MemorySegment destination = WGPUVertexAttribute.asSlice(attributesPtr, i);
            MemorySegment.copy(source, 0, destination, 0, WGPUVertexAttribute.layout().byteSize());
        }
        WGPUVertexBufferLayout.attributes(structPtr, attributesPtr);
        WGPUVertexBufferLayout.attributeCount(structPtr, attributes.length);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        final MemorySegment extensionPtr = StructTools.fetchSegment(chainedStruct.struct());
        WGPUChainedStruct.sType(extensionPtr, chainedStruct.sType().value());
        WGPUChainedStruct.next(extensionPtr, WGPUVertexBufferLayout.nextInChain(structPtr));
        WGPUVertexBufferLayout.nextInChain(structPtr, extensionPtr);
    }

    @Override
    public Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUVertexBufferLayout.nextInChain(structPtr));
    }

}
