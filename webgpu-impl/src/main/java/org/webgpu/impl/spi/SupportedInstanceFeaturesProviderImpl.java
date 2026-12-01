package org.webgpu.impl.spi;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.util.Arrays;

import org.jspecify.annotations.NullMarked;
import org.webgpu.api.InstanceFeatureName;
import org.webgpu.api.spi.SupportedInstanceFeaturesProvider;
import org.webgpu.panama.WGPUSupportedInstanceFeatures;

/**
 * SupportedInstanceFeaturesProviderImpl
 */
@NullMarked
public class SupportedInstanceFeaturesProviderImpl implements SupportedInstanceFeaturesProvider {
    private final Arena arena = Arena.ofAuto();

    @Override
    public MemorySegment initializer() {
        return WGPUSupportedInstanceFeatures.allocate(arena);
    }

    @Override
    public InstanceFeatureName[] features(MemorySegment structPtr) {
        long count = WGPUSupportedInstanceFeatures.featureCount(structPtr);
        if (count == 0) return new InstanceFeatureName[0];
        MemorySegment data = WGPUSupportedInstanceFeatures.features(structPtr)
                .reinterpret(Math.multiplyExact(count, Integer.BYTES));
        InstanceFeatureName[] result = new InstanceFeatureName[Math.toIntExact(count)];
        for (int i = 0; i < result.length; i++) {
            result[i] = InstanceFeatureName.values()[data.getAtIndex(ValueLayout.JAVA_INT, i)];
        }
        return result;
    }

    @Override
    public void features(MemorySegment structPtr, InstanceFeatureName[] features) {
        if (features == null || features.length == 0) {
            WGPUSupportedInstanceFeatures.features(structPtr, MemorySegment.NULL);
            WGPUSupportedInstanceFeatures.featureCount(structPtr, 0);
            return;
        }
        MemorySegment data = arena.allocate(ValueLayout.JAVA_INT, features.length);
        for (int i = 0; i < features.length; i++) {
            data.setAtIndex(ValueLayout.JAVA_INT, i, features[i].value());
        }
        WGPUSupportedInstanceFeatures.features(structPtr, data);
        WGPUSupportedInstanceFeatures.featureCount(structPtr, features.length);
    }

}
