package org.webgpu.impl.util;

import java.lang.foreign.MemorySegment;
import java.util.Optional;

import org.webgpu.api.ChainedStruct;
import org.webgpu.api.CompatibilityModeLimits;
import org.webgpu.api.Extensionable;
import org.webgpu.api.ExternalTextureBindingEntry;
import org.webgpu.api.ExternalTextureBindingLayout;
import org.webgpu.api.RenderPassMaxDrawCount;
import org.webgpu.api.RequestAdapterWebXROptions;
import org.webgpu.api.SType;
import org.webgpu.api.ShaderSourceSPIRV;
import org.webgpu.api.ShaderSourceWGSL;
import org.webgpu.api.SurfaceColorManagement;
import org.webgpu.api.SurfaceSourceAndroidNativeWindow;
import org.webgpu.api.SurfaceSourceMetalLayer;
import org.webgpu.api.SurfaceSourceWaylandSurface;
import org.webgpu.api.SurfaceSourceWindowsHWND;
import org.webgpu.api.SurfaceSourceXCBWindow;
import org.webgpu.api.SurfaceSourceXlibWindow;
import org.webgpu.api.TextureBindingViewDimension;
import org.webgpu.api.TextureComponentSwizzleDescriptor;
import org.webgpu.api.WGPUStruct;
import org.webgpu.panama.WGPUChainedStruct;
import org.webgpu.panama.WGPUCompatibilityModeLimits;
import org.webgpu.panama.WGPUExternalTextureBindingEntry;
import org.webgpu.panama.WGPUExternalTextureBindingLayout;
import org.webgpu.panama.WGPURenderPassMaxDrawCount;
import org.webgpu.panama.WGPURequestAdapterWebXROptions;
import org.webgpu.panama.WGPUShaderSourceSPIRV;
import org.webgpu.panama.WGPUShaderSourceWGSL;
import org.webgpu.panama.WGPUSurfaceColorManagement;
import org.webgpu.panama.WGPUSurfaceSourceAndroidNativeWindow;
import org.webgpu.panama.WGPUSurfaceSourceMetalLayer;
import org.webgpu.panama.WGPUSurfaceSourceWaylandSurface;
import org.webgpu.panama.WGPUSurfaceSourceWindowsHWND;
import org.webgpu.panama.WGPUSurfaceSourceXCBWindow;
import org.webgpu.panama.WGPUSurfaceSourceXlibWindow;
import org.webgpu.panama.WGPUTextureBindingViewDimension;
import org.webgpu.panama.WGPUTextureComponentSwizzleDescriptor;

public final class ChainedStructMapper {
    private ChainedStructMapper() {
    }

    public static Optional<ChainedStruct<?>> map(MemorySegment address) {
        if (address.equals(MemorySegment.NULL)) {
            return Optional.empty();
        }

        MemorySegment header = address.reinterpret(WGPUChainedStruct.sizeof());
        int value = WGPUChainedStruct.sType(header);
        SType type = null;
        for (SType candidate : SType.values()) {
            if (candidate.value() == value) {
                type = candidate;
                break;
            }
        }
        if (type == null) {
            throw new IllegalArgumentException("Unknown chained struct sType: " + value);
        }

        return Optional.of(switch (type) {
            case SHADER_SOURCE_SPIRV -> wrap(address, type, ShaderSourceSPIRV.class, WGPUShaderSourceSPIRV.sizeof());
            case SHADER_SOURCE_WGSL -> wrap(address, type, ShaderSourceWGSL.class, WGPUShaderSourceWGSL.sizeof());
            case RENDER_PASS_MAX_DRAW_COUNT ->
                wrap(address, type, RenderPassMaxDrawCount.class, WGPURenderPassMaxDrawCount.sizeof());
            case SURFACE_SOURCE_METAL_LAYER ->
                wrap(address, type, SurfaceSourceMetalLayer.class, WGPUSurfaceSourceMetalLayer.sizeof());
            case SURFACE_SOURCE_WINDOWS_HWND ->
                wrap(address, type, SurfaceSourceWindowsHWND.class, WGPUSurfaceSourceWindowsHWND.sizeof());
            case SURFACE_SOURCE_XLIB_WINDOW ->
                wrap(address, type, SurfaceSourceXlibWindow.class, WGPUSurfaceSourceXlibWindow.sizeof());
            case SURFACE_SOURCE_WAYLAND_SURFACE ->
                wrap(address, type, SurfaceSourceWaylandSurface.class, WGPUSurfaceSourceWaylandSurface.sizeof());
            case SURFACE_SOURCE_ANDROID_NATIVE_WINDOW ->
                wrap(address, type, SurfaceSourceAndroidNativeWindow.class, WGPUSurfaceSourceAndroidNativeWindow.sizeof());
            case SURFACE_SOURCE_XCB_WINDOW ->
                wrap(address, type, SurfaceSourceXCBWindow.class, WGPUSurfaceSourceXCBWindow.sizeof());
            case SURFACE_COLOR_MANAGEMENT ->
                wrap(address, type, SurfaceColorManagement.class, WGPUSurfaceColorManagement.sizeof());
            case REQUEST_ADAPTER_WEBXR_OPTIONS ->
                wrap(address, type, RequestAdapterWebXROptions.class, WGPURequestAdapterWebXROptions.sizeof());
            case TEXTURE_COMPONENT_SWIZZLE_DESCRIPTOR ->
                wrap(address, type, TextureComponentSwizzleDescriptor.class, WGPUTextureComponentSwizzleDescriptor.sizeof());
            case EXTERNAL_TEXTURE_BINDING_LAYOUT ->
                wrap(address, type, ExternalTextureBindingLayout.class, WGPUExternalTextureBindingLayout.sizeof());
            case EXTERNAL_TEXTURE_BINDING_ENTRY ->
                wrap(address, type, ExternalTextureBindingEntry.class, WGPUExternalTextureBindingEntry.sizeof());
            case COMPATIBILITY_MODE_LIMITS ->
                wrap(address, type, CompatibilityModeLimits.class, WGPUCompatibilityModeLimits.sizeof());
            case TEXTURE_BINDING_VIEW_DIMENSION ->
                wrap(address, type, TextureBindingViewDimension.class, WGPUTextureBindingViewDimension.sizeof());
            case NULL -> throw new IllegalArgumentException("Non-null chained struct has NULL sType");
        });
    }

    private static <T extends Extensionable & WGPUStruct> ChainedStruct<T> wrap(
            MemorySegment address, SType type, Class<T> structType, long size) {
        return new ChainedStruct<>(StructTools.placeSegment(address.reinterpret(size), structType), type);
    }
}
