package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.AddressMode;
import org.webgpu.api.ChainedStruct;
import org.webgpu.api.CompareFunction;
import org.webgpu.api.Extensionable;
import org.webgpu.api.FilterMode;
import org.webgpu.api.MipmapFilterMode;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.SamplerDescriptorProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.panama.WGPUSamplerDescriptor;

/**
 * SamplerDescriptorProviderImpl
 */
public class SamplerDescriptorProviderImpl implements SamplerDescriptorProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSamplerDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        return StringViewMapper.map(WGPUSamplerDescriptor.label(structPtr));
    }

    @Override
    public AddressMode addressModeU(MemorySegment structPtr) {
        return AddressMode.values()[WGPUSamplerDescriptor.addressModeU(structPtr)];
    }

    @Override
    public AddressMode addressModeV(MemorySegment structPtr) {
        return AddressMode.values()[WGPUSamplerDescriptor.addressModeV(structPtr)];
    }

    @Override
    public AddressMode addressModeW(MemorySegment structPtr) {
        return AddressMode.values()[WGPUSamplerDescriptor.addressModeW(structPtr)];
    }

    @Override
    public FilterMode magFilter(MemorySegment structPtr) {
        return FilterMode.values()[WGPUSamplerDescriptor.magFilter(structPtr)];
    }

    @Override
    public FilterMode minFilter(MemorySegment structPtr) {
        return FilterMode.values()[WGPUSamplerDescriptor.minFilter(structPtr)];
    }

    @Override
    public MipmapFilterMode mipmapFilter(MemorySegment structPtr) {
        return MipmapFilterMode.values()[WGPUSamplerDescriptor.mipmapFilter(structPtr)];
    }

    @Override
    public float lodMinClamp(MemorySegment structPtr) {
        return WGPUSamplerDescriptor.lodMinClamp(structPtr);
    }

    @Override
    public float lodMaxClamp(MemorySegment structPtr) {
        return WGPUSamplerDescriptor.lodMaxClamp(structPtr);
    }

    @Override
    public CompareFunction compare(MemorySegment structPtr) {
        return CompareFunction.values()[WGPUSamplerDescriptor.compare(structPtr)];
    }

    @Override
    public short maxAnisotropy(MemorySegment structPtr) {
        return (short) WGPUSamplerDescriptor.maxAnisotropy(structPtr);
    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        WGPUSamplerDescriptor.label(structPtr, StringViewMapper.map(label, arena));
    }

    @Override
    public void addressModeU(MemorySegment structPtr, AddressMode addressModeU) {
        WGPUSamplerDescriptor.addressModeU(structPtr, addressModeU.value());
    }

    @Override
    public void addressModeV(MemorySegment structPtr, AddressMode addressModeV) {
        WGPUSamplerDescriptor.addressModeV(structPtr, addressModeV.value());
    }

    @Override
    public void addressModeW(MemorySegment structPtr, AddressMode addressModeW) {
        WGPUSamplerDescriptor.addressModeW(structPtr, addressModeW.value());
    }

    @Override
    public void magFilter(MemorySegment structPtr, FilterMode magFilter) {
        WGPUSamplerDescriptor.magFilter(structPtr, magFilter.value());
    }

    @Override
    public void minFilter(MemorySegment structPtr, FilterMode minFilter) {
        WGPUSamplerDescriptor.minFilter(structPtr, minFilter.value());
    }

    @Override
    public void mipmapFilter(MemorySegment structPtr, MipmapFilterMode mipmapFilter) {
        WGPUSamplerDescriptor.mipmapFilter(structPtr, mipmapFilter.value());
    }

    @Override
    public void lodMinClamp(MemorySegment structPtr, float lodMinClamp) {
        WGPUSamplerDescriptor.lodMinClamp(structPtr, lodMinClamp);
    }

    @Override
    public void lodMaxClamp(MemorySegment structPtr, float lodMaxClamp) {
        WGPUSamplerDescriptor.lodMaxClamp(structPtr, lodMaxClamp);
    }

    @Override
    public void compare(MemorySegment structPtr, CompareFunction compare) {
        WGPUSamplerDescriptor.compare(structPtr, compare.value());
    }

    @Override
    public void maxAnisotropy(MemorySegment structPtr, short maxAnisotropy) {
        WGPUSamplerDescriptor.maxAnisotropy(structPtr, maxAnisotropy);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("Unimplemented method 'addChainedStruct'");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUSamplerDescriptor.nextInChain(structPtr));
    }

}
