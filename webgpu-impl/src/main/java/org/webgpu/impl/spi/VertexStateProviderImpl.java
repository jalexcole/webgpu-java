package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.ConstantEntry;
import org.webgpu.api.Extensionable;
import org.webgpu.api.ShaderModule;
import org.webgpu.api.VertexBufferLayout;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.VertexStateProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.ShaderModuleImpl;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUConstantEntry;
import org.webgpu.panama.WGPUVertexBufferLayout;
import org.webgpu.panama.WGPUVertexState;

/**
 * VertexStateProviderImpl
 */
public class VertexStateProviderImpl implements VertexStateProvider {
private final Arena arena = Arena.ofAuto();
    @Override
    public MemorySegment initializer() {
        return WGPUVertexState.allocate(arena);
    }

    @Override
    public ShaderModule module(MemorySegment structPtr) {
        return new ShaderModuleImpl(WGPUVertexState.module(structPtr));
    }

    @Override
    public String entryPoint(MemorySegment structPtr) {
        return StringViewMapper.map(WGPUVertexState.entryPoint(structPtr));
    }

    @Override
    public ConstantEntry[] constants(MemorySegment structPtr) {
        long count = WGPUVertexState.constantCount(structPtr);
        MemorySegment data = WGPUVertexState.constants(structPtr);
        if (count == 0 || data.equals(MemorySegment.NULL)) return new ConstantEntry[0];
        data = WGPUConstantEntry.reinterpret(data, count, arena, ignored -> { });
        ConstantEntry[] result = new ConstantEntry[Math.toIntExact(count)];
        ConstantEntryProviderImpl provider = new ConstantEntryProviderImpl();
        for (int i = 0; i < result.length; i++) {
            MemorySegment item = WGPUConstantEntry.asSlice(data, i);
            ConstantEntry entry = new ConstantEntry();
            entry.key(provider.key(item));
            entry.value(provider.value(item));
            result[i] = entry;
        }
        return result;
    }

    @Override
    public VertexBufferLayout[] buffers(MemorySegment structPtr) {
        long count = WGPUVertexState.bufferCount(structPtr);
        MemorySegment data = WGPUVertexState.buffers(structPtr);
        if (count == 0 || data.equals(MemorySegment.NULL)) return new VertexBufferLayout[0];
        data = WGPUVertexBufferLayout.reinterpret(data, count, arena, ignored -> { });
        VertexBufferLayout[] result = new VertexBufferLayout[Math.toIntExact(count)];
        for (int i = 0; i < result.length; i++) {
            result[i] = StructTools.placeSegment(WGPUVertexBufferLayout.asSlice(data, i), VertexBufferLayout.class);
        }
        return result;
    }

    @Override
    public void module(MemorySegment structPtr, ShaderModule module) {
        WGPUVertexState.module(structPtr, ((ShaderModuleImpl) module).ptr());
    }

    @Override
    public void entryPoint(MemorySegment structPtr, String entryPoint) {
        WGPUVertexState.entryPoint(structPtr, StringViewMapper.map(entryPoint, arena));
    }

    @Override
    public void constants(MemorySegment structPtr, ConstantEntry[] constants) {
        if (constants == null || constants.length == 0) {
            WGPUVertexState.constants(structPtr, MemorySegment.NULL);
            WGPUVertexState.constantCount(structPtr, 0);
            return;
        }
        MemorySegment data = WGPUConstantEntry.allocateArray(constants.length, arena);
        for (int i = 0; i < constants.length; i++) {
            MemorySegment source = StructTools.fetchSegment(constants[i]);
            MemorySegment.copy(source, 0, WGPUConstantEntry.asSlice(data, i), 0,
                    WGPUConstantEntry.layout().byteSize());
        }
        WGPUVertexState.constants(structPtr, data);
        WGPUVertexState.constantCount(structPtr, constants.length);
    }

    @Override
    public void buffers(MemorySegment structPtr, VertexBufferLayout[] buffers) {
        if (buffers == null || buffers.length == 0) {
            WGPUVertexState.buffers(structPtr, MemorySegment.NULL);
            WGPUVertexState.bufferCount(structPtr, 0);
            return;
        }
        MemorySegment data = WGPUVertexBufferLayout.allocateArray(buffers.length, arena);
        for (int i = 0; i < buffers.length; i++) {
            MemorySegment source = StructTools.fetchSegment(buffers[i]);
            MemorySegment.copy(source, 0, WGPUVertexBufferLayout.asSlice(data, i), 0,
                    WGPUVertexBufferLayout.layout().byteSize());
        }
        WGPUVertexState.buffers(structPtr, data);
        WGPUVertexState.bufferCount(structPtr, buffers.length);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for VertexState");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUVertexState.nextInChain(structPtr));
    }

}
