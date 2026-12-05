package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.GpuDevice;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.util.math.MathHelper;

import java.nio.ByteBuffer;

/**
 * UBO storage with a constant size, ring-buffered across frames.
 */
public class FixedUniformStorage<T extends DynamicUniformStorage.Uploadable> {
    private final MappableRingBuffer buffer;
    private final int blockSize;
    private final int capacity;
    private int size;

    public FixedUniformStorage(String name, int blockSize, int capacity) {
        GpuDevice device = RenderSystem.getDevice();
        this.blockSize = MathHelper.roundUpToMultiple(blockSize, device.getUniformOffsetAlignment());
        this.capacity = capacity;
        int alignedCapacity = MathHelper.smallestEncompassingPowerOfTwo(capacity);
        this.buffer = new MappableRingBuffer(() -> name + " x" + this.blockSize, 130, this.blockSize * alignedCapacity);
        this.size = 0;
    }

    public GpuBufferSlice write(T value) {
        if (this.size >= this.capacity) {
            throw new IndexOutOfBoundsException("Uniform storage overflow: " + this.size + " >= " + this.capacity);
        }

        int i = this.size * this.blockSize;
        GpuBufferSlice slice = this.buffer.getBlocking().slice(i, this.blockSize);

        try (GpuBuffer.MappedView mappedView = RenderSystem.getDevice()
            .createCommandEncoder()
            .mapBuffer(slice, false, true)) {
            value.write(mappedView.data());
        }

        this.size++;
        return slice;
    }

    public GpuBufferSlice[] writeAll(T[] values) {
        if (this.size + values.length > this.capacity) {
            throw new IndexOutOfBoundsException("Uniform storage overflow");
        }

        int i = this.size * this.blockSize;
        GpuBufferSlice[] slices = new GpuBufferSlice[values.length];
        GpuBuffer ubo = this.buffer.getBlocking();

        try (GpuBuffer.MappedView mappedView = RenderSystem.getDevice()
            .createCommandEncoder()
            .mapBuffer(ubo.slice(i, values.length * this.blockSize), false, true)) {
            ByteBuffer byteBuffer = mappedView.data();

            for (int j = 0; j < values.length; j++) {
                slices[j] = ubo.slice(i + j * this.blockSize, this.blockSize);
                byteBuffer.position(j * this.blockSize);
                values[j].write(byteBuffer);
            }
        }

        this.size += values.length;
        return slices;
    }

    public void clear() {
        this.size = 0;
        this.buffer.rotate();
    }

    public void close() {
        this.buffer.close();
    }
}
