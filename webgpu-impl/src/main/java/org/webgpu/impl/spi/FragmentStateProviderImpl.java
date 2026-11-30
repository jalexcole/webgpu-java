package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.ColorTargetState;
import org.webgpu.api.ConstantEntry;
import org.webgpu.api.Extensionable;
import org.webgpu.api.ShaderModule;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.FragmentStateProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.ShaderModuleImpl;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUColorTargetState;
import org.webgpu.panama.WGPUConstantEntry;
import org.webgpu.panama.WGPUFragmentState;

/**
 * FragmentStateProviderImpl
 */
public class FragmentStateProviderImpl implements FragmentStateProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUFragmentState.allocate(arena);
    }

    @Override
    public ShaderModule module(MemorySegment structPtr) {
        return new ShaderModuleImpl(WGPUFragmentState.module(structPtr));
    }

    @Override
    public String entryPoint(MemorySegment structPtr) {
        return StringViewMapper.map(WGPUFragmentState.entryPoint(structPtr));
    }

    @Override
    public ConstantEntry[] constants(MemorySegment structPtr) {
        long count = WGPUFragmentState.constantCount(structPtr);
        MemorySegment data = WGPUFragmentState.constants(structPtr);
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
    public ColorTargetState[] targets(MemorySegment structPtr) {
        long count = WGPUFragmentState.targetCount(structPtr);
        MemorySegment data = WGPUFragmentState.targets(structPtr);
        if (count == 0 || data.equals(MemorySegment.NULL)) return new ColorTargetState[0];
        data = WGPUColorTargetState.reinterpret(data, count, arena, ignored -> { });
        ColorTargetState[] result = new ColorTargetState[Math.toIntExact(count)];
        for (int i = 0; i < result.length; i++) {
            result[i] = StructTools.placeSegment(WGPUColorTargetState.asSlice(data, i), ColorTargetState.class);
        }
        return result;
    }

    @Override
    public void module(MemorySegment structPtr, ShaderModule module) {
        WGPUFragmentState.module(structPtr, ((ShaderModuleImpl) module).ptr());
    }

    @Override
    public void entryPoint(MemorySegment structPtr, String entryPoint) {
        WGPUFragmentState.entryPoint(structPtr, StringViewMapper.map(entryPoint, arena));
    }

    @Override
    public void constants(MemorySegment structPtr, ConstantEntry[] constants) {
        if (constants == null || constants.length == 0) {
            WGPUFragmentState.constants(structPtr, MemorySegment.NULL);
            WGPUFragmentState.constantCount(structPtr, 0);
            return;
        }
        MemorySegment data = WGPUConstantEntry.allocateArray(constants.length, arena);
        for (int i = 0; i < constants.length; i++) {
            MemorySegment source = StructTools.fetchSegment(constants[i]);
            MemorySegment.copy(source, 0, WGPUConstantEntry.asSlice(data, i), 0,
                    WGPUConstantEntry.layout().byteSize());
        }
        WGPUFragmentState.constants(structPtr, data);
        WGPUFragmentState.constantCount(structPtr, constants.length);
    }

    @Override
    public void targets(MemorySegment structPtr, ColorTargetState[] targets) {
        if (targets == null || targets.length == 0) {
            WGPUFragmentState.targets(structPtr, MemorySegment.NULL);
            WGPUFragmentState.targetCount(structPtr, 0);
            return;
        }
        MemorySegment data = WGPUColorTargetState.allocateArray(targets.length, arena);
        for (int i = 0; i < targets.length; i++) {
            MemorySegment source = StructTools.fetchSegment(targets[i]);
            MemorySegment.copy(source, 0, WGPUColorTargetState.asSlice(data, i), 0,
                    WGPUColorTargetState.layout().byteSize());
        }
        WGPUFragmentState.targets(structPtr, data);
        WGPUFragmentState.targetCount(structPtr, targets.length);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for FragmentState");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUFragmentState.nextInChain(structPtr));
    }

}
