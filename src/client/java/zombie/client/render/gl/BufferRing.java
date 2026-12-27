package zombie.client.render.gl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/**
 * A ring of GPU buffers that are filled one after the other. Our renderer flushes several times a frame (the HUD
 * under the vanilla GUI, the screens over it, the blur chain, the phone display) and used to rewrite one shared
 * buffer for each of them. On some drivers an update of a buffer that an earlier draw of the same frame still
 * reads is not ordered behind that draw: the HUD then came out with the vertices or uniforms of a later pass and
 * blinked out for a frame now and then. Here a buffer is only written again after the whole ring went round, many
 * flushes (several frames) later, when nothing can still be reading it. Replaced buffers are retired for one full
 * ring rotation so in-flight GPU draws never read freed storage.
 */
public final class BufferRing {
    private final String label;
    private final int usage;
    private final GpuBuffer[] buffers;
    private final List<Retired> retired = new ArrayList<>();
    private int next;
    private long seq;

    private record Retired(GpuBuffer buffer, long retireSeq) {
    }

    public BufferRing(String label, int usage, int size) {
        this.label = label;
        this.usage = usage | GpuBuffer.USAGE_COPY_DST;
        this.buffers = new GpuBuffer[Math.max(16, size)];
    }

    /** Uploads {@code data} (position to limit) into the next buffer of the ring and returns that buffer. */
    public GpuBuffer upload(ByteBuffer data) {
        long nowSeq = ++seq;
        if (!retired.isEmpty()) {
            retired.removeIf(r -> {
                if (nowSeq - r.retireSeq >= buffers.length) {
                    if (!r.buffer.isClosed()) {
                        r.buffer.close();
                    }
                    return true;
                }
                return false;
            });
        }
        int i = next;
        next = (next + 1) % buffers.length;
        int length = data.remaining();
        GpuDevice device = RenderSystem.getDevice();
        GpuBuffer buffer = buffers[i];
        if (buffer == null || buffer.isClosed() || buffer.size() < length) {
            if (buffer != null && !buffer.isClosed()) {
                retired.add(new Retired(buffer, nowSeq));
            }
            long capacity = Math.max(1024L, Long.highestOneBit(Math.max(1, length - 1)) << 1);
            buffer = device.createBuffer(() -> label, usage, capacity);
            buffers[i] = buffer;
        }
        device.createCommandEncoder().writeToBuffer(buffer.slice(0L, length), data);
        return buffer;
    }

    /** Uploads {@code data} and returns the slice holding it. */
    public GpuBufferSlice uploadSlice(ByteBuffer data) {
        int length = data.remaining();
        return upload(data).slice(0L, length);
    }
}
