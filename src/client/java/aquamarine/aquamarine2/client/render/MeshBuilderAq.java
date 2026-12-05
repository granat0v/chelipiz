package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import org.lwjgl.BufferUtils;

import java.nio.ByteBuffer;

import static org.lwjgl.system.MemoryUtil.memAddress0;
import static org.lwjgl.system.MemoryUtil.memCopy;
import static org.lwjgl.system.MemoryUtil.memPutByte;
import static org.lwjgl.system.MemoryUtil.memPutFloat;
import static org.lwjgl.system.MemoryUtil.memPutInt;

/**
 * Immediate-mode CPU vertex builder (same approach as modern clients such as Meteor).
 * Vertices are written into a direct ByteBuffer and uploaded on {@link #end()}.
 */
public final class MeshBuilderAq {
    private final VertexFormat format;
    private final int vertexSize;
    private final int verticesPerPrimitive;

    private ByteBuffer vertices;
    private ByteBuffer indices;
    private long verticesStart;
    private long verticesPointer;
    private long indicesPointer;

    private int vertexCount;
    private int indexCount;
    private boolean building;

    public MeshBuilderAq(VertexFormat format, VertexFormat.DrawMode drawMode) {
        this.format = format;
        this.vertexSize = format.getVertexSize();
        this.verticesPerPrimitive = drawMode.firstVertexCount;
    }

    public void begin() {
        if (building) throw new IllegalStateException("MeshBuilder.begin() called while already building");
        if (vertices == null) allocate(256 * 4, 512 * 4);

        verticesPointer = verticesStart;
        vertexCount = 0;
        indexCount = 0;
        building = true;
    }

    public MeshBuilderAq pos(double x, double y) {
        ensureVertexCapacity(1);
        memPutFloat(verticesPointer, (float) x);
        memPutFloat(verticesPointer + 4, (float) y);
        verticesPointer += 8;
        return this;
    }

    public MeshBuilderAq uv(double u, double v) {
        memPutFloat(verticesPointer, (float) u);
        memPutFloat(verticesPointer + 4, (float) v);
        verticesPointer += 8;
        return this;
    }

    /** Writes an ARGB color as 4 unsigned bytes (R, G, B, A). */
    public MeshBuilderAq color(int argb) {
        memPutByte(verticesPointer, (byte) ((argb >> 16) & 0xFF));
        memPutByte(verticesPointer + 1, (byte) ((argb >> 8) & 0xFF));
        memPutByte(verticesPointer + 2, (byte) (argb & 0xFF));
        memPutByte(verticesPointer + 3, (byte) ((argb >>> 24) & 0xFF));
        verticesPointer += 4;
        return this;
    }

    public MeshBuilderAq shape(float width, float height, float radius, float stroke) {
        memPutFloat(verticesPointer, width);
        memPutFloat(verticesPointer + 4, height);
        memPutFloat(verticesPointer + 8, radius);
        memPutFloat(verticesPointer + 12, stroke);
        verticesPointer += 16;
        return this;
    }

    public MeshBuilderAq params(float mode, float glow, float phase, float intensity) {
        memPutFloat(verticesPointer, mode);
        memPutFloat(verticesPointer + 4, glow);
        memPutFloat(verticesPointer + 8, phase);
        memPutFloat(verticesPointer + 12, intensity);
        verticesPointer += 16;
        return this;
    }

    public int next() {
        return vertexCount++;
    }

    public void quad(int i1, int i2, int i3, int i4) {
        ensureIndexCapacity(6);
        long p = indicesPointer + indexCount * 4L;
        memPutInt(p, i1);
        memPutInt(p + 4, i2);
        memPutInt(p + 8, i3);
        memPutInt(p + 12, i1);
        memPutInt(p + 16, i3);
        memPutInt(p + 20, i4);
        indexCount += 6;
    }

    public void ensureQuadCapacity() {
        ensureVertexCapacity(4);
        ensureIndexCapacity(6);
    }

    public void ensureVertexCapacity(int count) {
        if (vertices == null) allocate(256 * 4, 512 * 4);

        int offset = (int) (verticesPointer - verticesStart);
        if (offset + count * vertexSize >= vertices.capacity()) {
            int newSize = Math.max(vertices.capacity() * 2, offset + count * vertexSize + 1024);
            ByteBuffer newVertices = BufferUtils.createByteBuffer(newSize);
            memCopy(memAddress0(vertices), memAddress0(newVertices), offset);
            vertices = newVertices;
            verticesStart = memAddress0(vertices);
            verticesPointer = verticesStart + offset;
        }
    }

    public void ensureIndexCapacity(int count) {
        if (indices == null) allocate(256 * 4, 512 * 4);

        if ((indexCount + count) * 4 >= indices.capacity()) {
            int newSize = Math.max(indices.capacity() * 2, (indexCount + count) * 4 + 1024);
            ByteBuffer newIndices = BufferUtils.createByteBuffer(newSize);
            memCopy(memAddress0(indices), memAddress0(newIndices), indexCount * 4L);
            indices = newIndices;
            indicesPointer = memAddress0(indices);
        }
    }

    private void allocate(int vertexBytes, int indexBytes) {
        vertices = BufferUtils.createByteBuffer(vertexBytes);
        verticesStart = memAddress0(vertices);
        verticesPointer = verticesStart;

        indices = BufferUtils.createByteBuffer(indexBytes);
        indicesPointer = memAddress0(indices);
    }

    public void end() {
        if (!building) throw new IllegalStateException("MeshBuilder.end() called without begin()");
        building = false;
    }

    public boolean isBuilding() {
        return building;
    }

    public boolean isEmpty() {
        return indexCount == 0;
    }

    public int getIndexCount() {
        return indexCount;
    }

    public GpuBuffer uploadVertexBuffer() {
        vertices.limit((int) (verticesPointer - verticesStart));
        vertices.position(0);
        return format.uploadImmediateVertexBuffer(vertices);
    }

    public GpuBuffer uploadIndexBuffer() {
        indices.limit(indexCount * 4);
        indices.position(0);
        return format.uploadImmediateIndexBuffer(indices);
    }

    public int getVerticesPerPrimitive() {
        return verticesPerPrimitive;
    }
}
