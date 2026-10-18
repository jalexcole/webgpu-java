package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.RenderBundleDescriptorProvider;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.panama.WGPURenderBundleDescriptor;


public class RenderBundleDescriptorProviderImpl implements RenderBundleDescriptorProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPURenderBundleDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        return StringViewMapper.map(WGPURenderBundleDescriptor.label(structPtr));
    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        WGPURenderBundleDescriptor.label(structPtr, StringViewMapper.map(label, arena));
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
