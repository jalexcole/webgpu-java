package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.util.Optional;
import java.util.Set;

import org.jspecify.annotations.NullMarked;
import org.webgpu.api.BufferUsage;
import org.webgpu.api.ChainedStruct;
import org.webgpu.api.Extensionable;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.BufferDescriptorProvider;
import org.webgpu.impl.util.BitPacker;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.panama.WGPUBufferDescriptor;
import org.webgpu.panama.webgpu_h;
@NullMarked
public class BufferDescriptorProviderImpl implements BufferDescriptorProvider {

	private final Arena arena = Arena.ofAuto();

	@Override
	public MemorySegment initializer() {
		return WGPUBufferDescriptor.allocate(arena);
	}

	@Override
	public String label(MemorySegment structPtr) {
		var stringView = WGPUBufferDescriptor.label(structPtr);
		return StringViewMapper.map(stringView);
	}

	@Override
	public Set<BufferUsage> usage(MemorySegment structPtr) {
		long packed = WGPUBufferDescriptor.usage(structPtr);
		return BitPacker.unpack(packed, BufferUsage.class);
	}

	@Override
	public long size(MemorySegment structPtr) {
		return WGPUBufferDescriptor.size(structPtr);
	}

	@Override
	public boolean mappedAtCreation(MemorySegment structPtr) {
		return WGPUBufferDescriptor.mappedAtCreation(structPtr) == webgpu_h.WGPU_TRUE();
	}

	@Override
	public void label(MemorySegment structPtr, String label) {
		WGPUBufferDescriptor.label(structPtr, StringViewMapper.map(label, arena));
	}

	@Override
	public void usage(MemorySegment structPtr, Set<BufferUsage> usage) {
		final long packed = BitPacker.pack(usage);
		WGPUBufferDescriptor.usage(structPtr, packed);
	}

	@Override
	public void size(MemorySegment structPtr, long size) {
		WGPUBufferDescriptor.size(structPtr, size);
	}

	@Override
	public void mappedAtCreation(MemorySegment structPtr, boolean mappedAtCreation) {
		final int bool;
		if (mappedAtCreation) {
			bool = webgpu_h.WGPU_TRUE();
		} else {
			bool = webgpu_h.WGPU_FALSE();
		}
		WGPUBufferDescriptor.mappedAtCreation(structPtr, bool);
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