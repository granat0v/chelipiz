package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;

/** Shared fullscreen quad (-1..1) used by blur and blit passes. */
public final class FullScreenAq {
    public static GpuBuffer vbo;
    public static GpuBuffer ibo;

    private FullScreenAq() {
    }

    private static boolean initialized;

    public static void ensureInit() {
        if (!initialized) init();
    }

    public static void init() {
        if (initialized) return;
        initialized = true;
        MeshBuilderAq mesh = new MeshBuilderAq(VertexFormatsAq.FULLSCREEN, VertexFormat.DrawMode.TRIANGLES);
        mesh.begin();

        int i1 = mesh.pos(-1, -1).next();
        int i2 = mesh.pos(-1, 1).next();
        int i3 = mesh.pos(1, 1).next();
        int i4 = mesh.pos(1, -1).next();
        mesh.quad(i1, i2, i3, i4);

        mesh.end();
        vbo = mesh.uploadVertexBuffer();
        ibo = mesh.uploadIndexBuffer();
    }
}
