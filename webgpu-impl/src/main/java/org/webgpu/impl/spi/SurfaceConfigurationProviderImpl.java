package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.util.Optional;
import java.util.Set;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.CompositeAlphaMode;
import org.webgpu.api.Device;
import org.webgpu.api.Extensionable;
import org.webgpu.api.PresentMode;
import org.webgpu.api.TextureFormat;
import org.webgpu.api.TextureUsage;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SurfaceConfigurationProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.BitPacker;
import org.webgpu.impl.DeviceImpl;
import org.webgpu.panama.WGPUSurfaceConfiguration;

/**
 * SurfaceConfigurationProviderImpl
 */
public class SurfaceConfigurationProviderImpl implements SurfaceConfigurationProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSurfaceConfiguration.allocate(arena);
    }

    @Override
    public Device device(MemorySegment structPtr) {
        return new DeviceImpl(WGPUSurfaceConfiguration.device(structPtr));
    }

    @Override
    public TextureFormat format(MemorySegment structPtr) {
        return TextureFormat.values()[WGPUSurfaceConfiguration.format(structPtr)];
    }

    @Override
    public Set<TextureUsage> usage(MemorySegment structPtr) {
        return BitPacker.unpack(WGPUSurfaceConfiguration.usage(structPtr), TextureUsage.class);
    }

    @Override
    public int width(MemorySegment structPtr) {
        return WGPUSurfaceConfiguration.width(structPtr);
    }

    @Override
    public int height(MemorySegment structPtr) {
        return WGPUSurfaceConfiguration.height(structPtr);
    }

    @Override
    public TextureFormat[] viewFormats(MemorySegment structPtr) {
        long count = WGPUSurfaceConfiguration.viewFormatCount(structPtr);
        TextureFormat[] result = new TextureFormat[Math.toIntExact(count)];
        if (count == 0) {
            return result;
        }
        MemorySegment values = WGPUSurfaceConfiguration.viewFormats(structPtr)
                .reinterpret(Math.multiplyExact(count, Integer.BYTES));
        for (int i = 0; i < result.length; i++) {
            result[i] = TextureFormat.values()[values.getAtIndex(ValueLayout.JAVA_INT, i)];
        }
        return result;
    }

    @Override
    public CompositeAlphaMode alphaMode(MemorySegment structPtr) {
        return CompositeAlphaMode.values()[WGPUSurfaceConfiguration.alphaMode(structPtr)];
    }

    @Override
    public PresentMode presentMode(MemorySegment structPtr) {
        return PresentMode.values()[WGPUSurfaceConfiguration.presentMode(structPtr)];
    }

    @Override
    public void device(MemorySegment structPtr, Device device) {
        WGPUSurfaceConfiguration.device(structPtr, ((DeviceImpl) device).ptr());
    }

    @Override
    public void format(MemorySegment structPtr, TextureFormat format) {
        WGPUSurfaceConfiguration.format(structPtr, format.value());
    }

    @Override
    public void usage(MemorySegment structPtr, Set<TextureUsage> usage) {
        WGPUSurfaceConfiguration.usage(structPtr, BitPacker.pack(usage));
    }

    @Override
    public void width(MemorySegment structPtr, int width) {
        WGPUSurfaceConfiguration.width(structPtr, width);
    }

    @Override
    public void height(MemorySegment structPtr, int height) {
        WGPUSurfaceConfiguration.height(structPtr, height);
    }

    @Override
    public void viewFormats(MemorySegment structPtr, TextureFormat[] viewFormats) {
        if (viewFormats == null || viewFormats.length == 0) {
            WGPUSurfaceConfiguration.viewFormats(structPtr, MemorySegment.NULL);
            WGPUSurfaceConfiguration.viewFormatCount(structPtr, 0);
            return;
        }
        MemorySegment values = arena.allocate(ValueLayout.JAVA_INT, viewFormats.length);
        for (int i = 0; i < viewFormats.length; i++) {
            values.setAtIndex(ValueLayout.JAVA_INT, i, viewFormats[i].value());
        }
        WGPUSurfaceConfiguration.viewFormats(structPtr, values);
        WGPUSurfaceConfiguration.viewFormatCount(structPtr, viewFormats.length);
    }

    @Override
    public void alphaMode(MemorySegment structPtr, CompositeAlphaMode alphaMode) {
        WGPUSurfaceConfiguration.alphaMode(structPtr, alphaMode.value());
    }

    @Override
    public void presentMode(MemorySegment structPtr, PresentMode presentMode) {
        WGPUSurfaceConfiguration.presentMode(structPtr, presentMode.value());
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for SurfaceConfiguration");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUSurfaceConfiguration.nextInChain(structPtr));
    }
}
