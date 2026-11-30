package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;
import java.util.Set;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.TextureAspect;
import org.webgpu.api.TextureFormat;
import org.webgpu.api.TextureUsage;
import org.webgpu.api.TextureViewDimension;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.TextureViewDescriptorProvider;
import org.webgpu.impl.util.BitPacker;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUTextureViewDescriptor;

/**
 * TextureViewDescriptorProviderImpl
 */
public class TextureViewDescriptorProviderImpl implements TextureViewDescriptorProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUTextureViewDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        return StringViewMapper.map(WGPUTextureViewDescriptor.label(structPtr));
    }

    @Override
    public TextureFormat format(MemorySegment structPtr) {
        return TextureFormat.values()[WGPUTextureViewDescriptor.format(structPtr)];
    }

    @Override
    public TextureViewDimension dimension(MemorySegment structPtr) {
        return TextureViewDimension.values()[WGPUTextureViewDescriptor.dimension(structPtr)];
    }

    @Override
    public int baseMipLevel(MemorySegment structPtr) {
        return WGPUTextureViewDescriptor.baseMipLevel(structPtr);
    }

    @Override
    public int mipLevelCount(MemorySegment structPtr) {
        return WGPUTextureViewDescriptor.mipLevelCount(structPtr);
    }

    @Override
    public int baseArrayLayer(MemorySegment structPtr) {
        return WGPUTextureViewDescriptor.baseArrayLayer(structPtr);
    }

    @Override
    public int arrayLayerCount(MemorySegment structPtr) {
        return WGPUTextureViewDescriptor.arrayLayerCount(structPtr);
    }

    @Override
    public TextureAspect aspect(MemorySegment structPtr) {
        final int aspectValue = WGPUTextureViewDescriptor.aspect(structPtr);
        return TextureAspect.values()[aspectValue];
    }

    @Override
    public Set<TextureUsage> usage(MemorySegment structPtr) {
        return BitPacker.unpack(WGPUTextureViewDescriptor.usage(structPtr), TextureUsage.class);
    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        WGPUTextureViewDescriptor.label(structPtr, StringViewMapper.map(label, arena));
    }

    @Override
    public void format(MemorySegment structPtr, TextureFormat format) {
        WGPUTextureViewDescriptor.format(structPtr, format.value());
    }

    @Override
    public void dimension(MemorySegment structPtr, TextureViewDimension dimension) {
        WGPUTextureViewDescriptor.dimension(structPtr, dimension.value());
    }

    @Override
    public void baseMipLevel(MemorySegment structPtr, int baseMipLevel) {
        WGPUTextureViewDescriptor.baseMipLevel(structPtr, baseMipLevel);
    }

    @Override
    public void mipLevelCount(MemorySegment structPtr, int mipLevelCount) {
        WGPUTextureViewDescriptor.mipLevelCount(structPtr, mipLevelCount);
    }

    @Override
    public void baseArrayLayer(MemorySegment structPtr, int baseArrayLayer) {
        WGPUTextureViewDescriptor.baseArrayLayer(structPtr, baseArrayLayer);
    }

    @Override
    public void arrayLayerCount(MemorySegment structPtr, int arrayLayerCount) {
        WGPUTextureViewDescriptor.arrayLayerCount(structPtr, arrayLayerCount);
    }

    @Override
    public void aspect(MemorySegment structPtr, TextureAspect aspect) {
        WGPUTextureViewDescriptor.aspect(structPtr, aspect.value());
    }

    @Override
    public void usage(MemorySegment structPtr, Set<TextureUsage> usage) {
        WGPUTextureViewDescriptor.usage(structPtr, BitPacker.pack(usage));
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        final MemorySegment extensionPtr = StructTools.fetchSegment(chainedStruct.struct());
        WGPUChainedStruct.sType(extensionPtr, chainedStruct.sType().value());
        WGPUChainedStruct.next(extensionPtr, WGPUTextureViewDescriptor.nextInChain(structPtr));
        WGPUTextureViewDescriptor.nextInChain(structPtr, extensionPtr);
    }

    @Override
    public Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUTextureViewDescriptor.nextInChain(structPtr));
    }

}
