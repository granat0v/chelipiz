package aquamarine.aquamarine2.client;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import java.util.OptionalInt;

/** Two separable GPU passes into private half-resolution targets. */
public final class Backdrop {
    private static final RenderPipeline HORIZONTAL=pipeline("blur_horizontal");
    private static final RenderPipeline VERTICAL=pipeline("blur_vertical");
    private static SimpleFramebuffer horizontal, vertical;
    private static boolean failed;
    private Backdrop() { }
    public static void init() { }
    private static RenderPipeline pipeline(String name) {
        return RenderPipelines.register(RenderPipeline.builder(RenderPipelines.POST_EFFECT_PROCESSOR_SNIPPET)
            .withLocation(Identifier.of("aquamarine2","pipeline/"+name))
            .withVertexShader(Identifier.of("aquamarine2","post/fullscreen"))
            .withFragmentShader(Identifier.of("aquamarine2","post/"+name))
            .withSampler("InSampler").build());
    }
    public static TextureSetup capture() {
        if(failed) return null;
        try {
            Framebuffer source=MinecraftClient.getInstance().getFramebuffer();
            int width=Math.max(1,source.textureWidth/2), height=Math.max(1,source.textureHeight/2);
            if(horizontal==null) {
                horizontal=new SimpleFramebuffer("aquamarine-blur-x",width,height,false);
                vertical=new SimpleFramebuffer("aquamarine-blur-y",width,height,false);
            } else if(horizontal.textureWidth!=width || horizontal.textureHeight!=height) {
                horizontal.resize(width,height); vertical.resize(width,height);
            }
            pass(source.getColorAttachmentView(),horizontal,HORIZONTAL);
            pass(horizontal.getColorAttachmentView(),vertical,VERTICAL);
            return TextureSetup.of(vertical.getColorAttachmentView(),RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
        } catch (RuntimeException e) {
            failed=true;
            System.err.println("Aquamarine: backdrop blur disabled: "+e);
            close();
            return null;
        }
    }
    private static void pass(GpuTextureView input,Framebuffer output,RenderPipeline pipeline) {
        try(RenderPass pass=RenderSystem.getDevice().createCommandEncoder().createRenderPass(
            () -> "Aquamarine backdrop",output.getColorAttachmentView(),OptionalInt.empty())) {
            pass.setPipeline(pipeline);
            RenderSystem.bindDefaultUniforms(pass);
            pass.bindTexture("InSampler",input,RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            pass.draw(0,3);
        }
    }
    public static void close() {
        if(horizontal!=null) horizontal.delete();
        if(vertical!=null) vertical.delete();
        horizontal=null; vertical=null;
    }
}
