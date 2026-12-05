package aquamarine.aquamarine2.client.modules.hud;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.render.AquamarineIcons;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Color;
import net.minecraft.client.MinecraftClient;

public class WatermarkHud extends HudElement {
    private static WatermarkHud instance;

    public final Setting.Bool showFps = add(new Setting.Bool("FPS", true));
    public final Setting.Bool showPing = add(new Setting.Bool("Пинг", true));

    public WatermarkHud() {
        super(Category.HUD, "Watermark", "Логотип и базовая информация клиента");
        instance = this;
    }

    public static WatermarkHud get() {
        return instance;
    }

    @Override
    public double width(double scale) {
        var job = Fonts.semiJob(13 * scale);
        double w = 30 * scale + job.width("Aquamarine");

        if (showFps.value) w += job.width("  " + HudStats.fps() + " FPS");
        if (showPing.value) w += job.width("  " + HudStats.ping(MinecraftClient.getInstance()) + "ms");
        return w + 14 * scale;
    }

    @Override
    public double height(double scale) {
        return 24 * scale;
    }

    @Override
    public void render(Renderer2D r, double scale) {
        var t = theme();
        var job = Fonts.semiJob(13 * scale);
        var mono = Fonts.monoJob(11.5 * scale);

        double h = height(scale);
        double w = width(scale);
        double x = this.x;
        double y = this.y;

        panel(r, scale, x, y, w, h);

        AquamarineIcons.drawLogo(r, x + 7 * scale, y + (h - 13 * scale) / 2, 13 * scale,
            new Color(t.accent.r, t.accent.g, t.accent.b, 255));

        double tx = x + 25 * scale;
        double ty = y + (h - job.height()) / 2;

        r.text(job, "Aquamarine", tx, ty, new Color(t.accent.r, t.accent.g, t.accent.b, 255), false);
        tx += job.width("Aquamarine");

        if (showFps.value) {
            String s = "  " + HudStats.fps() + " FPS";
            r.text(mono, s, tx, y + (h - mono.height()) / 2 + 0.5 * scale, t.textSecondary, false);
            tx += mono.width(s);
        }

        if (showPing.value) {
            String s = "  " + HudStats.ping(MinecraftClient.getInstance()) + "ms";
            r.text(mono, s, tx, y + (h - mono.height()) / 2 + 0.5 * scale, t.textSecondary, false);
        }
    }
}
