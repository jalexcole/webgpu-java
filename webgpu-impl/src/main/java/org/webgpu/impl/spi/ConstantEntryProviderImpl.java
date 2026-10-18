package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.ConstantEntryProvider;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.panama.WGPUConstantEntry;

/**
 * ConstantEntryProviderImpl
 */
public class ConstantEntryProviderImpl implements ConstantEntryProvider {

    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUConstantEntry.allocate(arena);
    }

    @Override
    public String key(MemorySegment structPtr) {
        return StringViewMapper.map(WGPUConstantEntry.key(structPtr));
    }

    @Override
    public double value(MemorySegment structPtr) {
        return WGPUConstantEntry.value(structPtr);
    }

    @Override
    public void key(MemorySegment structPtr, String key) {
        WGPUConstantEntry.key(structPtr, StringViewMapper.map(key, arena));
    }

    @Override
    public void value(MemorySegment structPtr, double value) {
        WGPUConstantEntry.value(structPtr, value);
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
