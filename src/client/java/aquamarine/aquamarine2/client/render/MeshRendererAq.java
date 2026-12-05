package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.gl.GpuSampler;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.OptionalInt;

/**
 * Executes one mesh draw inside its own render pass.
 * Mirrors the proven pattern used by modern Fabric clients on 1.21.6+.
 */
public final class MeshRendererAq {
    private static final MeshRendererAq INSTANCE = new MeshRendererAq();
    private static boolean taken;

    private GpuTextureView colorAttachment;
    private RenderPipeline pipeline;
    private MeshBuilderAq mesh;
    private GpuBuffer rawVertices;
    private GpuBuffer rawIndices;
    private int rawIndexCount;
    private final Map<String, GpuBufferSlice> uniforms = new LinkedHashMap<>();
    private final Map<String, TextureSampler> samplers = new LinkedHashMap<>();

    private record TextureSampler(GpuTextureView view, GpuSampler sampler) {
    }

    private MeshRendererAq() {
    }

    public static MeshRendererAq begin() {
        if (taken) throw new IllegalStateException("Previous MeshRendererAq was not ended");
        taken = true;
        INSTANCE.colorAttachment = null;
        INSTANCE.pipeline = null;
        INSTANCE.mesh = null;
        INSTANCE.rawVertices = null;
        INSTANCE.rawIndices = null;
        INSTANCE.rawIndexCount = 0;
        INSTANCE.uniforms.clear();
        INSTANCE.samplers.clear();
        return INSTANCE;
    }

    public MeshRendererAq target(GpuTextureView color) {
        this.colorAttachment = color;
        return this;
    }

    public MeshRendererAq pipeline(RenderPipeline pipeline) {
        this.pipeline = pipeline;
        return this;
    }

    public MeshRendererAq mesh(MeshBuilderAq mesh) {
        this.mesh = mesh;
        return this;
    }

    /** Draws a pre-uploaded buffer pair (used for the shared fullscreen quad). */
    public MeshRendererAq mesh(GpuBuffer vertices, GpuBuffer indices, int indexCount) {
        this.rawVertices = vertices;
        this.rawIndices = indices;
        this.rawIndexCount = indexCount;
        return this;
    }

    public MeshRendererAq uniform(String name, GpuBufferSlice slice) {
        if (slice != null) uniforms.put(name, slice);
        return this;
    }

    public MeshRendererAq sampler(String name, GpuTextureView view, GpuSampler sampler) {
        if (name != null && view != null && sampler != null) {
            samplers.put(name, new TextureSampler(view, sampler));
        }
        return this;
    }

    public void end() {
        try {
            GpuBuffer vertexBuffer = rawVertices;
            GpuBuffer indexBuffer = rawIndices;
            int indexCount = rawIndexCount;

            if (mesh != null) {
                if (mesh.isBuilding()) mesh.end();
                if (!mesh.isEmpty()) {
                    vertexBuffer = mesh.uploadVertexBuffer();
                    indexBuffer = mesh.uploadIndexBuffer();
                    indexCount = mesh.getIndexCount();
                } else {
                    vertexBuffer = null;
                }
            }

            if (vertexBuffer == null || indexBuffer == null || indexCount <= 0) return;

            RenderPass pass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(
                () -> "Aquamarine draw", colorAttachment, OptionalInt.empty());

            try {
                pass.setPipeline(pipeline);

                for (var entry : uniforms.entrySet()) {
                    pass.setUniform(entry.getKey(), entry.getValue());
                }

                for (var entry : samplers.entrySet()) {
                    pass.bindTexture(entry.getKey(), entry.getValue().view(), entry.getValue().sampler());
                }

                pass.setVertexBuffer(0, vertexBuffer);
                pass.setIndexBuffer(indexBuffer, VertexFormat.IndexType.INT);
                pass.drawIndexed(0, 0, indexCount, 1);
            } finally {
                pass.close();
            }
        } finally {
            colorAttachment = null;
            pipeline = null;
            mesh = null;
            rawVertices = null;
            rawIndices = null;
            rawIndexCount = 0;
            uniforms.clear();
            samplers.clear();
            taken = false;
        }
    }
}
