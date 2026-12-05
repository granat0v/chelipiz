package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import aquamarine.aquamarine2.client.Aquamarine2Client;
import net.minecraft.client.gl.UniformType;

import java.util.List;

import static aquamarine.aquamarine2.client.Aquamarine2Client.id;

/**
 * All render pipelines of the Aquamarine UI engine.
 *
 * MeshData uniform block layout (std140):
 *   mat4 u_Proj;      // orthographic UI projection
 *   mat4 u_ModelView; // identity
 *   vec4 u_Frame;     // time (s), framebuffer width, framebuffer height, gui scale
 */
public abstract class Pipelines {
    private static final RenderPipeline.Snippet MESH_UNIFORMS = RenderPipeline.builder()
        .withUniform("MeshData", UniformType.UNIFORM_BUFFER)
        .buildSnippet();

    /** SDF shapes: rounded fills, borders, soft shadows, glows. */
    public static final RenderPipeline UI_SDF = add(RenderPipeline.builder(MESH_UNIFORMS)
        .withLocation(id("pipeline/ui_sdf"))
        .withVertexFormat(AquamarineVertexFormats.SDF, VertexFormat.DrawMode.TRIANGLES)
        .withVertexShader(id("shaders/ui_sdf.vert"))
        .withFragmentShader(id("shaders/ui_sdf.frag"))
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(false)
        .build()
    );

    /** Animated neon waves inside panels (stroke only, no fill). */
    public static final RenderPipeline UI_WAVES = add(RenderPipeline.builder(MESH_UNIFORMS)
        .withLocation(id("pipeline/ui_waves"))
        .withVertexFormat(AquamarineVertexFormats.SDF, VertexFormat.DrawMode.TRIANGLES)
        .withVertexShader(id("shaders/ui_waves.vert"))
        .withFragmentShader(id("shaders/ui_waves.frag"))
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(false)
        .build()
    );

    /** TTF glyphs from a RED8 atlas. */
    public static final RenderPipeline UI_FONT = add(RenderPipeline.builder(MESH_UNIFORMS)
        .withLocation(id("pipeline/ui_font"))
        .withVertexFormat(AquamarineVertexFormats.POS2_TEX_COLOR, VertexFormat.DrawMode.TRIANGLES)
        .withVertexShader(id("shaders/ui_text.vert"))
        .withFragmentShader(id("shaders/ui_text.frag"))
        .withSampler("u_Texture")
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(false)
        .build()
    );

    /** Icons and images. */
    public static final RenderPipeline UI_TEX = add(RenderPipeline.builder(MESH_UNIFORMS)
        .withLocation(id("pipeline/ui_tex"))
        .withVertexFormat(AquamarineVertexFormats.POS2_TEX_COLOR, VertexFormat.DrawMode.TRIANGLES)
        .withVertexShader(id("shaders/ui_tex.vert"))
        .withFragmentShader(id("shaders/ui_tex.frag"))
        .withSampler("u_Texture")
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(false)
        .build()
    );

    /** Blur chain. */
    public static final RenderPipeline BLUR_DOWN = add(RenderPipeline.builder(MESH_UNIFORMS)
        .withLocation(id("pipeline/blur_down"))
        .withVertexFormat(AquamarineVertexFormats.POS2, VertexFormat.DrawMode.TRIANGLES)
        .withVertexShader(id("shaders/blur.vert"))
        .withFragmentShader(id("shaders/blur_down.frag"))
        .withSampler("u_Texture")
        .withUniform("BlurData", UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(false)
        .build()
    );

    public static final RenderPipeline BLUR_UP = add(RenderPipeline.builder(MESH_UNIFORMS)
        .withLocation(id("pipeline/blur_up"))
        .withVertexFormat(AquamarineVertexFormats.POS2, VertexFormat.DrawMode.TRIANGLES)
        .withVertexShader(id("shaders/blur.vert"))
        .withFragmentShader(id("shaders/blur_up.frag"))
        .withSampler("u_Texture")
        .withUniform("BlurData", UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(false)
        .build()
    );

    /** Final fullscreen blurred image draw. */
    public static final RenderPipeline BLUR_PASSTHROUGH = add(RenderPipeline.builder(MESH_UNIFORMS)
        .withLocation(id("pipeline/blur_passthrough"))
        .withVertexFormat(AquamarineVertexFormats.POS2, VertexFormat.DrawMode.TRIANGLES)
        .withVertexShader(id("shaders/passthrough.vert"))
        .withFragmentShader(id("shaders/passthrough.frag"))
        .withSampler("u_Texture")
        .withUniform("BlurData", UniformType.UNIFORM_BUFFER)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(false)
        .build()
    );

    /** Plain flat-colored geometry (triangles, thin lines). */
    public static final RenderPipeline UI_FLAT = add(RenderPipeline.builder(MESH_UNIFORMS)
        .withLocation(id("pipeline/ui_flat"))
        .withVertexFormat(AquamarineVertexFormats.POS2_COLOR, VertexFormat.DrawMode.TRIANGLES)
        .withVertexShader(id("shaders/ui_flat.vert"))
        .withFragmentShader(id("shaders/ui_flat.frag"))
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(false)
        .build()
    );

    private static final List<RenderPipeline> PIPELINES = List.of(
        UI_SDF, UI_WAVES, UI_FONT, UI_TEX, UI_FLAT, BLUR_DOWN, BLUR_UP, BLUR_PASSTHROUGH
    );

    private static boolean precompiled;

    /** Precompiles all UI pipelines (safe to call repeatedly; retries until the device is ready). */
    public static void precompile() {
        if (precompiled) return;

        com.mojang.blaze3d.systems.GpuDevice device = com.mojang.blaze3d.systems.RenderSystem.getDevice();
        if (device == null) return;

        net.minecraft.resource.ResourceManager resources = net.minecraft.client.MinecraftClient.getInstance().getResourceManager();
        if (resources == null) return;

        for (RenderPipeline pipeline : PIPELINES) {
            device.precompilePipeline(pipeline, (identifier, shaderType) -> {
                var resource = resources.getResource(identifier).get();
                try (var in = resource.getInputStream()) {
                    return new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to load shader " + identifier, e);
                }
            });
        }

        precompiled = true;
    }

    private static RenderPipeline add(RenderPipeline pipeline) {
        return pipeline;
    }

    private Pipelines() {}
}
