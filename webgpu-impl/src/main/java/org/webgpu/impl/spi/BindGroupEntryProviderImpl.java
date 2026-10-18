package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.jspecify.annotations.NullMarked;
import org.webgpu.api.Buffer;
import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.Sampler;
import org.webgpu.api.TextureView;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.BindGroupEntryProvider;
import org.webgpu.panama.WGPUBindGroupEntry;

import org.webgpu.impl.BufferImpl;
import org.webgpu.impl.TextureViewImpl;

@NullMarked
public class BindGroupEntryProviderImpl implements BindGroupEntryProvider {

    private final Arena arena = Arena.ofAuto();

    @Override
    public int binding(MemorySegment structPtr) {
        return WGPUBindGroupEntry.binding(structPtr);
    }

    @Override
    public void binding(MemorySegment structPtr, int binding) {
        WGPUBindGroupEntry.binding(structPtr, binding);
    }

    @Override
    public Buffer buffer(MemorySegment structPtr) {
        var bufferPtr = WGPUBindGroupEntry.buffer(structPtr);
        return new BufferImpl(bufferPtr);
    }

    @Override
    public void buffer(MemorySegment structPtr, Buffer buffer) {
        WGPUBindGroupEntry.buffer(structPtr, ((BufferImpl) buffer).ptr());
    }

    @Override
    public MemorySegment initializer() {
        return WGPUBindGroupEntry.allocate(arena);
    }

    @Override
    public long offset(MemorySegment structPtr) {
        return WGPUBindGroupEntry.offset(structPtr);
    }

    @Override
    public void offset(MemorySegment structPtr, long offset) {
        WGPUBindGroupEntry.offset(structPtr, offset);
    }

    @Override
    public Sampler sampler(MemorySegment structPtr) {
        return new org.webgpu.impl.SamplerImpl(WGPUBindGroupEntry.sampler(structPtr));
    }

    @Override
    public void sampler(MemorySegment structPtr, Sampler sampler) {
        WGPUBindGroupEntry.sampler(structPtr, ((org.webgpu.impl.SamplerImpl) sampler).ptr());
    }

    @Override
    public long size(MemorySegment structPtr) {
        return WGPUBindGroupEntry.size(structPtr);
    }

    @Override
    public void size(MemorySegment structPtr, long size) {
        WGPUBindGroupEntry.size(structPtr, size);
    }

    @Override
    public TextureView textureView(MemorySegment structPtr) {
        return new org.webgpu.impl.TextureViewImpl(WGPUBindGroupEntry.textureView(structPtr));
    }
    // This class is intentionally left empty as a placeholder for future
    // implementation.

    @Override
    public void textureView(MemorySegment structPtr, TextureView textureView) {
        WGPUBindGroupEntry.textureView(structPtr, ((TextureViewImpl) textureView).ptr());
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addChainedStruct'");
    }

    @Override
    public <T extends Extensionable & WGPUStruct> Optional<ChainedStruct<T>> getChainedStruct(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getChainedStruct'");
    }

}