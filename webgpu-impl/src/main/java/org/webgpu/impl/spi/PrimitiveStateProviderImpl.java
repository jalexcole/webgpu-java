package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.CullMode;
import org.webgpu.api.Extensionable;
import org.webgpu.api.FrontFace;
import org.webgpu.api.IndexFormat;
import org.webgpu.api.PrimitiveTopology;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.PrimitiveStateProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUPrimitiveState;

/**
 * PrimitiveStateProviderImpl
 */
public class PrimitiveStateProviderImpl implements PrimitiveStateProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUPrimitiveState.allocate(arena);
    }

    @Override
    public PrimitiveTopology topology(MemorySegment structPtr) {
        return PrimitiveTopology.values()[WGPUPrimitiveState.topology(structPtr)];
    }

    @Override
    public IndexFormat stripIndexFormat(MemorySegment structPtr) {
        return IndexFormat.values()[WGPUPrimitiveState.stripIndexFormat(structPtr)];
    }

    @Override
    public FrontFace frontFace(MemorySegment structPtr) {
        return FrontFace.values()[WGPUPrimitiveState.frontFace(structPtr)];
    }

    @Override
    public CullMode cullMode(MemorySegment structPtr) {
        return CullMode.values()[WGPUPrimitiveState.cullMode(structPtr)];
    }

    @Override
    public boolean unclippedDepth(MemorySegment structPtr) {
        return WGPUPrimitiveState.unclippedDepth(structPtr) != 0;
    }

    @Override
    public void topology(MemorySegment structPtr, PrimitiveTopology topology) {
        WGPUPrimitiveState.topology(structPtr, topology.value());
    }

    @Override
    public void stripIndexFormat(MemorySegment structPtr, IndexFormat stripIndexFormat) {
        WGPUPrimitiveState.stripIndexFormat(structPtr, stripIndexFormat.value());
    }

    @Override
    public void frontFace(MemorySegment structPtr, FrontFace frontFace) {
        WGPUPrimitiveState.frontFace(structPtr, frontFace.value());
    }

    @Override
    public void cullMode(MemorySegment structPtr, CullMode cullMode) {
        WGPUPrimitiveState.cullMode(structPtr, cullMode.value());
    }

    @Override
    public void unclippedDepth(MemorySegment structPtr, boolean unclippedDepth) {
        WGPUPrimitiveState.unclippedDepth(structPtr, unclippedDepth ? 1 : 0);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        final MemorySegment extensionPtr = StructTools.fetchSegment(chainedStruct.struct());
        WGPUChainedStruct.sType(extensionPtr, chainedStruct.sType().value());
        WGPUChainedStruct.next(extensionPtr, WGPUPrimitiveState.nextInChain(structPtr));
        WGPUPrimitiveState.nextInChain(structPtr, extensionPtr);
    }

    @Override
    public Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUPrimitiveState.nextInChain(structPtr));
    }

}
