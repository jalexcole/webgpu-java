package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.util.Optional;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.ToIntFunction;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.CompositeAlphaMode;
import org.webgpu.api.Extensionable;
import org.webgpu.api.PresentMode;
import org.webgpu.api.TextureFormat;
import org.webgpu.api.TextureUsage;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceCapabilitiesProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.BitPacker;
import org.webgpu.panama.WGPUSurfaceCapabilities;

/**
 * SurfaceCapabilitiesProviderImpl
 */
public class SurfaceCapabilitiesProviderImpl implements SurfaceCapabilitiesProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceCapabilities.allocate(arena);
    }

    @Override
    public Set<TextureUsage> usages(MemorySegment structPtr) {
        return BitPacker.unpack(WGPUSurfaceCapabilities.usages(structPtr), TextureUsage.class);
    }

    @Override
    public TextureFormat[] formats(MemorySegment structPtr) {
        return readValues(WGPUSurfaceCapabilities.formats(structPtr),
                WGPUSurfaceCapabilities.formatCount(structPtr), TextureFormat.values());
    }

    @Override
    public PresentMode[] presentModes(MemorySegment structPtr) {
        return readValues(WGPUSurfaceCapabilities.presentModes(structPtr),
                WGPUSurfaceCapabilities.presentModeCount(structPtr), PresentMode.values());
    }

    @Override
    public CompositeAlphaMode[] alphaModes(MemorySegment structPtr) {
        return readValues(WGPUSurfaceCapabilities.alphaModes(structPtr),
                WGPUSurfaceCapabilities.alphaModeCount(structPtr), CompositeAlphaMode.values());
    }

    @Override
    public void usages(MemorySegment structPtr, Set<TextureUsage> usages) {
        WGPUSurfaceCapabilities.usages(structPtr, BitPacker.pack(usages));
    }

    @Override
    public void formats(MemorySegment structPtr, TextureFormat[] formats) {
        writeValues(formats, TextureFormat::value, structPtr,
                WGPUSurfaceCapabilities::formats, WGPUSurfaceCapabilities::formatCount);
    }

    @Override
    public void presentModes(MemorySegment structPtr, PresentMode[] presentModes) {
        writeValues(presentModes, PresentMode::value, structPtr,
                WGPUSurfaceCapabilities::presentModes, WGPUSurfaceCapabilities::presentModeCount);
    }

    @Override
    public void alphaModes(MemorySegment structPtr, CompositeAlphaMode[] alphaModes) {
        writeValues(alphaModes, CompositeAlphaMode::value, structPtr,
                WGPUSurfaceCapabilities::alphaModes, WGPUSurfaceCapabilities::alphaModeCount);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for SurfaceCapabilities");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUSurfaceCapabilities.nextInChain(structPtr));
    }

    private static <T> T[] readValues(MemorySegment address, long count, T[] values) {
        T[] result = java.util.Arrays.copyOf(values, Math.toIntExact(count));
        if (count == 0) {
            return result;
        }
        MemorySegment data = address.reinterpret(Math.multiplyExact(count, Integer.BYTES));
        for (int i = 0; i < result.length; i++) {
            result[i] = values[data.getAtIndex(ValueLayout.JAVA_INT, i)];
        }
        return result;
    }

    private <T> void writeValues(T[] values, ToIntFunction<T> nativeValue, MemorySegment structPtr,
            BiConsumer<MemorySegment, MemorySegment> setPointer,
            BiConsumer<MemorySegment, Long> setCount) {
        if (values == null || values.length == 0) {
            setPointer.accept(structPtr, MemorySegment.NULL);
            setCount.accept(structPtr, 0L);
            return;
        }
        MemorySegment data = arena.allocate(ValueLayout.JAVA_INT, values.length);
        for (int i = 0; i < values.length; i++) {
            data.setAtIndex(ValueLayout.JAVA_INT, i, nativeValue.applyAsInt(values[i]));
        }
        setPointer.accept(structPtr, data);
        setCount.accept(structPtr, (long) values.length);
    }
}
