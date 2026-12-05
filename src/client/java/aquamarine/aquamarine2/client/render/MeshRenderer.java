package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.util.Pair;
import org.joml.Matrix4f;

import java.util.HashMap;
import java.util.OptionalInt;

/**
 * Submits a finished mesh to the GPU as a single render pass against the main framebuffer.
 */
public class MeshRenderer {
    private static final Matrix4f IDENTITY = new Matrix4f();

    private RenderPipeline pipeline;
    private GpuTextureView colorAttachment;
    private MeshBuilder mesh;
    private GpuBuffer vertexBuffer;
    private GpuBuffer indexBuffer;
    private Matrix4f projection;
    private int[] scissor;
    private final HashMap<String, GpuBufferSlice> uniforms = new HashMap<>();
    private final HashMap<String, Pair<GpuTextureView, GpuSampler>> samplers = new HashMap<>();

    public static MeshRenderer begin() {
        return new MeshRenderer();
    }

    public MeshRenderer attachments(Framebuffer framebuffer) {
        this.colorAttachment = framebuffer.getColorAttachmentView();
        return this;
    }

    public MeshRenderer attachments(GpuTextureView color) {
        this.colorAttachment = color;
        return this;
    }

    public MeshRenderer pipeline(RenderPipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public MeshRenderer mesh(MeshBuilder mesh) {
        this.mesh = mesh;
        return this;
    }

    public MeshRenderer mesh(GpuBuffer vertices, GpuBuffer indices) {
        this.vertexBuffer = vertices;
        this.indexBuffer = indices;
        return this;
    }

    private static GpuBuffer fullscreenVbo, fullscreenIbo;

    /** Pre-baked fullscreen quad (clip-space -1..1), buffers created once. */
    public MeshRenderer fullscreen() {
        if (fullscreenVbo == null) {
            MeshBuilder m = new MeshBuilder(AquamarineVertexFormats.POS2, VertexFormat.DrawMode.TRIANGLES, 4, 6);
            m.begin();
            m.quad(
                m.vec2(-1, -1).next(),
                m.vec2(-1, 1).next(),
                m.vec2(1, 1).next(),
                m.vec2(1, -1).next()
            );
            m.end();

            fullscreenVbo = m.getVertexBuffer();
            fullscreenIbo = m.getIndexBuffer();
        }

        return this.mesh(fullscreenVbo, fullscreenIbo);
    }

    public MeshRenderer projection(Matrix4f projection) {
        this.projection = projection;
        return this;
    }

    /** Scissor rectangle in scaled UI pixels: {x, y, width, height}. */
    public MeshRenderer scissor(int[] rect) {
        this.scissor = rect;
        return this;
    }

    public MeshRenderer uniform(String name, GpuBufferSlice slice) {
        uniforms.put(name, slice);
        return this;
    }

    public MeshRenderer sampler(String name, GpuTextureView view, GpuSampler sampler) {
        if (name != null && view != null && sampler != null) {
            samplers.put(name, new Pair<>(view, sampler));
        }
        return this;
    }

    public void end() {
        if (mesh != null && mesh.isBuilding()) {
            mesh.end();
        }

        int indexCount = mesh != null ? mesh.getIndicesCount()
            : (int) (indexBuffer != null ? indexBuffer.size() / 4 : -1);

        if (indexCount > 0 && pipeline != null && colorAttachment != null) {
            GpuBuffer vertices = mesh != null ? mesh.getVertexBuffer() : this.vertexBuffer;
            GpuBuffer indices = mesh != null ? mesh.getIndexBuffer() : this.indexBuffer;

            GpuBufferSlice meshData = MeshUniforms.write(
                projection != null ? projection : projectionOf(MinecraftClient.getInstance()),
                IDENTITY,
                (float) (System.nanoTime() / 1.0E9),
                MinecraftClient.getInstance().getWindow().getFramebufferWidth(),
                MinecraftClient.getInstance().getWindow().getFramebufferHeight(),
                (float) MinecraftClient.getInstance().getWindow().getScaleFactor()
            );

            RenderPass pass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(
                () -> "Aquamarine UI", colorAttachment, OptionalInt.empty()
            );

            try {
                pass.setPipeline(pipeline);
                pass.setUniform("MeshData", meshData);

                for (var e : uniforms.entrySet()) {
                    pass.setUniform(e.getKey(), e.getValue());
                }

                for (var e : samplers.entrySet()) {
                    pass.bindTexture(e.getKey(), e.getValue().getLeft(), e.getValue().getRight());
                }

                if (scissor != null) {
                    int[] g = glScissor(scissor);
                    if (g != null) {
                        pass.enableScissor(g[0], g[1], g[2], g[3]);
                    }
                }

                pass.setVertexBuffer(0, vertices);
                pass.setIndexBuffer(indices, VertexFormat.IndexType.INT);
                pass.drawIndexed(0, 0, indexCount, 1);
            } finally {
                pass.close();
            }
        }

        pipeline = null;
        colorAttachment = null;
        mesh = null;
        vertexBuffer = null;
        indexBuffer = null;
        projection = null;
        scissor = null;
        uniforms.clear();
        samplers.clear();
    }

    /** Converts a scaled-UI-pixel rect to GL scissor coordinates (y from bottom, framebuffer px). */
    public static int[] glScissor(int[] rect) {
        var window = MinecraftClient.getInstance().getWindow();
        double scale = window.getScaleFactor();
        int fbW = window.getFramebufferWidth();
        int fbH = window.getFramebufferHeight();

        int x0 = (int) Math.floor(rect[0] * scale);
        int y0 = (int) Math.floor(rect[1] * scale);
        int x1 = (int) Math.ceil((rect[0] + rect[2]) * scale);
        int y1 = (int) Math.ceil((rect[1] + rect[3]) * scale);

        x0 = Math.max(0, Math.min(fbW, x0));
        x1 = Math.max(0, Math.min(fbW, x1));
        y0 = Math.max(0, Math.min(fbH, y0));
        y1 = Math.max(0, Math.min(fbH, y1));

        if (x1 <= x0 || y1 <= y0) return null;

        return new int[]{x0, fbH - y1, x1 - x0, y1 - y0};
    }

    public static Matrix4f projectionOf(MinecraftClient mc) {
        float width = mc.getWindow().getFramebufferWidth();
        float height = mc.getWindow().getFramebufferHeight();
        return new Matrix4f().setOrtho(0f, width, height, 0f, -1000f, 1000f);
    }
}
