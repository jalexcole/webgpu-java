package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.QuerySet;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.PassTimestampWritesProvider;
import org.webgpu.panama.WGPUPassTimestampWrites;

/**
 * PassTimestampWritesProviderImpl
 */
public class PassTimestampWritesProviderImpl implements PassTimestampWritesProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUPassTimestampWrites.allocate(arena);
    }

    @Override
    public QuerySet querySet(MemorySegment structPtr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'querySet'");
    }

    @Override
    public int beginningOfPassWriteIndex(MemorySegment structPtr) {
        return WGPUPassTimestampWrites.beginningOfPassWriteIndex(structPtr);
    }

    @Override
    public int endOfPassWriteIndex(MemorySegment structPtr) {
        return WGPUPassTimestampWrites.endOfPassWriteIndex(structPtr);
    }

    @Override
    public void querySet(MemorySegment structPtr, QuerySet querySet) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'querySet'");
    }

    @Override
    public void beginningOfPassWriteIndex(MemorySegment structPtr, int beginningOfPassWriteIndex) {
        WGPUPassTimestampWrites.beginningOfPassWriteIndex(structPtr, beginningOfPassWriteIndex);
    }

    @Override
    public void endOfPassWriteIndex(MemorySegment structPtr, int endOfPassWriteIndex) {
        WGPUPassTimestampWrites.endOfPassWriteIndex(structPtr, endOfPassWriteIndex);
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
