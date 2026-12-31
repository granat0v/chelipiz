package zombie.client.aqua.render;

import zombie.client.aqua.TopHud;
import zombie.mixin.client.aqua.RenderPipelinesInvoker;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public final class AquaPipelines {
    public static final VertexFormat SDF_VERTEX_FORMAT = VertexFormat.builder()
            .add("Position", VertexFormatElement.POSITION)
            .add("UV0", VertexFormatElement.UV0)
            .add("Color", VertexFormatElement.COLOR)
            .add("UV1", VertexFormatElement.UV1)
            .add("UV2", VertexFormatElement.UV2)
            .add("LineWidth", VertexFormatElement.LINE_WIDTH)
            .build();

    public static final RenderPipeline SDF_SHAPE = RenderPipelinesInvoker.invokeRegister(
            RenderPipeline.builder()
                    .withLocation(Identifier.of(TopHud.MOD_ID, "pipeline/sdf_shape"))
                    .withVertexShader(Identifier.of(TopHud.MOD_ID, "core/sdf_shape"))
                    .withFragmentShader(Identifier.of(TopHud.MOD_ID, "core/sdf_shape"))
                    .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                    .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                    .withDepthWrite(false)
                    .withCull(false)
                    .withVertexFormat(SDF_VERTEX_FORMAT, VertexFormat.DrawMode.QUADS)
                    .build()
    );

    public static final RenderPipeline ROUNDED_BLUR = RenderPipelinesInvoker.invokeRegister(
            RenderPipeline.builder()
                    .withLocation(Identifier.of(TopHud.MOD_ID, "pipeline/rounded_blur"))
                    .withVertexShader(Identifier.of(TopHud.MOD_ID, "core/rounded_blur"))
                    .withFragmentShader(Identifier.of(TopHud.MOD_ID, "core/rounded_blur"))
                    .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                    .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                    .withUniform("Globals", UniformType.UNIFORM_BUFFER)
                    .withSampler("Sampler0")
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                    .withDepthWrite(false)
                    .withCull(false)
                    .withVertexFormat(SDF_VERTEX_FORMAT, VertexFormat.DrawMode.QUADS)
                    .build()
    );

    public static final RenderPipeline GAUSSIAN_BLUR_PASS = RenderPipelinesInvoker.invokeRegister(
            RenderPipeline.builder()
                    .withLocation(Identifier.of(TopHud.MOD_ID, "pipeline/gaussian_blur"))
                    .withVertexShader(Identifier.ofVanilla("core/screenquad"))
                    .withFragmentShader(Identifier.of(TopHud.MOD_ID, "core/gaussian_blur"))
                    .withUniform("BlurParams", UniformType.UNIFORM_BUFFER)
                    .withSampler("InSampler")
                    .withoutBlend()
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                    .withDepthWrite(false)
                    .withCull(false)
                    .withVertexFormat(VertexFormats.EMPTY, VertexFormat.DrawMode.TRIANGLES)
                    .build()
    );

    public static final RenderPipeline SMOOTH_ICON = RenderPipelinesInvoker.invokeRegister(
            RenderPipeline.builder()
                    .withLocation(Identifier.of(TopHud.MOD_ID, "pipeline/smooth_icon"))
                    .withVertexShader(Identifier.ofVanilla("core/position_tex_color"))
                    .withFragmentShader(Identifier.of(TopHud.MOD_ID, "core/smooth_icon"))
                    .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                    .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                    .withSampler("Sampler0")
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                    .withDepthWrite(false)
                    .withCull(false)
                    .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, VertexFormat.DrawMode.QUADS)
                    .build()
    );

    private AquaPipelines() {
    }

    public static void init() {
        // Accessing class initializes and registers all pipelines prior to ShaderLoader reload
    }
}
