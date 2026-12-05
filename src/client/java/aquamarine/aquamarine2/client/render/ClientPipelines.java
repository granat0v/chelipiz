package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SamplerCache;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.OptionalInt;

/**
 * The complete set of custom render pipelines. Shader sources live in
 * {@code assets/aquamarine2/shaders/<name>.vert|.frag}; ids are the full
 * resource path with the mod namespace.
 *
 * <p>Everything is built lazily on first use, when the render device is
 * guaranteed to exist, and precompiled once so shader errors surface early.
 */
public final class ClientPipelines {
    private static final String MOD_ID = "aquamarine2";

    private static final SamplerCache SAMPLERS = RenderSystem.getSamplerCache();

    public static final GpuSampler LINEAR_CLAMP =
        SAMPLERS.get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE,
            FilterMode.LINEAR, FilterMode.LINEAR, false);

    public static final GpuSampler NEAREST_CLAMP =
        SAMPLERS.get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE,
            FilterMode.NEAREST, FilterMode.NEAREST, false);

    // -------------------------------------------------------------- pipelines

    /** Shared MeshData + FrameData uniform blocks for every custom pipeline. */
    private static final RenderPipeline.Snippet MESH_SNIPPET = RenderPipeline.builder()
        .withUniform("MeshData", UniformType.UNIFORM_BUFFER)
        .withUniform("FrameData", UniformType.UNIFORM_BUFFER)
        .buildSnippet();

    public static final RenderPipeline TEXT = RenderPipelines.register(
        RenderPipeline.builder(MESH_SNIPPET)
            .withLocation(id("shaders/text"))
            .withVertexFormat(VertexFormatsAq.TEXT, VertexFormat.DrawMode.TRIANGLES)
            .withVertexShader(id("shaders/text.vert"))
            .withFragmentShader(id("shaders/text.frag"))
            .withSampler("u_Texture")
            .withUniform("MeshData", UniformType.UNIFORM_BUFFER)
            .withUniform("FrameData", UniformType.UNIFORM_BUFFER)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .withBlend(BlendFunction.TRANSLUCENT)
            .build());

    public static final RenderPipeline SDF = RenderPipelines.register(
        RenderPipeline.builder(MESH_SNIPPET)
            .withLocation(id("shaders/sdf"))
            .withVertexFormat(VertexFormatsAq.SDF, VertexFormat.DrawMode.TRIANGLES)
            .withVertexShader(id("shaders/sdf.vert"))
            .withFragmentShader(id("shaders/sdf.frag"))
            .withUniform("MeshData", UniformType.UNIFORM_BUFFER)
            .withUniform("FrameData", UniformType.UNIFORM_BUFFER)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .withBlend(BlendFunction.TRANSLUCENT)
            .build());

    public static final RenderPipeline BLUR_DOWN = blurPipeline("blur_down");
    public static final RenderPipeline BLUR_UP = blurPipeline("blur_up");
    public static final RenderPipeline BLIT = blitPipeline();

    private static final List<RenderPipeline> ALL = List.of(TEXT, SDF, BLUR_DOWN, BLUR_UP, BLIT);

    private static boolean precompiled;

    private ClientPipelines() {
    }

    private static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    private static RenderPipeline blurPipeline(String name) {
        return RenderPipelines.register(
            RenderPipeline.builder(MESH_SNIPPET)
                .withLocation(id("shaders/" + name))
                .withVertexFormat(VertexFormatsAq.FULLSCREEN, VertexFormat.DrawMode.TRIANGLES)
                .withVertexShader(id("shaders/" + name + ".vert"))
                .withFragmentShader(id("shaders/" + name + ".frag"))
                .withSampler("u_Texture")
                .withUniform("MeshData", UniformType.UNIFORM_BUFFER)
                .withUniform("FrameData", UniformType.UNIFORM_BUFFER)
                .withUniform("BlurData", UniformType.UNIFORM_BUFFER)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withDepthWrite(false)
                .withCull(false)
                .withBlend(BlendFunction.TRANSLUCENT)
                .build());
    }

    private static RenderPipeline blitPipeline() {
        return RenderPipelines.register(
            RenderPipeline.builder(MESH_SNIPPET)
                .withLocation(id("shaders/blit"))
                .withVertexFormat(VertexFormatsAq.FULLSCREEN, VertexFormat.DrawMode.TRIANGLES)
                .withVertexShader(id("shaders/blit.vert"))
                .withFragmentShader(id("shaders/blit.frag"))
                .withSampler("u_Texture")
                .withUniform("MeshData", UniformType.UNIFORM_BUFFER)
                .withUniform("FrameData", UniformType.UNIFORM_BUFFER)
                .withUniform("BlitData", UniformType.UNIFORM_BUFFER)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withDepthWrite(false)
                .withCull(false)
                .withBlend(BlendFunction.TRANSLUCENT)
                .build());
    }

    /**
     * Compiles every shader up front so resource errors are reported loudly
     * instead of failing mid-frame. Safe to call repeatedly.
     */
    public static void ensurePrecompiled() {
        if (precompiled) return;
        precompiled = true;

        var device = RenderSystem.getDevice();
        for (RenderPipeline pipeline : ALL) {
            try {
                device.precompilePipeline(pipeline, ClientPipelines::readShader);
            } catch (RuntimeException e) {
                throw new IllegalStateException("[Aquamarine] Failed to compile pipeline "
                    + pipeline.getClass().getSimpleName(), e);
            }
        }
    }

    private static String readShader(Identifier shaderId, ShaderType type) {
        String path = "/assets/" + shaderId.getNamespace() + "/" + shaderId.getPath();
        try (InputStream in = ClientPipelines.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalStateException("Missing shader resource: " + path);
            }
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read shader resource: " + path, e);
        }
    }
}
