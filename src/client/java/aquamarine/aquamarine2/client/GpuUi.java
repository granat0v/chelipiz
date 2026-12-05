package aquamarine.aquamarine2.client;

import aquamarine.aquamarine2.mixin.client.DrawContextAccess;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import java.util.ArrayDeque;
import java.util.Deque;

/** SDF primitives submitted as immutable quads to the 1.21.11 deferred GUI queue. */
public final class GpuUi {
    private static final RenderPipeline PIPELINE = RenderPipelines.register(
        RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
            .withLocation(Identifier.of("aquamarine2", "pipeline/shapes"))
            .withVertexShader(Identifier.of("aquamarine2", "core/shapes"))
            .withFragmentShader(Identifier.of("aquamarine2", "core/shapes"))
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, VertexFormat.DrawMode.QUADS)
            .build());
    private static final RenderPipeline BACKDROP = RenderPipelines.register(
        RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
            .withLocation(Identifier.of("aquamarine2", "pipeline/backdrop"))
            .withVertexShader(Identifier.of("aquamarine2", "core/shapes"))
            .withFragmentShader(Identifier.of("aquamarine2", "core/backdrop"))
            .withSampler("Sampler0")
            .withUniform("Globals", net.minecraft.client.gl.UniformType.UNIFORM_BUFFER)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, VertexFormat.DrawMode.QUADS)
            .build());
    private static final RenderPipeline TEXT = RenderPipelines.register(
        RenderPipeline.builder(RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET)
            .withLocation(Identifier.of("aquamarine2", "pipeline/text"))
            .withVertexShader(Identifier.of("aquamarine2", "core/text"))
            .withFragmentShader(Identifier.of("aquamarine2", "core/text"))
            .withSampler("Sampler0")
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, VertexFormat.DrawMode.QUADS)
            .build());
    private static final Deque<ScreenRect> CLIPS = new ArrayDeque<>();
    private GpuUi() { }
    public static void init() { }

    public static void pushClip(DrawContext ctx, int x1, int y1, int x2, int y2) {
        ctx.enableScissor(x1,y1,x2,y2);
        ScreenRect r = new ScreenRect(x1, y1, Math.max(0,x2-x1), Math.max(0,y2-y1));
        if (!CLIPS.isEmpty()) {
            ScreenRect intersection = CLIPS.peek().intersection(r);
            r = intersection == null ? new ScreenRect(0,0,0,0) : intersection;
        }
        CLIPS.push(r);
    }
    public static void popClip(DrawContext ctx) { CLIPS.pop(); ctx.disableScissor(); }
    public static void rect(DrawContext ctx,float x,float y,float w,float h,float radius,int color) {
        submit(ctx,x,y,w,h,radius,0,1,color,PIPELINE,TextureSetup.empty());
    }
    public static void shadow(DrawContext ctx,float x,float y,float w,float h,float radius,float blur,int color) {
        if (blur <= 0 || (color >>> 24)==0) return;
        submit(ctx,x,y,w,h,radius,1,blur,color,PIPELINE,TextureSetup.empty());
    }
    public static void waves(DrawContext ctx,float x,float y,float w,float h,float seconds,int color) {
        submit(ctx,x,y,w,h,0,2,seconds,color,PIPELINE,TextureSetup.empty());
    }
    public static void backdrop(DrawContext ctx,float x,float y,float w,float h,float radius,TextureSetup texture) {
        if(texture!=null) submit(ctx,x,y,w,h,radius,0,1,0xffffffff,BACKDROP,texture);
    }
    private static void submit(DrawContext ctx,float x,float y,float w,float h,float radius,int mode,float param,int color,
                               RenderPipeline pipeline,TextureSetup texture) {
        if(w<=0 || h<=0 || (color >>> 24)==0) return;
        float pad = mode==1 ? Math.max(1,param*3) : 1;
        float ax=x-pad, ay=y-pad, bx=x+w+pad, by=y+h+pad;
        Matrix3x2f matrix = new Matrix3x2f(ctx.getMatrices());
        Vector2f a=matrix.transformPosition(ax,ay,new Vector2f());
        Vector2f b=matrix.transformPosition(bx,ay,new Vector2f());
        Vector2f c=matrix.transformPosition(bx,by,new Vector2f());
        Vector2f d=matrix.transformPosition(ax,by,new Vector2f());
        int minX=(int)Math.floor(Math.min(Math.min(a.x,b.x),Math.min(c.x,d.x)));
        int minY=(int)Math.floor(Math.min(Math.min(a.y,b.y),Math.min(c.y,d.y)));
        int maxX=(int)Math.ceil(Math.max(Math.max(a.x,b.x),Math.max(c.x,d.x)));
        int maxY=(int)Math.ceil(Math.max(Math.max(a.y,b.y),Math.max(c.y,d.y)));
        ScreenRect clip=CLIPS.peek();
        ScreenRect bounds=new ScreenRect(minX,minY,Math.max(1,maxX-minX),Math.max(1,maxY-minY));
        if(clip!=null) { bounds=bounds.intersection(clip); if(bounds==null) return; }
        int halfW=Math.min(32767,Math.round(w*4)), halfH=Math.min(32767,Math.round(h*4));
        int rad=Math.min(32767,Math.round(Math.min(radius,Math.min(w,h)/2)*8));
        int value = mode==1 ? Math.min(8191,Math.round(param*16)) : mode==2 ? Math.floorMod((int)(param*32),8192) : 0;
        ((DrawContextAccess)(Object)ctx).aquamarine$getState().addSimpleElement(
            new Quad(a,b,c,d,w/2+pad,h/2+pad,halfW,halfH,rad,mode*8192+value,color,pipeline,texture,clip,bounds));
    }
    public static void glyph(DrawContext ctx, float x, float y, float w, float h,
                             float u0, float v0, float u1, float v1, int color, TextureSetup texture) {
        if(w<=0 || h<=0) return;
        Matrix3x2f matrix = new Matrix3x2f(ctx.getMatrices());
        Vector2f a=matrix.transformPosition(x,y,new Vector2f());
        Vector2f b=matrix.transformPosition(x+w,y,new Vector2f());
        Vector2f c=matrix.transformPosition(x+w,y+h,new Vector2f());
        Vector2f d=matrix.transformPosition(x,y+h,new Vector2f());
        int x0=(int)Math.floor(Math.min(Math.min(a.x,b.x),Math.min(c.x,d.x)));
        int y0=(int)Math.floor(Math.min(Math.min(a.y,b.y),Math.min(c.y,d.y)));
        int x1=(int)Math.ceil(Math.max(Math.max(a.x,b.x),Math.max(c.x,d.x)));
        int y1=(int)Math.ceil(Math.max(Math.max(a.y,b.y),Math.max(c.y,d.y)));
        ScreenRect bounds=new ScreenRect(x0,y0,Math.max(1,x1-x0),Math.max(1,y1-y0));
        ScreenRect clip=CLIPS.peek();
        if(clip!=null) { bounds=bounds.intersection(clip); if(bounds==null) return; }
        ((DrawContextAccess)(Object)ctx).aquamarine$getState().addSimpleElement(
            new Glyph(a,b,c,d,u0,v0,u1,v1,color,texture,clip,bounds));
    }
    private record Glyph(Vector2f a,Vector2f b,Vector2f c,Vector2f d,
                         float u0,float v0,float u1,float v1,int color,TextureSetup textureSetup,
                         ScreenRect scissorArea,ScreenRect bounds) implements SimpleGuiElementRenderState {
        @Override public RenderPipeline pipeline() { return TEXT; }
        @Override public void setupVertices(VertexConsumer v) {
            vertex(v,a,u0,v0); vertex(v,d,u0,v1); vertex(v,c,u1,v1); vertex(v,b,u1,v0);
        }
        private void vertex(VertexConsumer v,Vector2f p,float u,float t) {
            v.vertex(p.x,p.y,0).color(color).texture(u,t).overlay(0,0).light(0,0).normal(0,0,1);
        }
    }
    private record Quad(Vector2f a,Vector2f b,Vector2f c,Vector2f d,float lx,float ly,
                        int halfW,int halfH,int radius,int params,int color,RenderPipeline pipeline,TextureSetup textureSetup,
                        ScreenRect scissorArea,ScreenRect bounds) implements SimpleGuiElementRenderState {
        @Override public void setupVertices(VertexConsumer vertices) {
            vertex(vertices,a,-lx,-ly); vertex(vertices,d,-lx,ly);
            vertex(vertices,c,lx,ly); vertex(vertices,b,lx,-ly);
        }
        private void vertex(VertexConsumer v,Vector2f p,float u,float t) {
            v.vertex(p.x,p.y,0).color(color).texture(u,t).overlay(halfW,halfH).light(radius,params).normal(0,0,1);
        }
    }
}
