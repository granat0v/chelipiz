package aquamarine.aquamarine2.client;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/** A single compact HUD panel can be dragged and snaps to the screen edges and centre. */
public final class HudEditor extends Screen {
    private boolean dragging;
    private double grabX, grabY;
    public HudEditor() { super(Text.literal("HUD")); }
    @Override public void renderBackground(DrawContext c, int x, int y, float delta) { }
    @Override public void render(DrawContext c, int mx, int my, float delta) {
        Hud.drawAt(c,true);
        String hint = "Перетащите HUD · ПКМ — сброс · Esc — назад";
        Ui.round(c, width/2-Ui.width(hint,false)/2-10, height-36, Ui.width(hint,false)+20, 22, 8, 0xdf151b1d);
        Ui.label(c,hint,width/2-Ui.width(hint,false)/2,height-29,0xffdbe2e2,false);
    }
    @Override public boolean mouseClicked(Click click, boolean doubled) {
        var s=ClientConfig.INSTANCE; int[] size=Hud.size();
        int x=Math.max(0,Math.min((int)s.hudX,width-size[0])), y=Math.max(0,Math.min((int)s.hudY,height-size[1]));
        if (click.x()>=x && click.x()<x+size[0] && click.y()>=y && click.y()<y+size[1]) {
            if (click.button()==1) { s.hudX=8; s.hudY=8; return true; }
            if (click.button()==0) { dragging=true; grabX=click.x()-x; grabY=click.y()-y; return true; }
        }
        return super.mouseClicked(click,doubled);
    }
    @Override public boolean mouseDragged(Click click, double dx, double dy) {
        if (!dragging) return super.mouseDragged(click,dx,dy);
        var s=ClientConfig.INSTANCE; int[] size=Hud.size();
        float x=(float)(click.x()-grabX), y=(float)(click.y()-grabY);
        if (Math.abs(x+size[0]/2f-width/2f)<5) x=(width-size[0])/2f;
        if (Math.abs(y+size[1]/2f-height/2f)<5) y=(height-size[1])/2f;
        if (x<5) x=0; if (y<5) y=0;
        if (x+size[0]>width-5) x=width-size[0]; if (y+size[1]>height-5) y=height-size[1];
        s.hudX=Math.max(0,Math.min(width-size[0],x)); s.hudY=Math.max(0,Math.min(height-size[1],y));
        return true;
    }
    @Override public boolean mouseReleased(Click click) { dragging=false; ClientConfig.INSTANCE.save(); return super.mouseReleased(click); }
    @Override public void close() { ClientConfig.INSTANCE.save(); if(client!=null) client.setScreen(new ClickGui()); }
    @Override public boolean shouldPause() { return false; }
}
