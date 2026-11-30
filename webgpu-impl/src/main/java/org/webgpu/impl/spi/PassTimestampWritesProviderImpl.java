package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.QuerySet;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.PassTimestampWritesProvider;
import org.webgpu.impl.util.ChainedStructMapper;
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
        MemorySegment querySet = WGPUPassTimestampWrites.querySet(structPtr);
        return querySet.equals(MemorySegment.NULL) ? null : new org.webgpu.impl.QuerySetImpl(querySet);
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
        WGPUPassTimestampWrites.querySet(structPtr,
                querySet == null ? MemorySegment.NULL : ((org.webgpu.impl.QuerySetImpl) querySet).ptr());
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
        throw new UnsupportedOperationException("addChainedStruct is not implemented for PassTimestampWrites");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUPassTimestampWrites.nextInChain(structPtr));
    }

}
