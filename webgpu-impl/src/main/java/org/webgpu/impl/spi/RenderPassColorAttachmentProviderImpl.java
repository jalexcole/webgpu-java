package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Color;
import org.webgpu.api.Extensionable;
import org.webgpu.api.LoadOp;
import org.webgpu.api.StoreOp;
import org.webgpu.api.TextureView;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RenderPassColorAttachmentProvider;
import org.webgpu.impl.TextureViewImpl;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPURenderPassColorAttachment;

/**
 * RenderPassColorAttachmentProviderImpl
 */
public class RenderPassColorAttachmentProviderImpl implements RenderPassColorAttachmentProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        MemorySegment structPtr = WGPURenderPassColorAttachment.allocate(arena);
        WGPURenderPassColorAttachment.depthSlice(structPtr, -1);
        return structPtr;
    }

    @Override
    public TextureViewImpl view(MemorySegment structPtr) {
        final var textureViewPtr = WGPURenderPassColorAttachment.view(structPtr);
        return new TextureViewImpl(textureViewPtr);
    }

    @Override
    public int depthSlice(MemorySegment structPtr) {
        return WGPURenderPassColorAttachment.depthSlice(structPtr);
    }

    @Override
    public TextureViewImpl resolveTarget(MemorySegment structPtr) {
        final var textureViewPtr = WGPURenderPassColorAttachment.resolveTarget(structPtr);
        return new TextureViewImpl(textureViewPtr);
    }

    @Override
    public LoadOp loadOp(MemorySegment structPtr) {
        int loadOpValue = WGPURenderPassColorAttachment.loadOp(structPtr);
        return LoadOp.values()[loadOpValue];
    }

    @Override
    public StoreOp storeOp(MemorySegment structPtr) {
        int loadOpValue = WGPURenderPassColorAttachment.storeOp(structPtr);
        return StoreOp.values()[loadOpValue];
    }

    @Override
    public Color clearValue(MemorySegment structPtr) {
        var colorPtr = WGPURenderPassColorAttachment.clearValue(structPtr);
        return StructTools.placeSegment(colorPtr, Color.class);
    }

    @Override
    public void view(MemorySegment structPtr, TextureView view) {
        TextureViewImpl textureViewImpl = (TextureViewImpl) view;
        MemorySegment textureViewPtr = textureViewImpl.ptr();
        WGPURenderPassColorAttachment.view(structPtr, textureViewPtr);

    }

    @Override
    public void depthSlice(MemorySegment structPtr, int depthSlice) {
        WGPURenderPassColorAttachment.depthSlice(structPtr, depthSlice);
    }

    @Override
    public void resolveTarget(MemorySegment structPtr, TextureView resolveTarget) {
        MemorySegment resolveTargetPtr = ((TextureViewImpl) resolveTarget).ptr();
        WGPURenderPassColorAttachment.resolveTarget(structPtr, resolveTargetPtr);
    }

    @Override
    public void loadOp(MemorySegment structPtr, LoadOp loadOp) {
        WGPURenderPassColorAttachment.loadOp(structPtr, loadOp.value());
    }

    @Override
    public void storeOp(MemorySegment structPtr, StoreOp storeOp) {
        WGPURenderPassColorAttachment.storeOp(structPtr, storeOp.value());
    }

    @Override
    public void clearValue(MemorySegment structPtr, Color clearValue) {
        var colorPtr = StructTools.fetchSegment(clearValue);
        WGPURenderPassColorAttachment.clearValue(structPtr, colorPtr);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for RenderPassColorAttachment");
    }

    @Override
    public Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPURenderPassColorAttachment.nextInChain(structPtr));
    }

}
