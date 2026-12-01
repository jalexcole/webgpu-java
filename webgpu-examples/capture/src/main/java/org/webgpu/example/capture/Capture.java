package org.webgpu.example.capture;

import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.image.BufferedImage;

import org.webgpu.api.Adapter;
import org.webgpu.api.Buffer;
import org.webgpu.api.BufferDescriptor;
import org.webgpu.api.BufferUsage;
import org.webgpu.api.Color;
import org.webgpu.api.CommandBuffer;
import org.webgpu.api.CommandBufferDescriptor;
import org.webgpu.api.CommandEncoderDescriptor;
import org.webgpu.api.Device;
import org.webgpu.api.DeviceDescriptor;
import org.webgpu.api.Extent3D;
import org.webgpu.api.InstanceDescriptor;
import org.webgpu.api.LoadOp;
import org.webgpu.api.MapAsyncStatus;
import org.webgpu.api.MapMode;
import org.webgpu.api.Origin3D;
import org.webgpu.api.Queue;
import org.webgpu.api.RenderPassColorAttachment;
import org.webgpu.api.RenderPassDescriptor;
import org.webgpu.api.RenderPassEncoder;
import org.webgpu.api.RequestAdapter;
import org.webgpu.api.RequestAdapterOptions;
import org.webgpu.api.RequestAdapterStatus;
import org.webgpu.api.RequestDevice;
import org.webgpu.api.RequestDeviceStatus;
import org.webgpu.api.StoreOp;
import org.webgpu.api.TexelCopyBufferInfo;
import org.webgpu.api.TexelCopyBufferLayout;
import org.webgpu.api.TexelCopyTextureInfo;
import org.webgpu.api.Texture;
import org.webgpu.api.TextureAspect;
import org.webgpu.api.TextureDescriptor;
import org.webgpu.api.TextureDimension;
import org.webgpu.api.TextureFormat;
import org.webgpu.api.TextureUsage;
import org.webgpu.api.TextureView;
import org.webgpu.api.TextureViewDescriptor;
import org.webgpu.api.WGPU;

public class Capture {
    private static final int IMAGE_WIDTH = 100;
    private static final int IMAGE_HEIGHT = 200;
    private static final int COPY_BYTES_PER_ROW_ALIGNMENT = 256;

    static void handle_request_adapter(RequestAdapterStatus status,
            Adapter adapter, String message,
            MemorySegment userdata1, MemorySegment userdata2) {
        // UNUSED(status)
        // UNUSED(message)
        // UNUSED(userdata2)
        // *(WGPUAdapter *)userdata1 = adapter;
    }

    static void handle_request_device(RequestDeviceStatus status,
            Device device, String message,
            MemorySegment userdata1, MemorySegment userdata2) {
        // UNUSED(status)
        // UNUSED(message)
        // UNUSED(userdata2)
        // *(WGPUDevice *)userdata1 = device;
    }

    static void handle_buffer_map(MapAsyncStatus status,
            String message,
            MemorySegment userdata1, MemorySegment userdata2) {
        // UNUSED(message)
        // UNUSED(userdata1)
        // UNUSED(userdata2)
        // printf(LOG_PREFIX " buffer_map status=%#.8x\n", status);
    }

    //
    // ```c typedef struct BufferDimensions {
    /// size_t width;
    /// size_t height;
    /// size_t unpadded_bytes_per_row;
    /// size_t padded_bytes_per_row;
    /// } BufferDimensions;
    /// ```
    private record BufferDimensions(int width, int height, int unpaddedBytesPerRow, int paddedBytesPerRow) {
    }

    static void buffer_dimensions_init(BufferDimensions r, int width,
            int height) {
        // assert(r);

        // const size_t bytes_per_pixel = sizeof(uint32_t);
        // const size_t unpadded_bytes_per_row = width * bytes_per_pixel;
        // const size_t padded_bytes_per_row_padding =
        // (COPY_BYTES_PER_ROW_ALIGNMENT -
        // unpadded_bytes_per_row % COPY_BYTES_PER_ROW_ALIGNMENT) %
        // COPY_BYTES_PER_ROW_ALIGNMENT;
        // const size_t padded_bytes_per_row =
        // unpadded_bytes_per_row + padded_bytes_per_row_padding;

        // r->width = width;
        // r->height = height;
        // r->unpadded_bytes_per_row = unpadded_bytes_per_row;
        // r->padded_bytes_per_row = padded_bytes_per_row;
    }

