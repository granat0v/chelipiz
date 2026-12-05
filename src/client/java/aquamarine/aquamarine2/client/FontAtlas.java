package aquamarine.aquamarine2.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/** Cached high-resolution glyph atlas, drawn by the client's own textured shader. */
public final class FontAtlas {
    private static final int ATLAS=2048, SCALE=3, SIZE=27, PAD=2;
    private static final Map<Integer,Glyph> TITLE=new HashMap<>(), BODY=new HashMap<>();
    private static NativeImageBackedTexture image;
    private static TextureSetup texture;
    private static int cursorX=1,cursorY=1,rowHeight=0;
    private record Glyph(float u0,float v0,float u1,float v1,float width,float height,float advance) { }
    private FontAtlas() { }
    private static void init() {
        if(texture!=null) return;
        BufferedImage bitmap=new BufferedImage(ATLAS,ATLAS,BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics=bitmap.createGraphics();
        graphics.setComposite(AlphaComposite.Src);
        graphics.setColor(Color.WHITE);
        graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        try {
            pack(graphics,"manrope.ttf",TITLE);
            pack(graphics,"inter.ttf",BODY);
        } finally { graphics.dispose(); }
        NativeImage nativeImage=new NativeImage(ATLAS,ATLAS,true);
        for(int y=0;y<ATLAS;y++) for(int x=0;x<ATLAS;x++) {
            int pixel=bitmap.getRGB(x,y);
            if((pixel>>>24)!=0) nativeImage.setColorArgb(x,y,pixel);
        }
        image=new NativeImageBackedTexture(() -> "aquamarine-font-atlas",nativeImage);
        image.upload();
        texture=TextureSetup.of(image.getGlTextureView(),RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
    }
    private static void pack(Graphics2D g,String file,Map<Integer,Glyph> glyphs) {
        try(InputStream in=FontAtlas.class.getResourceAsStream("/assets/aquamarine2/font/"+file)) {
            if(in==null) throw new IllegalStateException("Missing font: "+file);
            Font font=Font.createFont(Font.TRUETYPE_FONT,in).deriveFont((float)SIZE);
            g.setFont(font); FontMetrics metrics=g.getFontMetrics();
            for(int cp=32;cp<=0x4ff;cp++) {
                if(cp>126 && cp<0x400 && cp!=0xb7) continue;
                add(g,metrics,glyphs,cp);
            }
            for(int cp:new int[]{0x2013,0x2014,0x2022,0x2713}) add(g,metrics,glyphs,cp);
        } catch(Exception e) { throw new IllegalStateException("Cannot create font atlas: "+file,e); }
    }
    private static void add(Graphics2D g,FontMetrics metrics,Map<Integer,Glyph> glyphs,int cp) {
        String text=new String(Character.toChars(cp));
        float advance=(float)metrics.getStringBounds(text,g).getWidth();
        int w=Math.max(1,(int)Math.ceil(advance))+PAD*2;
        int h=metrics.getHeight()+PAD*2;
        if(cursorX+w+1>ATLAS) { cursorX=1; cursorY+=rowHeight+1; rowHeight=0; }
        if(cursorY+h+1>ATLAS) throw new IllegalStateException("Font atlas is full");
        g.drawString(text,cursorX+PAD,cursorY+PAD+metrics.getAscent());
        glyphs.put(cp,new Glyph((float)cursorX/ATLAS,(float)cursorY/ATLAS,(float)(cursorX+w)/ATLAS,(float)(cursorY+h)/ATLAS,
                w/(float)SCALE,h/(float)SCALE,advance/SCALE));
        cursorX+=w+1; rowHeight=Math.max(rowHeight,h);
    }
    public static int width(String text,boolean title) {
        init(); Map<Integer,Glyph> glyphs=title?TITLE:BODY; float x=0;
        for(int i=0;i<text.length();) { int cp=text.codePointAt(i); i+=Character.charCount(cp); Glyph g=glyphs.getOrDefault(cp,glyphs.get((int)'?')); if(g!=null) x+=g.advance; }
        return Math.round(x);
    }
    public static void draw(DrawContext c,String text,int x,int y,int color,boolean title) {
        init(); Map<Integer,Glyph> glyphs=title?TITLE:BODY; float pen=x;
        for(int i=0;i<text.length();) {
            int cp=text.codePointAt(i); i+=Character.charCount(cp); Glyph g=glyphs.getOrDefault(cp,glyphs.get((int)'?'));
            if(g==null) continue;
            if(cp!=' ') GpuUi.glyph(c,pen-PAD/(float)SCALE,y-PAD/(float)SCALE,g.width,g.height,g.u0,g.v0,g.u1,g.v1,color,texture);
            pen+=g.advance;
        }
    }
    public static void close() { if(image!=null) image.close(); image=null; texture=null; TITLE.clear(); BODY.clear(); cursorX=cursorY=1; rowHeight=0; }
}
