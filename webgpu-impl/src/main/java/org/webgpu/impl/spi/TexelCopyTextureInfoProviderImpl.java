package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.webgpu.api.Origin3D;
import org.webgpu.api.Texture;
import org.webgpu.api.TextureAspect;
import org.webgpu.api.spi.TexelCopyTextureInfoProvider;
import org.webgpu.impl.TextureImpl;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUTexelCopyTextureInfo;

/**
 * TexelCopyTextureInfoProviderImpl
 */
public class TexelCopyTextureInfoProviderImpl implements TexelCopyTextureInfoProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUTexelCopyTextureInfo.allocate(arena);
    }

    @Override
    public Texture texture(MemorySegment structPtr) {
        MemorySegment texturePtr = WGPUTexelCopyTextureInfo.texture(structPtr);
        return new TextureImpl(texturePtr);
    }

    @Override
    public int mipLevel(MemorySegment structPtr) {
        return WGPUTexelCopyTextureInfo.mipLevel(structPtr);
    }

    @Override
    public Origin3D origin(MemorySegment structPtr) {
        MemorySegment originPtr = WGPUTexelCopyTextureInfo.origin(structPtr);
        return StructTools.placeSegment(originPtr, Origin3D.class);
    }

    @Override
    public TextureAspect aspect(MemorySegment structPtr) {
        return TextureAspect.values()[WGPUTexelCopyTextureInfo.aspect(structPtr)];
    }

    @Override
    public void texture(MemorySegment structPtr, Texture texture) {
        TextureImpl textureImpl = (TextureImpl) texture;
        WGPUTexelCopyTextureInfo.texture(structPtr, textureImpl.ptr());
    }

    @Override
    public void mipLevel(MemorySegment structPtr, int mipLevel) {
        WGPUTexelCopyTextureInfo.mipLevel(structPtr, mipLevel);
    }

    @Override
    public void origin(MemorySegment structPtr, Origin3D origin) {
        WGPUTexelCopyTextureInfo.origin(structPtr, StructTools.fetchSegment(origin));
    }

    @Override
    public void aspect(MemorySegment structPtr, TextureAspect aspect) {
        WGPUTexelCopyTextureInfo.aspect(structPtr, aspect.value());
    }

}
