package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;

import org.webgpu.api.CompareFunction;
import org.webgpu.api.StencilOperation;
import org.webgpu.api.spi.StencilFaceStateProvider;
import org.webgpu.panama.WGPUStencilFaceState;

/**
 * StencilFaceStateProviderImpl
 */
public class StencilFaceStateProviderImpl implements StencilFaceStateProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUStencilFaceState.allocate(arena);
    }

    @Override
    public CompareFunction compare(MemorySegment structPtr) {
        return CompareFunction.values()[WGPUStencilFaceState.compare(structPtr)];
    }

    @Override
    public StencilOperation failOp(MemorySegment structPtr) {
        return StencilOperation.values()[WGPUStencilFaceState.failOp(structPtr)];
    }

    @Override
    public StencilOperation depthFailOp(MemorySegment structPtr) {
        return StencilOperation.values()[WGPUStencilFaceState.depthFailOp(structPtr)];
    }

    @Override
    public StencilOperation passOp(MemorySegment structPtr) {
        return StencilOperation.values()[WGPUStencilFaceState.passOp(structPtr)];
    }

    @Override
    public void compare(MemorySegment structPtr, CompareFunction compare) {
        WGPUStencilFaceState.compare(structPtr, compare.value());
    }

    @Override
    public void failOp(MemorySegment structPtr, StencilOperation failOp) {
        WGPUStencilFaceState.failOp(structPtr, failOp.value());
    }

    @Override
    public void depthFailOp(MemorySegment structPtr, StencilOperation depthFailOp) {
        WGPUStencilFaceState.depthFailOp(structPtr, depthFailOp.value());
    }

    @Override
    public void passOp(MemorySegment structPtr, StencilOperation passOp) {
        WGPUStencilFaceState.passOp(structPtr, passOp.value());
    }

}
