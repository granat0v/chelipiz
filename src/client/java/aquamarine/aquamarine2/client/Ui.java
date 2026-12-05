package aquamarine.aquamarine2.client;

import net.minecraft.client.gui.DrawContext;

/** Compact drawing helpers for the deferred GUI renderer in 1.21.11. */
public final class Ui {
    public static int alpha(int rgb, int a) { return (Math.max(0, Math.min(255, a)) << 24) | (rgb & 0xffffff); }
    public static void rect(DrawContext c, int x, int y, int w, int h, int color) {
        GpuUi.rect(c,x,y,w,h,0,color);
    }
    public static void round(DrawContext c, int x, int y, int w, int h, int r, int color) {
        GpuUi.rect(c,x,y,w,h,r,color);
    }
    public static void shadow(DrawContext c, int x, int y, int w, int h, int r) {
        float strength = ClientConfig.INSTANCE.shadow;
        GpuUi.shadow(c,x,y+3,w,h,r,4,alpha(0x000000,Math.round(strength*130)));
    }
    public static int width(String s, boolean title) { return FontAtlas.width(s,title); }
    public static void label(DrawContext c, String s, int x, int y, int color, boolean title) {
        FontAtlas.draw(c,s,x,y,color,title);
    }
    public static void line(DrawContext c, int x1, int y1, int x2, int y2, int color) {
        int steps = Math.max(Math.abs(x2-x1),Math.abs(y2-y1));
        if (steps == 0) { rect(c,x1,y1,1,1,color); return; }
        for (int i=0;i<=steps;i++) rect(c, x1+(x2-x1)*i/steps, y1+(y2-y1)*i/steps, 1,1,color);
    }
    private Ui() {}
}
