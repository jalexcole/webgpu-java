package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.jspecify.annotations.NullMarked;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.CompareFunction;
import org.webgpu.api.Extensionable;
import org.webgpu.api.OptionalBool;
import org.webgpu.api.StencilFaceState;
import org.webgpu.api.TextureFormat;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.DepthStencilStateProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUDepthStencilState;

/**
 * DepthStencilStateProviderImpl
 */
@NullMarked
public class DepthStencilStateProviderImpl implements DepthStencilStateProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUDepthStencilState.allocate(arena);
    }

    @Override
    public TextureFormat format(MemorySegment structPtr) {
        return TextureFormat.values()[WGPUDepthStencilState.format(structPtr)];
    }

    @Override
    public OptionalBool depthWriteEnabled(MemorySegment structPtr) {
        return OptionalBool.values()[WGPUDepthStencilState.depthWriteEnabled(structPtr)];
    }

    @Override
    public CompareFunction depthCompare(MemorySegment structPtr) {
        return CompareFunction.values()[WGPUDepthStencilState.depthCompare(structPtr)];
    }

    @Override
    public StencilFaceState stencilFront(MemorySegment structPtr) {
        return StructTools.placeSegment(WGPUDepthStencilState.stencilFront(structPtr), StencilFaceState.class);
    }

    @Override
    public StencilFaceState stencilBack(MemorySegment structPtr) {
        return StructTools.placeSegment(WGPUDepthStencilState.stencilBack(structPtr), StencilFaceState.class);
    }

    @Override
    public int stencilReadMask(MemorySegment structPtr) {
        return WGPUDepthStencilState.stencilReadMask(structPtr);
    }

    @Override
    public int stencilWriteMask(MemorySegment structPtr) {
        return WGPUDepthStencilState.stencilWriteMask(structPtr);
    }

    @Override
    public int depthBias(MemorySegment structPtr) {
        return WGPUDepthStencilState.depthBias(structPtr);
    }

    @Override
    public float depthBiasSlopeScale(MemorySegment structPtr) {
        return WGPUDepthStencilState.depthBiasSlopeScale(structPtr);
    }

    @Override
    public float depthBiasClamp(MemorySegment structPtr) {
        return WGPUDepthStencilState.depthBiasClamp(structPtr);
    }

    @Override
    public void format(MemorySegment structPtr, TextureFormat format) {
        WGPUDepthStencilState.format(structPtr, format.value());
    }

    @Override
    public void depthWriteEnabled(MemorySegment structPtr, OptionalBool depthWriteEnabled) {
        WGPUDepthStencilState.depthWriteEnabled(structPtr, depthWriteEnabled.value());
    }

    @Override
    public void depthCompare(MemorySegment structPtr, CompareFunction depthCompare) {
        WGPUDepthStencilState.depthCompare(structPtr, depthCompare.value());
    }

    @Override
    public void stencilFront(MemorySegment structPtr, StencilFaceState stencilFront) {
        WGPUDepthStencilState.stencilFront(structPtr, StructTools.fetchSegment(stencilFront));
    }

    @Override
    public void stencilBack(MemorySegment structPtr, StencilFaceState stencilBack) {
        WGPUDepthStencilState.stencilBack(structPtr, StructTools.fetchSegment(stencilBack));
    }

    @Override
    public void stencilReadMask(MemorySegment structPtr, int stencilReadMask) {
        WGPUDepthStencilState.stencilReadMask(structPtr, stencilReadMask);
    }

    @Override
    public void stencilWriteMask(MemorySegment structPtr, int stencilWriteMask) {
        WGPUDepthStencilState.stencilWriteMask(structPtr, stencilWriteMask);
    }

    @Override
    public void depthBias(MemorySegment structPtr, int depthBias) {
        WGPUDepthStencilState.depthBias(structPtr, depthBias);
    }

    @Override
    public void depthBiasSlopeScale(MemorySegment structPtr, float depthBiasSlopeScale) {
        WGPUDepthStencilState.depthBiasSlopeScale(structPtr, depthBiasSlopeScale);
    }

    @Override
    public void depthBiasClamp(MemorySegment structPtr, float depthBiasClamp) {
        WGPUDepthStencilState.depthBiasClamp(structPtr, depthBiasClamp);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        final MemorySegment extensionPtr = StructTools.fetchSegment(chainedStruct.struct());
        WGPUChainedStruct.sType(extensionPtr, chainedStruct.sType().value());
        WGPUChainedStruct.next(extensionPtr, WGPUDepthStencilState.nextInChain(structPtr));
        WGPUDepthStencilState.nextInChain(structPtr, extensionPtr);
    }

    @Override
    public Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUDepthStencilState.nextInChain(structPtr));
    }

}
