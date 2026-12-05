package aquamarine.aquamarine2.client;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.List;

/** Floating, centred workspace. Content and input use the same GUI coordinates. */
public final class ClickGui extends Screen {
    private static final String[] PAGES={"Модули", "HUD", "Темы", "Настройки"};
    private final List<Hit> hits = new ArrayList<>();
    private int page=0, x,y,w,h, contentTop, contentBottom;
    private float scroll, targetScroll, open, pageMotion;
    private long lastTime = System.nanoTime();
    private boolean resizing;
    private String slider;
    private net.minecraft.client.texture.TextureSetup backdrop;
    private int sliderX, sliderW;
    private record Hit(int x,int y,int w,int h,Runnable action) {
        boolean contains(double mx,double my) { return mx>=x && mx<x+w && my>=y && my<y+h; }
    }
    public ClickGui() { super(Text.literal("Aquamarine")); }
    @Override public boolean shouldPause() { return false; }
    @Override public void renderBackground(DrawContext c,int mx,int my,float delta) {
        backdrop = ClientConfig.INSTANCE.blur ? Backdrop.capture() : null;
    }
    private void layout() {
        float s=ClientConfig.INSTANCE.scale;
        w=Math.max(1,Math.min(width-12,Math.round(510*s)));
        h=Math.max(1,Math.min(height-58,Math.round(310*s)));
        x=(width-w)/2; y=Math.max(6,(height-h-46)/2);
        contentTop=y+44; contentBottom=y+h-10;
    }
    @Override public void render(DrawContext c,int mx,int my,float delta) {
        layout();
        long now=System.nanoTime(); float dt=Math.min(.05f,(now-lastTime)/1_000_000_000f); lastTime=now;
        open += (1-open)*(1-(float)Math.exp(-dt*12));
        scroll += (targetScroll-scroll)*(1-(float)Math.exp(-dt*16));
        pageMotion *= (float)Math.exp(-dt*14);
        ClientConfig s=ClientConfig.INSTANCE; hits.clear();
        Ui.shadow(c,x,y,w,h,12);
        GpuUi.backdrop(c,x,y,w,h,12,backdrop);
        Ui.round(c,x,y,w,h,12,Ui.alpha(0x12191b,Math.round(255*s.opacity*open)));
        Ui.round(c,x,y,w,35,12,Ui.alpha(0x0b1012,Math.round(210*open)));
        Ui.rect(c,x,y+20,w,15,Ui.alpha(0x0b1012,Math.round(210*open)));
        waves(c,now);
        Ui.label(c,"Aquamarine",x+14,y+12,0xffe4eeee,true);
        Ui.label(c,"/  "+PAGES[page],x+93,y+12,0xffaebdbd,false);
        for(int row=0; row<3; row++) for(int col=0; col<=row; col++) Ui.round(c,x+w-8-col*4,y+h-8-row*4,2,2,1,0xff849393);
        GpuUi.pushClip(c,x+4,contentTop,x+w-4,contentBottom);
        int start=contentTop+8-Math.round(scroll)+Math.round(pageMotion);
        int end=switch(page) {
            case 0 -> modules(c,start);
            case 1 -> hud(c,start);
            case 2 -> themes(c,start);
            default -> settings(c,start);
        };
        GpuUi.popClip(c);
        float max=Math.max(0,end+scroll-contentBottom+8);
        targetScroll=Math.max(0,Math.min(max,targetScroll));
        dock(c,mx,my);
    }
    private void waves(DrawContext c,long time) {
        float amount=ClientConfig.INSTANCE.waves;
        if(amount<=0 || w<30) return;
        GpuUi.pushClip(c,x+4,y+2,x+w-4,y+33);
        GpuUi.waves(c,x+4,y+3,w-8,29,(time % 256_000_000_000L)/1_000_000_000f,
                Ui.alpha(Palette.accent(),Math.round(amount*75)));
        GpuUi.popClip(c);
    }
    private void dock(DrawContext c,int mx,int my) {
        int gap=6, size=32, dw=PAGES.length*size+(PAGES.length-1)*gap+16;
        int dx=width/2-dw/2, dy=Math.min(height-38,y+h+10);
        Ui.shadow(c,dx,dy,dw,38,19); Ui.round(c,dx,dy,dw,38,19,0xe5171d1f);
        for(int i=0;i<PAGES.length;i++) {
            int bx=dx+8+i*(size+gap), by=dy+3; final int index=i;
            boolean selected=page==i, hover=mx>=bx && mx<bx+size && my>=by && my<by+size;
            if(selected) Ui.round(c,bx-2,by-2,size+4,size+4,18,Ui.alpha(Palette.accent(),35));
            Ui.round(c,bx,by,size,size,16,selected?Ui.alpha(Palette.accent(),230):hover?0xff3a4648:0xff242c2e);
            icon(c,i,bx+16,by+16,selected?0xff11191a:0xffc4cece);
            hits.add(new Hit(bx,by,size,size,()->{if (page!=index) pageMotion=9; page=index; scroll=targetScroll=0;}));
            if(hover) {
                String label=PAGES[i]; int tw=Ui.width(label,false);
                Ui.round(c,bx+16-tw/2-6,dy-21,tw+12,17,7,0xeb111719);
                Ui.label(c,label,bx+16-tw/2,dy-17,0xffedf2f2,false);
            }
        }
    }
    private void icon(DrawContext c,int i,int cx,int cy,int color) {
        switch(i) {
            case 0 -> { Ui.line(c,cx-6,cy-4,cx,cy-7,color); Ui.line(c,cx,cy-7,cx+6,cy-4,color); Ui.line(c,cx+6,cy-4,cx,cy-1,color); Ui.line(c,cx,cy-1,cx-6,cy-4,color); Ui.line(c,cx-6,cy,cx,cy+3,color); Ui.line(c,cx,cy+3,cx+6,cy,color); Ui.line(c,cx-6,cy+4,cx,cy+7,color); Ui.line(c,cx,cy+7,cx+6,cy+4,color); }
            case 1 -> { Ui.round(c,cx-7,cy-6,14,12,3,color); Ui.round(c,cx-6,cy-5,12,10,2,0xff263334); Ui.line(c,cx-3,cy+8,cx+3,cy+8,color); }
            case 2 -> { Ui.round(c,cx-7,cy-7,14,14,7,color); Ui.round(c,cx-5,cy-5,10,10,5,0xff263334); Ui.round(c,cx-2,cy-2,4,4,2,color); }
            default -> { Ui.line(c,cx-6,cy-5,cx+6,cy-5,color); Ui.line(c,cx-6,cy,cx+6,cy,color); Ui.line(c,cx-6,cy+5,cx+6,cy+5,color); Ui.round(c,cx-3,cy-7,3,5,1,color); Ui.round(c,cx+2,cy-2,3,5,1,color); Ui.round(c,cx-4,cy+3,3,5,1,color); }
        }
    }
    private int modules(DrawContext c,int top) {
        Ui.label(c,"Модули",x+16,top,0xffeef3f3,true);
        Ui.label(c,"Здесь появятся доступные модули",x+16,top+22,0xffa6b5b5,false);
        return top+45;
    }
    private int hud(DrawContext c,int top) {
        ClientConfig s=ClientConfig.INSTANCE;
        Ui.label(c,"HUD",x+16,top,0xffeef3f3,true); top+=18;
        top=toggle(c,top,"Название клиента",s.watermark,()->s.watermark=!s.watermark);
        top=toggle(c,top,"FPS",s.fps,()->s.fps=!s.fps);
        top=toggle(c,top,"Координаты",s.coordinates,()->s.coordinates=!s.coordinates);
        top=toggle(c,top,"Скорость",s.speed,()->s.speed=!s.speed);
        top=toggle(c,top,"Пинг",s.ping,()->s.ping=!s.ping);
        top=toggle(c,top,"Часы",s.clock,()->s.clock=!s.clock);
        button(c,top,"Расположение HUD",()->{s.save(); if(client!=null) client.setScreen(new HudEditor());});
        return top+34;
    }
    private int themes(DrawContext c,int top) {
        Ui.label(c,"Темы",x+16,top,0xffeef3f3,true);
        Ui.label(c,"50 цветовых акцентов",x+16,top+14,0xff9dadad,false); top+=32;
        int cols=w>=280?2:1, gap=8, cw=(w-32-gap*(cols-1))/cols;
        for(int i=0;i<Palette.NAMES.length;i++) {
            int xx=x+16+(i%cols)*(cw+gap), yy=top+(i/cols)*30, index=i;
            Ui.round(c,xx,yy,cw,25,6,i==ClientConfig.INSTANCE.theme?0xff344244:0xff20292b);
            Ui.round(c,xx+7,yy+7,11,11,5,Ui.alpha(Palette.color(i),255));
            Ui.label(c,Palette.NAMES[i],xx+24,yy+8,0xffe0e9e9,false);
            if(i==ClientConfig.INSTANCE.theme) Ui.label(c,"✓",xx+cw-16,yy+8,0xffe4eeee,false);
            addContentHit(xx,yy,cw,25,()->ClientConfig.INSTANCE.theme=index);
        }
        return top+((Palette.NAMES.length+cols-1)/cols)*30;
    }
    private int settings(DrawContext c,int top) {
        ClientConfig s=ClientConfig.INSTANCE;
        Ui.label(c,"Настройки",x+16,top,0xffeef3f3,true); top+=18;
        top=toggle(c,top,"Размытие мира",s.blur,()->s.blur=!s.blur);
        top=slider(c,top,"Прозрачность",s.opacity,.5f,1f,"opacity");
        top=slider(c,top,"Тень",s.shadow,0,1,"shadow");
        top=slider(c,top,"Волны",s.waves,0,1,"waves");
        top=slider(c,top,"Размер",s.scale,.7f,1.4f,"scale");
        return top+8;
    }
    private int toggle(DrawContext c,int top,String name,boolean value,Runnable action) {
        int xx=x+16, ww=w-32;
        Ui.round(c,xx,top,ww,25,6,0xff20292b); Ui.label(c,name,xx+9,top+8,0xffe2eaea,false);
        Ui.round(c,xx+ww-35,top+6,26,13,6,value?Ui.alpha(Palette.accent(),255):0xff485254);
        Ui.round(c,xx+ww-(value?21:33),top+8,9,9,4,0xffe8eeee);
        addContentHit(xx,top,ww,25,action); return top+30;
    }
    private int slider(DrawContext c,int top,String name,float value,float min,float max,String id) {
        int xx=x+16, ww=w-32, trackX=xx+9, trackW=ww-18;
        Ui.round(c,xx,top,ww,40,6,0xff20292b);
        Ui.label(c,name,xx+9,top+6,0xffe2eaea,false);
        String percent=Math.round(value*100)+"%"; Ui.label(c,percent,xx+ww-9-Ui.width(percent,false),top+6,0xffaabbbb,false);
        Ui.round(c,trackX,top+26,trackW,3,1,0xff495454);
        int filled=Math.round(trackW*(value-min)/(max-min));
        Ui.round(c,trackX,top+26,filled,3,1,Ui.alpha(Palette.accent(),255));
        Ui.round(c,trackX+filled-3,top+23,7,9,3,0xffe0e9e9);
        addContentHit(xx,top,ww,40,()->{slider=id; sliderX=trackX; sliderW=trackW;});
        return top+45;
    }
    private void button(DrawContext c,int top,String name,Runnable action) {
        Ui.round(c,x+16,top,w-32,25,6,0xff344446); Ui.label(c,name,x+25,top+8,0xffe7eeee,false);
        addContentHit(x+16,top,w-32,25,action);
    }
    private void addContentHit(int xx,int yy,int ww,int hh,Runnable action) {
        int top=Math.max(yy,contentTop), bottom=Math.min(yy+hh,contentBottom);
        if(bottom>top) hits.add(new Hit(xx,top,ww,bottom-top,action));
    }
    private void updateSlider(double mx) {
        if(slider==null || sliderW<=0) return;
        float t=(float)Math.max(0,Math.min(1,(mx-sliderX)/sliderW)); ClientConfig s=ClientConfig.INSTANCE;
        switch(slider) { case "opacity" -> s.opacity=.5f+t*.5f; case "shadow" -> s.shadow=t; case "waves" -> s.waves=t; case "scale" -> s.scale=.7f+t*.7f; }
    }
    @Override public boolean mouseClicked(Click click,boolean doubled) {
        if(click.button()!=0) return super.mouseClicked(click,doubled);
        if(click.x()>=x+w-20 && click.x()<x+w && click.y()>=y+h-20 && click.y()<y+h) { resizing=true; return true; }
        for(int i=hits.size()-1;i>=0;i--) if(hits.get(i).contains(click.x(),click.y())) { hits.get(i).action.run(); updateSlider(click.x()); return true; }
        return super.mouseClicked(click,doubled);
    }
    @Override public boolean mouseDragged(Click click,double dx,double dy) {
        if(resizing) { ClientConfig.INSTANCE.scale=Math.max(.7f,Math.min(1.4f,(float)((click.x()-width/2.0)*2/510))); return true; }
        if(slider!=null) { updateSlider(click.x()); return true; }
        return super.mouseDragged(click,dx,dy);
    }
    @Override public boolean mouseReleased(Click click) { resizing=false; slider=null; ClientConfig.INSTANCE.save(); return super.mouseReleased(click); }
    @Override public boolean mouseScrolled(double mx,double my,double horizontal,double vertical) {
        if(mx>=x && mx<x+w && my>=contentTop && my<contentBottom) { targetScroll=Math.max(0,targetScroll-(float)vertical*35); return true; }
        return super.mouseScrolled(mx,my,horizontal,vertical);
    }
    @Override public void close() { ClientConfig.INSTANCE.save(); super.close(); }
}
