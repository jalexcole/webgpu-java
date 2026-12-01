package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.LoadOp;
import org.webgpu.api.StoreOp;
import org.webgpu.api.TextureView;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RenderPassDepthStencilAttachmentProvider;
import org.webgpu.impl.TextureViewImpl;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.panama.WGPURenderPassDepthStencilAttachment;

/**
 * RenderPassDepthStencilAttachmentProviderImpl
 */
public class RenderPassDepthStencilAttachmentProviderImpl implements RenderPassDepthStencilAttachmentProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPURenderPassDepthStencilAttachment.allocate(arena);
    }

    @Override
    public TextureView view(MemorySegment structPtr) {
        return new TextureViewImpl(WGPURenderPassDepthStencilAttachment.view(structPtr));
    }

    @Override
    public LoadOp depthLoadOp(MemorySegment structPtr) {
        return LoadOp.values()[WGPURenderPassDepthStencilAttachment.depthLoadOp(structPtr)];
    }

    @Override
    public StoreOp depthStoreOp(MemorySegment structPtr) {
        return StoreOp.values()[WGPURenderPassDepthStencilAttachment.depthStoreOp(structPtr)];
    }

    @Override
    public float depthClearValue(MemorySegment structPtr) {
        return WGPURenderPassDepthStencilAttachment.depthClearValue(structPtr);
    }

    @Override
    public boolean depthReadOnly(MemorySegment structPtr) {
        return WGPURenderPassDepthStencilAttachment.depthReadOnly(structPtr) != 0;
    }

    @Override
    public LoadOp stencilLoadOp(MemorySegment structPtr) {
        return LoadOp.values()[WGPURenderPassDepthStencilAttachment.stencilLoadOp(structPtr)];
    }

    @Override
    public StoreOp stencilStoreOp(MemorySegment structPtr) {
        return StoreOp.values()[WGPURenderPassDepthStencilAttachment.stencilStoreOp(structPtr)];
    }

    @Override
    public int stencilClearValue(MemorySegment structPtr) {
        return WGPURenderPassDepthStencilAttachment.stencilClearValue(structPtr);
    }

    @Override
    public boolean stencilReadOnly(MemorySegment structPtr) {
        return WGPURenderPassDepthStencilAttachment.stencilReadOnly(structPtr) != 0;
    }

    @Override
    public void view(MemorySegment structPtr, TextureView view) {
        WGPURenderPassDepthStencilAttachment.view(structPtr, ((TextureViewImpl) view).ptr());
    }

    @Override
    public void depthLoadOp(MemorySegment structPtr, LoadOp depthLoadOp) {
        WGPURenderPassDepthStencilAttachment.depthLoadOp(structPtr, depthLoadOp.value());
    }

    @Override
    public void depthStoreOp(MemorySegment structPtr, StoreOp depthStoreOp) {
        WGPURenderPassDepthStencilAttachment.depthStoreOp(structPtr, depthStoreOp.value());
    }

    @Override
    public void depthClearValue(MemorySegment structPtr, float depthClearValue) {
        WGPURenderPassDepthStencilAttachment.depthClearValue(structPtr, depthClearValue);
    }

    @Override
    public void depthReadOnly(MemorySegment structPtr, boolean depthReadOnly) {
        WGPURenderPassDepthStencilAttachment.depthReadOnly(structPtr, depthReadOnly ? 1 : 0);
    }

    @Override
    public void stencilLoadOp(MemorySegment structPtr, LoadOp stencilLoadOp) {
        WGPURenderPassDepthStencilAttachment.stencilLoadOp(structPtr, stencilLoadOp.value());
    }

    @Override
    public void stencilStoreOp(MemorySegment structPtr, StoreOp stencilStoreOp) {
        WGPURenderPassDepthStencilAttachment.stencilStoreOp(structPtr, stencilStoreOp.value());
    }

    @Override
    public void stencilClearValue(MemorySegment structPtr, int stencilClearValue) {
        WGPURenderPassDepthStencilAttachment.stencilClearValue(structPtr, stencilClearValue);
    }

    @Override
    public void stencilReadOnly(MemorySegment structPtr, boolean stencilReadOnly) {
        WGPURenderPassDepthStencilAttachment.stencilReadOnly(structPtr, stencilReadOnly ? 1 : 0);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for RenderPassDepthStencilAttachment");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPURenderPassDepthStencilAttachment.nextInChain(structPtr));
    }

}