    public static void main(String... args) {

        var instance = WGPU.createInstance(new InstanceDescriptor());

        // frmwrk_setup_logging(WGPULogLevel_Warn);

        // WGPUInstance instance = wgpuCreateInstance(NULL);
        // assert(instance);

        // WGPUAdapter adapter = NULL;
        AtomicReference<Adapter> adapterReference = new AtomicReference<>(null);
        // wgpuInstanceRequestAdapter(instance, NULL,
        // (const WGPURequestAdapterCallbackInfo){
        // .callback = handle_request_adapter,
        // .userdata1 = &adapter
        // });
        // assert(adapter);

        instance.requestAdapter(new RequestAdapter() {

            @Override
            public void apply(RequestAdapterStatus status, Adapter adapter, String message) {
                if (status == RequestAdapterStatus.SUCCESS) {
                    adapterReference.set(adapter);
                } else {
                    System.err.println("Failed to request adapter: " + message);
                }
            }

        }, new RequestAdapterOptions());

        var deviceHolder = new AtomicReference<Device>(null);

        adapterReference.get().requestDevice(new RequestDevice() {

            @Override
            public void apply(RequestDeviceStatus status, Device device, String message) {
                if (status == RequestDeviceStatus.SUCCESS) {
                    System.out.println("Device requested successfully");
                    deviceHolder.set(device);
                } else {
                    System.err.println("Failed to request device: " + message);
                }
            }

        }, new DeviceDescriptor());

        var device = deviceHolder.get();

        // WGPUDevice device = NULL;
        // wgpuAdapterRequestDevice(adapter, NULL,
        // (const WGPURequestDeviceCallbackInfo){
        // .callback = handle_request_device,
        // .userdata1 = &device
        // });
        // assert(device);

        Queue queue = device.getQueue();
        // WGPUQueue queue = wgpuDeviceGetQueue(device);
        // assert(queue);

        // BufferDimensions buffer_dimensions = {0};
        // buffer_dimensions_init(&buffer_dimensions, IMAGE_WIDTH, IMAGE_HEIGHT);
        int unpaddedBytesPerRow = IMAGE_WIDTH * 4;
        int paddedBytesPerRow = (unpaddedBytesPerRow + COPY_BYTES_PER_ROW_ALIGNMENT - 1)
                / COPY_BYTES_PER_ROW_ALIGNMENT * COPY_BYTES_PER_ROW_ALIGNMENT;
        long buffer_size = (long) paddedBytesPerRow * IMAGE_HEIGHT;
        // const size_t buffer_size =
        // (buffer_dimensions.padded_bytes_per_row * buffer_dimensions.height);

        BufferDescriptor bufferDescriptor = new BufferDescriptor();
        bufferDescriptor.label("output_buffer");
        bufferDescriptor.size(buffer_size);
        bufferDescriptor.usage(Set.of(BufferUsage.MAP_READ, BufferUsage.COPY_DST));
        bufferDescriptor.mappedAtCreation(false);

        Buffer outputBuffer = device.createBuffer(bufferDescriptor);

        // WGPUBuffer output_buffer = wgpuDeviceCreateBuffer(
        // device, &(const WGPUBufferDescriptor){
        // .label = {"output_buffer", WGPU_STRLEN},
        // .size = buffer_size,
        // .usage = WGPUBufferUsage_MapRead | WGPUBufferUsage_CopyDst,
        // .mappedAtCreation = false,
        // });
        // assert(output_buffer);

        Extent3D textureExtent = new Extent3D();
        textureExtent.width(IMAGE_WIDTH);
        textureExtent.height(IMAGE_HEIGHT);
        textureExtent.depthOrArrayLayers(1);

        // const WGPUExtent3D texture_extent = (const WGPUExtent3D){
        // .width = buffer_dimensions.width,
        // .height = buffer_dimensions.height,
        // .depthOrArrayLayers = 1,
        // };

        TextureDescriptor textureDescriptor = new TextureDescriptor();
        textureDescriptor.label("texture");
        textureDescriptor.size(textureExtent);
        textureDescriptor.mipLevelCount(1);
        textureDescriptor.sampleCount(1);
        textureDescriptor.dimension(TextureDimension.TWO_D);
        textureDescriptor.format(TextureFormat.RGBA8_UNORM_SRGB);
        textureDescriptor.usage(Set.of(TextureUsage.RENDER_ATTACHMENT, TextureUsage.COPY_SRC));

        Texture texture = device.createTexture(textureDescriptor);

        // WGPUTexture texture = wgpuDeviceCreateTexture(
        // device,
        // &(const WGPUTextureDescriptor){
        // .label = {"texture", WGPU_STRLEN},
        // .size = texture_extent,
        // .mipLevelCount = 1,
        // .sampleCount = 1,
        // .dimension = WGPUTextureDimension_2D,
        // .format = WGPUTextureFormat_RGBA8UnormSrgb,
        // .usage = WGPUTextureUsage_RenderAttachment | WGPUTextureUsage_CopySrc,
        // });
        // assert(texture);
        // WGPUTextureView texture_view = wgpuTextureCreateView(texture, NULL);
        // assert(texture_view);

        TextureViewDescriptor textureViewDescriptor = new TextureViewDescriptor();
        textureViewDescriptor.mipLevelCount(1);
        textureViewDescriptor.arrayLayerCount(1);
        TextureView textureView = texture.createView(textureViewDescriptor);

        // WGPUCommandEncoder command_encoder = wgpuDeviceCreateCommandEncoder(
        // device, &(const WGPUCommandEncoderDescriptor){
        // .label = {"command_encoder", WGPU_STRLEN},
        // });
        // assert(command_encoder);

        var commandEncoderDescriptor = new CommandEncoderDescriptor();
        commandEncoderDescriptor.label("command_encoder");

        var commandEncoder = device.createCommandEncoder(commandEncoderDescriptor);

        Color color = new Color();
        color.r(1);
        color.g(0);
        color.b(0);
        color.a(1);

        RenderPassDescriptor renderPassDescriptor = new RenderPassDescriptor();
        RenderPassColorAttachment colorAttachment = new RenderPassColorAttachment();
        colorAttachment.view(textureView);
        colorAttachment.loadOp(LoadOp.CLEAR);
        colorAttachment.storeOp(StoreOp.STORE);
        colorAttachment.clearValue(color);
        renderPassDescriptor.colorAttachments(new RenderPassColorAttachment[] { colorAttachment });

        RenderPassEncoder renderPassEncoder = commandEncoder.beginRenderPass(renderPassDescriptor);

        // WGPURenderPassEncoder render_pass_encoder =
        // wgpuCommandEncoderBeginRenderPass(
        // command_encoder, &(const WGPURenderPassDescriptor){
        // .label = {"rende_pass_encoder", WGPU_STRLEN},
        // .colorAttachmentCount = 1,
        // .colorAttachments =
        // (const WGPURenderPassColorAttachment[]){
        // (const WGPURenderPassColorAttachment){
        // .view = texture_view,
        // .loadOp = WGPULoadOp_Clear,
        // .storeOp = WGPUStoreOp_Store,
        // .depthSlice = WGPU_DEPTH_SLICE_UNDEFINED,
        // .clearValue =
        // (const WGPUColor){
        // .r = 1,
        // .g = 0,
        // .b = 0,
        // .a = 1,
        // },
        // },
        // },
        // });
        // assert(render_pass_encoder);

        renderPassEncoder.end();

        // wgpuRenderPassEncoderEnd(render_pass_encoder);
        // wgpuRenderPassEncoderRelease(render_pass_encoder);
        var origin3D = new Origin3D();

        TexelCopyTextureInfo texelCopyTextureInfo = new TexelCopyTextureInfo();
        texelCopyTextureInfo.texture(texture);
        texelCopyTextureInfo.mipLevel(0);

        origin3D.x(0);
        origin3D.y(0);
        origin3D.z(0);
        texelCopyTextureInfo.origin(origin3D);
        texelCopyTextureInfo.aspect(TextureAspect.ALL);

        TexelCopyBufferInfo texelCopyBufferInfo = new TexelCopyBufferInfo();
        texelCopyBufferInfo.buffer(outputBuffer);

        TexelCopyBufferLayout texelCopyBufferLayout = new TexelCopyBufferLayout();
        texelCopyBufferLayout.offset(0);
        texelCopyBufferLayout.bytesPerRow(paddedBytesPerRow);
        texelCopyBufferLayout.rowsPerImage(IMAGE_HEIGHT);

        texelCopyBufferInfo.layout(texelCopyBufferLayout);

        commandEncoder.copyTextureToBuffer(texelCopyTextureInfo, texelCopyBufferInfo, textureExtent);

        // wgpuCommandEncoderCopyTextureToBuffer(
        // command_encoder,
        // &(const WGPUTexelCopyTextureInfo){
        // .texture = texture,
        // .mipLevel = 0,
        // .origin = (const WGPUOrigin3D){.x = 0, .y = 0, .z = 0},
        // .aspect = WGPUTextureAspect_All,
        // },
        // &(const WGPUTexelCopyBufferInfo){
        // .buffer = output_buffer,
        // .layout =
        // (const WGPUTexelCopyBufferLayout){
        // .offset = 0,
        // .bytesPerRow = buffer_dimensions.padded_bytes_per_row,
        // .rowsPerImage = WGPU_COPY_STRIDE_UNDEFINED,
        // },
        // },
        // &texture_extent);
        CommandBufferDescriptor commandBufferDescriptor = new CommandBufferDescriptor();
        commandBufferDescriptor.label("command_buffer");
        CommandBuffer commandBuffer = commandEncoder.finish(commandBufferDescriptor);
        // WGPUCommandBuffer command_buffer = wgpuCommandEncoderFinish(
        // command_encoder, &(const WGPUCommandBufferDescriptor){
        // .label = {"command_buffer", WGPU_STRLEN},
        // });
        // assert(command_buffer);

        // wgpuQueueSubmit(queue, 1, (const WGPUCommandBuffer[]){command_buffer});
        queue.submit(new CommandBuffer[] { commandBuffer });

        // wgpuBufferMapAsync(output_buffer, WGPUMapMode_Read, 0, buffer_size,
        // (const WGPUBufferMapCallbackInfo){
        // .callback = handle_buffer_map
        // });
        // wgpuDevicePoll(device, true, NULL);

        var mapStatus = new AtomicReference<MapAsyncStatus>(null);
        outputBuffer.mapAsync((status, message) -> mapStatus.set(status), Set.of(MapMode.READ), 0, buffer_size);
        while (mapStatus.get() == null) {
            instance.processEvents();
            Thread.yield();
        }
        if (mapStatus.get() != MapAsyncStatus.SUCCESS) {
            throw new IllegalStateException("Buffer map failed: " + mapStatus.get());
        }

        // uint8_t *buf =
        // (uint8_t *)wgpuBufferGetConstMappedRange(output_buffer, 0, buffer_size);
        // assert(buf);

        var outputBytes = outputBuffer.getMappedRange(0, buffer_size).toArray(ValueLayout.JAVA_BYTE);
        int[] output = new int[IMAGE_WIDTH * IMAGE_HEIGHT];
        for (int y = 0; y < IMAGE_HEIGHT; y++) {
            int sourceRow = y * paddedBytesPerRow;
            int destinationRow = y * IMAGE_WIDTH;
            for (int x = 0; x < IMAGE_WIDTH; x++) {
                int sourcePixel = sourceRow + x * 4;
                int red = Byte.toUnsignedInt(outputBytes[sourcePixel]);
                int green = Byte.toUnsignedInt(outputBytes[sourcePixel + 1]);
                int blue = Byte.toUnsignedInt(outputBytes[sourcePixel + 2]);
                int alpha = Byte.toUnsignedInt(outputBytes[sourcePixel + 3]);
                output[destinationRow + x] = alpha << 24 | red << 16 | green << 8 | blue;
            }
        }
        BufferedImage bImage = new BufferedImage(IMAGE_WIDTH, IMAGE_HEIGHT, BufferedImage.TYPE_INT_ARGB);
        bImage.setRGB(0, 0, IMAGE_WIDTH, IMAGE_HEIGHT, output, 0, IMAGE_WIDTH);

        javax.swing.SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Capture");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new ImagePanel(bImage));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });

        // assert(stbi_write_png("red.png", buffer_dimensions.width,
        // buffer_dimensions.height, 4, buf,
        // buffer_dimensions.padded_bytes_per_row));

        // wgpuBufferUnmap(output_buffer);
        outputBuffer.unmap();
        // wgpuCommandBufferRelease(command_buffer);
        device.destroy();

        // wgpuCommandEncoderRelease(command_encoder);
        // wgpuTextureViewRelease(texture_view);
        // wgpuTextureRelease(texture);
        // wgpuBufferRelease(output_buffer);
        // wgpuQueueRelease(queue);
        // wgpuDeviceRelease(device);
        // wgpuAdapterRelease(adapter);
        // wgpuInstanceRelease(instance);
        // return EXIT_SUCCESS;
    }

    private static class ImagePanel extends JPanel {
        private BufferedImage image;

        public ImagePanel(BufferedImage image) {
            this.image = image;
            setPreferredSize(new java.awt.Dimension(image.getWidth(), image.getHeight()));
        }

        @Override
        protected void paintComponent(java.awt.Graphics g) {
            super.paintComponent(g);
            g.drawImage(image, 0, 0, null);
        }
    }

}
