package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.CallbackMode;
import org.webgpu.api.DeviceLost;
import org.webgpu.api.DeviceLostReason;
import org.webgpu.api.ErrorType;
import org.webgpu.api.Extensionable;
import org.webgpu.api.FeatureName;
import org.webgpu.api.Limits;
import org.webgpu.api.QueueDescriptor;
import org.webgpu.api.UncapturedError;
import org.webgpu.api.WGPUStruct;
import org.webgpu.api.spi.DeviceDescriptorProvider;
import org.webgpu.impl.util.ChainedStructMapper;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.impl.util.StructTools;
import org.webgpu.impl.DeviceImpl;
import org.webgpu.impl.util.StringViewMapper;
import org.webgpu.panama.WGPUDeviceLostCallback;
import org.webgpu.panama.WGPUDeviceLostCallbackInfo;
import org.webgpu.panama.WGPUDeviceDescriptor;
import org.webgpu.panama.WGPUUncapturedErrorCallback;
import org.webgpu.panama.WGPUUncapturedErrorCallbackInfo;
import org.webgpu.panama.WGPULimits;

/**
 * DeviceDescriptorProviderImpl
 */
public class DeviceDescriptorProviderImpl implements DeviceDescriptorProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUDeviceDescriptor.allocate(arena);
    }

    @Override
    public String label(MemorySegment structPtr) {
        final var labelPtr = WGPUDeviceDescriptor.label(structPtr);
        return StringViewMapper.map(labelPtr);
    }

    @Override
    public FeatureName[] requiredFeatures(MemorySegment structPtr) {
        long count = WGPUDeviceDescriptor.requiredFeatureCount(structPtr);
        if (count == 0) return new FeatureName[0];
        MemorySegment data = WGPUDeviceDescriptor.requiredFeatures(structPtr)
                .reinterpret(Math.multiplyExact(count, Integer.BYTES));
        FeatureName[] result = new FeatureName[Math.toIntExact(count)];
        for (int i = 0; i < result.length; i++) {
            result[i] = FeatureName.values()[data.getAtIndex(ValueLayout.JAVA_INT, i)];
        }
        return result;
    }

    @Override
    public Limits requiredLimits(MemorySegment structPtr) {
        MemorySegment limits = WGPUDeviceDescriptor.requiredLimits(structPtr);
        if (limits.equals(MemorySegment.NULL)) return null;
        return StructTools.placeSegment(WGPULimits.reinterpret(limits, 1, arena, ignored -> { }), Limits.class);
    }

    @Override
    public QueueDescriptor defaultQueue(MemorySegment structPtr) {
        final var queueDescriptorPtr = WGPUDeviceDescriptor.defaultQueue(structPtr);
        return StructTools.placeSegment(queueDescriptorPtr, QueueDescriptor.class);
    }

    @Override
    public DeviceLost deviceLostCallbackInfo(MemorySegment structPtr) {
        MemorySegment info = WGPUDeviceDescriptor.deviceLostCallbackInfo(structPtr);
        MemorySegment callback = WGPUDeviceLostCallbackInfo.callback(info);
        if (callback.equals(MemorySegment.NULL)) return null;
        return (device, reason, message) -> WGPUDeviceLostCallback.invoke(callback,
                ((DeviceImpl) device).ptr(), reason.value(), StringViewMapper.map(message, arena),
                MemorySegment.NULL, MemorySegment.NULL);
    }

    @Override
    public UncapturedError uncapturedErrorCallbackInfo(MemorySegment structPtr) {
        MemorySegment info = WGPUDeviceDescriptor.uncapturedErrorCallbackInfo(structPtr);
        MemorySegment callback = WGPUUncapturedErrorCallbackInfo.callback(info);
        if (callback.equals(MemorySegment.NULL)) return null;
        return (device, type, message) -> WGPUUncapturedErrorCallback.invoke(callback,
                ((DeviceImpl) device).ptr(), type.value(), StringViewMapper.map(message, arena),
                MemorySegment.NULL, MemorySegment.NULL);
    }

    @Override
    public void label(MemorySegment structPtr, String label) {
        WGPUDeviceDescriptor.label(structPtr, StringViewMapper.map(label, arena));
    }

    @Override
    public void requiredFeatures(MemorySegment structPtr, FeatureName[] requiredFeatures) {
        if (requiredFeatures == null || requiredFeatures.length == 0) {
            WGPUDeviceDescriptor.requiredFeatures(structPtr, MemorySegment.NULL);
            WGPUDeviceDescriptor.requiredFeatureCount(structPtr, 0);
            return;
        }
        MemorySegment data = arena.allocate(ValueLayout.JAVA_INT, requiredFeatures.length);
        for (int i = 0; i < requiredFeatures.length; i++) {
            data.setAtIndex(ValueLayout.JAVA_INT, i, requiredFeatures[i].value());
        }
        WGPUDeviceDescriptor.requiredFeatures(structPtr, data);
        WGPUDeviceDescriptor.requiredFeatureCount(structPtr, requiredFeatures.length);
    }

    @Override
    public void requiredLimits(MemorySegment structPtr, Limits requiredLimits) {
        WGPUDeviceDescriptor.requiredLimits(structPtr,
                requiredLimits == null ? MemorySegment.NULL : StructTools.fetchSegment(requiredLimits));
    }

    @Override
    public void defaultQueue(MemorySegment structPtr, QueueDescriptor defaultQueue) {
        final var descriptorPtr = StructTools.fetchSegment(defaultQueue);
        WGPUDeviceDescriptor.defaultQueue(structPtr, descriptorPtr);
    }

    @Override
    public void deviceLostCallbackInfo(MemorySegment structPtr, DeviceLost deviceLostCallbackInfo) {
        MemorySegment info = WGPUDeviceDescriptor.deviceLostCallbackInfo(structPtr);
        WGPUDeviceLostCallbackInfo.mode(info, CallbackMode.ALLOW_PROCESS_EVENTS.value());
        MemorySegment callback = deviceLostCallbackInfo == null ? MemorySegment.NULL
                : WGPUDeviceLostCallback.allocate((device, reason, message, userdata1, userdata2) ->
                        deviceLostCallbackInfo.apply(new DeviceImpl(device), DeviceLostReason.values()[reason],
                                StringViewMapper.map(message)), arena);
        WGPUDeviceLostCallbackInfo.callback(info, callback);
        WGPUDeviceLostCallbackInfo.userdata1(info, MemorySegment.NULL);
        WGPUDeviceLostCallbackInfo.userdata2(info, MemorySegment.NULL);
    }

    @Override
    public void uncapturedErrorCallbackInfo(MemorySegment structPtr,
            UncapturedError uncapturedErrorCallbackInfo) {
        MemorySegment info = WGPUDeviceDescriptor.uncapturedErrorCallbackInfo(structPtr);
        MemorySegment callback = uncapturedErrorCallbackInfo == null ? MemorySegment.NULL
                : WGPUUncapturedErrorCallback.allocate((device, type, message, userdata1, userdata2) ->
                        uncapturedErrorCallbackInfo.apply(new DeviceImpl(device), ErrorType.values()[type],
                                StringViewMapper.map(message)), arena);
        WGPUUncapturedErrorCallbackInfo.callback(info, callback);
        WGPUUncapturedErrorCallbackInfo.userdata1(info, MemorySegment.NULL);
        WGPUUncapturedErrorCallbackInfo.userdata2(info, MemorySegment.NULL);
    }

    @Override
    public <T extends Extensionable & WGPUStruct> void addChainedStruct(MemorySegment structPtr,
            ChainedStruct<T> chainedStruct) {
        throw new UnsupportedOperationException("addChainedStruct is not implemented for DeviceDescriptor");
    }

    @Override
    public  Optional<ChainedStruct<?>> getChainedStruct(MemorySegment structPtr) {
        return ChainedStructMapper.map(WGPUDeviceDescriptor.nextInChain(structPtr));
    }

}
