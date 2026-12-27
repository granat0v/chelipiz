package zombie.client.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import net.minecraft.client.gl.ShaderSourceGetter;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * Vertex format and render pipelines of the Zombie renderer.
 * Shaders live in assets/zombie/shaders/core and are loaded by the vanilla shader manager,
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
            .withSampler("SceneSampler")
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

    private static boolean precompiled;

    /**
     * Compiles our pipelines eagerly from the mod's own shader files. Until the first resource reload finishes the
     * vanilla shader cache is empty: a pipeline compiled against it fails and is remembered as broken for the whole
     * session, so the startup loading screen has to bring its own sources. After every reload the vanilla shader
     * loader clears the device caches and the pipelines compile again from the pack resources as usual.
     */
    public static void ensurePrecompiled() {
        if (precompiled || RenderSystem.getDevice() == null) {
            return;
        }
        precompiled = true;
        try {
            ShaderSourceGetter own = Pipelines::readOwnShader;
            RenderSystem.getDevice().precompilePipeline(UI, own);
            RenderSystem.getDevice().precompilePipeline(BLUR_DOWN, own);
            RenderSystem.getDevice().precompilePipeline(BLUR_UP, own);
        } catch (Throwable ignored) {
            // the vanilla loader compiles everything again after the first resource reload
        }
    }

    /** Our shader sources, read straight from the mod jar: the resource manager can't serve them yet at startup. */
    private static String readOwnShader(Identifier id, ShaderType type) {
        if (!"zombie".equals(id.getNamespace())) {
            return null;
        }
        String file = "/assets/zombie/shaders/" + id.getPath() + (type == ShaderType.VERTEX ? ".vsh" : ".fsh");
        try (InputStream in = Pipelines.class.getResourceAsStream(file)) {
            return in == null ? null : new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            return null;
        }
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
        return Identifier.of("zombie", path);
    }
}
