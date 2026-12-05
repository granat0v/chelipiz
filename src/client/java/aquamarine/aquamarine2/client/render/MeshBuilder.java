package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

/**
 * Direct-buffer vertex/index builder, laid out to match the vertex format.
 */
public class MeshBuilder {
    private final VertexFormat format;
    private final int vertexSize;
    private final int primitiveIndicesCount;

    public double alpha = 1;

    private ByteBuffer vertices = null;
    private long verticesPointerStart, verticesPointer;

    private ByteBuffer indices = null;
    private long indicesPointer;

    private int vertexI, indicesCount;

    private boolean building;

    public MeshBuilder(VertexFormat format, VertexFormat.DrawMode drawMode) {
        this.format = format;
        this.vertexSize = format.getVertexSize();
        this.primitiveIndicesCount = drawMode.firstVertexCount;
    }

    public MeshBuilder(RenderPipeline pipelineHolder) {
        this(pipelineHolder.getVertexFormat(), pipelineHolder.getVertexFormatMode());
    }

    public MeshBuilder(VertexFormat format, VertexFormat.DrawMode drawMode, int vertexCount, int indexCount) {
        this(format, drawMode);
        allocateBuffers(vertexCount, indexCount);
    }

    public void begin() {
        if (building) throw new IllegalStateException("MeshBuilder.begin() called while already building.");

        verticesPointer = verticesPointerStart;
        vertexI = 0;
        indicesCount = 0;
        building = true;
    }

    public MeshBuilder vec2(double x, double y) {
        long p = verticesPointer;
        MemoryUtil.memPutFloat(p, (float) x);
        MemoryUtil.memPutFloat(p + 4, (float) y);
        verticesPointer += 8;
        return this;
    }

    public MeshBuilder vec4(double a, double b, double c, double d) {
        long p = verticesPointer;
        MemoryUtil.memPutFloat(p, (float) a);
        MemoryUtil.memPutFloat(p + 4, (float) b);
        MemoryUtil.memPutFloat(p + 8, (float) c);
        MemoryUtil.memPutFloat(p + 12, (float) d);
        verticesPointer += 16;
        return this;
    }

    public MeshBuilder color(int r, int g, int b, int a) {
        long p = verticesPointer;
        MemoryUtil.memPutByte(p, (byte) r);
        MemoryUtil.memPutByte(p + 1, (byte) g);
        MemoryUtil.memPutByte(p + 2, (byte) b);
        MemoryUtil.memPutByte(p + 3, (byte) (a * (float) alpha));
        verticesPointer += 4;
        return this;
    }

    public MeshBuilder color(aquamarine.aquamarine2.client.util.Color c) {
        return color(c.r, c.g, c.b, c.a);
    }

    public int next() {
        return vertexI++;
    }

    public void line(int i1, int i2) {
        long p = indicesPointer + indicesCount * 4L;
        MemoryUtil.memPutInt(p, i1);
        MemoryUtil.memPutInt(p + 4, i2);
        indicesCount += 2;
    }

    public void tri(int i1, int i2, int i3) {
        long p = indicesPointer + indicesCount * 4L;
        MemoryUtil.memPutInt(p, i1);
        MemoryUtil.memPutInt(p + 4, i2);
        MemoryUtil.memPutInt(p + 8, i3);
        indicesCount += 3;
    }

    public void quad(int i1, int i2, int i3, int i4) {
        long p = indicesPointer + indicesCount * 4L;
        MemoryUtil.memPutInt(p, i1);
        MemoryUtil.memPutInt(p + 4, i2);
        MemoryUtil.memPutInt(p + 8, i3);
        MemoryUtil.memPutInt(p + 12, i3);
        MemoryUtil.memPutInt(p + 16, i4);
        MemoryUtil.memPutInt(p + 20, i1);
        indicesCount += 6;
    }

    public void ensureQuadCapacity() {
        ensureCapacity(4, 6);
    }

    public void ensureTriCapacity() {
        ensureCapacity(3, 3);
    }

    public void ensureCapacity(int vertexCount, int indexCount) {
        if (vertices == null || indices == null) {
            allocateBuffers(256 * 4, 512 * 4);
        }

        if ((vertexI + vertexCount) * vertexSize >= vertices.capacity()) {
            int offset = getVerticesOffset();
            int newSize = Math.max(vertices.capacity() * 2, vertices.capacity() + vertexCount * vertexSize);
            ByteBuffer newVertices = BufferUtils.createByteBuffer(newSize);
            MemoryUtil.memCopy(MemoryUtil.memAddress0(vertices), MemoryUtil.memAddress0(newVertices), offset);

            vertices = newVertices;
            verticesPointerStart = MemoryUtil.memAddress0(vertices);
            verticesPointer = verticesPointerStart + offset;
        }

        if ((indicesCount + indexCount) * 4 >= indices.capacity()) {
            int newSize = Math.max(indices.capacity() * 2, indices.capacity() + indexCount * 4);
            ByteBuffer newIndices = BufferUtils.createByteBuffer(newSize);
            MemoryUtil.memCopy(MemoryUtil.memAddress0(indices), MemoryUtil.memAddress0(newIndices), indicesCount * 4L);

            indices = newIndices;
            indicesPointer = MemoryUtil.memAddress0(indices);
        }
    }

    private void allocateBuffers(int vertexCount, int indexCount) {
        vertices = BufferUtils.createByteBuffer(vertexSize * vertexCount);
        verticesPointer = verticesPointerStart = MemoryUtil.memAddress0(vertices);

        indices = BufferUtils.createByteBuffer(indexCount * 4);
        indicesPointer = MemoryUtil.memAddress0(indices);
    }

    public void end() {
        if (!building) throw new IllegalStateException("MeshBuilder.end() called while not building.");
        building = false;
    }

    public boolean isBuilding() {
        return building;
    }

    public GpuBuffer getVertexBuffer() {
        vertices.limit(getVerticesOffset());
        return format.uploadImmediateVertexBuffer(vertices);
    }

    public GpuBuffer getIndexBuffer() {
        indices.limit(indicesCount * 4);
        return format.uploadImmediateIndexBuffer(indices);
    }

    public int getIndicesCount() {
        return indicesCount;
    }

    private int getVerticesOffset() {
        return (int) (verticesPointer - verticesPointerStart);
    }
}
