package aquamarine.aquamarine2.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class Hud {
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
    public static void draw(DrawContext c) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden || mc.currentScreen instanceof HudEditor) return;
        drawAt(c, false);
    }
    public static int[] size() {
        MinecraftClient mc = MinecraftClient.getInstance();
        List<String> lines = lines(mc);
        int width = 100;
        for (String line : lines) width = Math.max(width, Ui.width(line, false) + 24);
        return new int[]{width, 18 + lines.size() * 13};
    }
    public static void drawAt(DrawContext c, boolean editor) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        ClientConfig s = ClientConfig.INSTANCE;
        if (!s.watermark && !s.fps && !s.coordinates && !s.speed && !s.ping && !s.clock && !editor) return;
        List<String> lines = lines(mc);
        int[] size = size();
        int x = Math.max(0, Math.min((int)s.hudX, c.getScaledWindowWidth()-size[0]));
        int y = Math.max(0, Math.min((int)s.hudY, c.getScaledWindowHeight()-size[1]));
        Ui.shadow(c,x,y,size[0],size[1],7);
        Ui.round(c,x,y,size[0],size[1],7,Ui.alpha(0x10161a,Math.round(255*s.opacity)));
        Ui.rect(c,x+8,y+7,3,3,Ui.alpha(Palette.accent(),255));
        Ui.label(c,s.watermark ? "Aquamarine" : "HUD",x+16,y+5,0xfff0f4f4,true);
        for (int i=0;i<lines.size();i++) Ui.label(c,lines.get(i),x+9,y+19+i*13,0xffc5d1d1,false);
    }
    private static List<String> lines(MinecraftClient mc) {
        List<String> result = new ArrayList<>();
        if (mc.player == null) return result;
        ClientConfig s = ClientConfig.INSTANCE;
        if (s.fps) result.add("FPS  " + mc.getCurrentFps());
        if (s.coordinates) result.add(String.format(Locale.ROOT, "XYZ  %.0f  %.0f  %.0f", mc.player.getX(), mc.player.getY(), mc.player.getZ()));
        if (s.speed) { var v = mc.player.getVelocity(); result.add(String.format(Locale.ROOT,"Скорость  %.1f б/с",Math.sqrt(v.x*v.x+v.z*v.z)*20)); }
        if (s.ping) {
            var entry = mc.getNetworkHandler() == null ? null : mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
            result.add("Пинг  " + (entry == null ? "—" : entry.getLatency() + " мс"));
        }
        if (s.clock) result.add("Время  " + LocalTime.now().format(CLOCK));
        return result;
    }
    private Hud() {}
}
