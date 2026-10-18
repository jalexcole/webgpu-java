package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Objects;
import java.util.Optional;

import org.jspecify.annotations.NullMarked;
import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.SType;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.CommandBufferDescriptorProvider;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUCommandBufferDescriptor;
import org.webgpu.panama.WGPUSurfaceSourceMetalLayer;

@NullMarked
public class CommandBufferDescriptorProviderImpl implements CommandBufferDescriptorProvider {

	@SuppressWarnings("null")
	private final Arena arena = Arena.ofAuto();

	@Override
	public MemorySegment initializer() {
		return WGPUCommandBufferDescriptor.allocate(arena);
	}

	@Override
	public String label(MemorySegment structPtr) {
		Objects.requireNonNull(structPtr);
		var stringView = WGPUCommandBufferDescriptor.label(structPtr);
		Objects.requireNonNull(stringView);
		return StringViewMapper.map(stringView);
	}

	@Override
	public void label(MemorySegment structPtr, String label) {
		WGPUCommandBufferDescriptor.label(structPtr, org.webgpu.impl.util.StringViewMapper.map(label, arena));
	}

	@Override
	public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
			ChainedStruct<T> chainedStruct) {
		        SType sType = chainedStruct.sType();
        Extensionable extensionable = chainedStruct.struct();

        var chainedStructPtr = WGPUChainedStruct.allocate(arena);

        WGPUChainedStruct.sType(chainedStructPtr, sType.value());
        WGPUChainedStruct.next(chainedStructPtr, Objects.requireNonNullElse(StructTools.fetchSegment((WGPUStruct) extensionable), MemorySegment.NULL));
        
        WGPUCommandBufferDescriptor.nextInChain(structPtr, chainedStructPtr);
	}

	@Override
	public <T extends Extensionable & WGPUStruct> Optional<ChainedStruct<T>> getChainedStruct(MemorySegment structPtr) {
		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'getChainedStruct'");
	}

}