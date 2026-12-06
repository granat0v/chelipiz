package aquamarine.aquamarine2.client.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

/**
 * Vertex format and render pipelines of the Aquamarine renderer.
 * Shaders live in assets/aquamarine2/shaders/core and are loaded by the vanilla shader manager,
 * so they survive resource reloads like any vanilla pipeline.
 */
public final class Pipelines {
    public static final VertexFormatElement SHAPE = registerFloat4();
    public static final VertexFormatElement RADIUS = registerFloat4();
    public static final VertexFormatElement MERGE = registerFloat4();
    public static final VertexFormatElement EXTRA = registerFloat4();
    public static final VertexFormatElement CLIP = registerFloat4();

    public static final VertexFormat UI_FORMAT = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("UV0", VertexFormatElement.UV)
            .add("Color", VertexFormatElement.COLOR)
            .add("Shape", SHAPE)
            .add("Radius", RADIUS)
            .add("Merge", MERGE)
            .add("Extra", EXTRA)
            .add("Clip", CLIP)
            .build();

    public static final RenderPipeline UI = RenderPipeline.builder()
            .withLocation(id("pipeline/ui"))
            .withVertexShader(id("core/ui"))
            .withFragmentShader(id("core/ui"))
            .withUniform("AquaFrame", UniformType.UNIFORM_BUFFER)
            .withSampler("FontSampler")
            .withSampler("BlurSampler")
            .withSampler("SpriteSampler")
            .withSampler("ArtSampler")
            .withVertexFormat(UI_FORMAT, VertexFormat.DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .build();

    public static final RenderPipeline BLUR_DOWN = blurPipeline("blur_down");
    public static final RenderPipeline BLUR_UP = blurPipeline("blur_up");

    private Pipelines() {
    }

    private static RenderPipeline blurPipeline(String name) {
        return RenderPipeline.builder()
                .withLocation(id("pipeline/" + name))
                .withVertexShader(id("core/blur"))
                .withFragmentShader(id("core/" + name))
                .withUniform("BlurData", UniformType.UNIFORM_BUFFER)
                .withSampler("InSampler")
                .withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES)
                .withoutBlend()
                .withDepthWrite(false)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withCull(false)
                .build();
    }

    private static VertexFormatElement registerFloat4() {
        int id = 0;
        while (id < 32 && VertexFormatElement.byId(id) != null) {
            id++;
        }
        if (id >= 32) {
            throw new IllegalStateException("No free vertex format element ids left");
        }
        return VertexFormatElement.register(id, 0, VertexFormatElement.Type.FLOAT, VertexFormatElement.Usage.GENERIC, 4);
    }

    private static Identifier id(String path) {
        return Identifier.of("aquamarine2", path);
    }
}
