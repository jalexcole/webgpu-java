package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.PassTimestampWrites;
import org.webgpu.api.QuerySet;
import org.webgpu.api.RenderPassColorAttachment;
import org.webgpu.api.RenderPassDepthStencilAttachment;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RenderPassDescriptorProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.panama.WGPUPassTimestampWrites;
import org.webgpu.panama.WGPURenderPassDepthStencilAttachment;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPURenderPassColorAttachment;
import org.webgpu.panama.WGPURenderPassDescriptor;

/**
 * RenderPassDescriptorProviderImpl
 */
public class RenderPassDescriptorProviderImpl implements RenderPassDescriptorProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPURenderPassDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        return StringViewMapper.map(WGPURenderPassDescriptor.label(structPtr));
    }

    @Override
    public RenderPassColorAttachment[] colorAttachments(MemorySegment structPtr) {
        long count = WGPURenderPassDescriptor.colorAttachmentCount(structPtr);
        MemorySegment data = WGPURenderPassDescriptor.colorAttachments(structPtr);
        if (count == 0 || data.equals(MemorySegment.NULL)) return new RenderPassColorAttachment[0];
        data = WGPURenderPassColorAttachment.reinterpret(data, count, arena, ignored -> { });
        RenderPassColorAttachment[] result = new RenderPassColorAttachment[Math.toIntExact(count)];
        for (int i = 0; i < result.length; i++) {
            result[i] = StructTools.placeSegment(
                    WGPURenderPassColorAttachment.asSlice(data, i), RenderPassColorAttachment.class);
        }
        return result;
    }

    @Override
    public RenderPassDepthStencilAttachment depthStencilAttachment(MemorySegment structPtr) {
        MemorySegment data = WGPURenderPassDescriptor.depthStencilAttachment(structPtr);
        if (data.equals(MemorySegment.NULL)) return null;
        data = WGPURenderPassDepthStencilAttachment.reinterpret(data, 1, arena, ignored -> { });
        return StructTools.placeSegment(data, RenderPassDepthStencilAttachment.class);
    }

    @Override
    public QuerySet occlusionQuerySet(MemorySegment structPtr) {
        MemorySegment data = WGPURenderPassDescriptor.occlusionQuerySet(structPtr);
        return data.equals(MemorySegment.NULL) ? null : new org.webgpu.impl.QuerySetImpl(data);
    }

    @Override
    public PassTimestampWrites timestampWrites(MemorySegment structPtr) {
        MemorySegment data = WGPURenderPassDescriptor.timestampWrites(structPtr);
        if (data.equals(MemorySegment.NULL)) return null;
        data = WGPUPassTimestampWrites.reinterpret(data, 1, arena, ignored -> { });
        return StructTools.placeSegment(data, PassTimestampWrites.class);
    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        WGPURenderPassDescriptor.label(structPtr, StringViewMapper.map(label, arena));
    }

    @Override
    public void colorAttachments(MemorySegment structPtr,
            RenderPassColorAttachment[] colorAttachments) {
        if (colorAttachments == null || colorAttachments.length == 0) {
            WGPURenderPassDescriptor.colorAttachments(structPtr, MemorySegment.NULL);
            WGPURenderPassDescriptor.colorAttachmentCount(structPtr, 0);
            return;
        }
        List<MemorySegment> attachments = Arrays.stream(colorAttachments).map(StructTools::fetchSegment).toList();

        MemorySegment arrayPtr = WGPURenderPassColorAttachment.allocateArray(attachments.size(), arena);

        for (int i = 0; i < attachments.size(); i++) {
            MemorySegment src = StructTools.fetchSegment(colorAttachments[i]);
            MemorySegment dest = WGPURenderPassColorAttachment.asSlice(arrayPtr, i);
            MemorySegment.copy(
                    src, 0, dest, 0,
                    WGPURenderPassColorAttachment.layout().byteSize());
        }

        WGPURenderPassDescriptor.colorAttachments(structPtr, arrayPtr);
        WGPURenderPassDescriptor.colorAttachmentCount(structPtr, attachments.size());
    }

    @Override
    public void depthStencilAttachment(MemorySegment structPtr,
            RenderPassDepthStencilAttachment depthStencilAttachment) {
        WGPURenderPassDescriptor.depthStencilAttachment(structPtr,
                depthStencilAttachment == null ? MemorySegment.NULL : StructTools.fetchSegment(depthStencilAttachment));
    }

    @Override
    public void occlusionQuerySet(MemorySegment structPtr, QuerySet occlusionQuerySet) {
        WGPURenderPassDescriptor.occlusionQuerySet(structPtr,
                occlusionQuerySet == null ? MemorySegment.NULL : ((org.webgpu.impl.QuerySetImpl) occlusionQuerySet).ptr());
    }

    @Override
    public void timestampWrites(MemorySegment structPtr, PassTimestampWrites timestampWrites) {
        WGPURenderPassDescriptor.timestampWrites(structPtr,
                timestampWrites == null ? MemorySegment.NULL : StructTools.fetchSegment(timestampWrites));
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for RenderPassDescriptor");
    }

    @Override
    public Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPURenderPassDescriptor.nextInChain(structPtr));
    }

}
