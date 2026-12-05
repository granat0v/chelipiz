package aquamarine.aquamarine2.client.modules.hud;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Color;
import net.minecraft.client.MinecraftClient;

public class InfoHud extends HudElement {
    private static InfoHud instance;

    public final Setting.Bool showSpeed = add(new Setting.Bool("Скорость", true));
    public final Setting.Bool showCoords = add(new Setting.Bool("Координаты", true));
    public final Setting.Bool showFacing = add(new Setting.Bool("Направление", true));

    public InfoHud() {
        super(Category.HUD, "Info", "Игровая статистика");
        instance = this;
    }

    public static InfoHud get() {
        return instance;
    }

    @Override
    public double width(double scale) {
        var job = Fonts.monoJob(11 * scale);
        double w = 0;
        if (showSpeed.value) w = Math.max(w, job.width("Скор 99.99 м/с"));
        if (showCoords.value) w = Math.max(w, job.width("X -99999  Y -999  Z -99999"));
        if (showFacing.value) w = Math.max(w, job.width("Напр Ю"));
        return w + 14 * scale;
    }

    @Override
    public double height(double scale) {
        int lines = 0;
        if (showSpeed.value) lines++;
        if (showCoords.value) lines++;
        if (showFacing.value) lines++;
        if (lines == 0) lines = 1;
        return lines * 14 * scale + 10 * scale;
    }

    @Override
    public void render(Renderer2D r, double scale) {
        Theme t = theme();
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;

        var job = Fonts.monoJob(11 * scale);
        var labelJob = Fonts.semiJob(11 * scale);

        double w = width(scale);
        double h = height(scale);

        panel(r, scale, x, y, w, h);

        double tx = x + 7 * scale;
        double ty = y + 5 * scale;

        if (showSpeed.value) {
            r.text(labelJob, "Скор", tx, ty, t.textSecondary, false);
            String v = String.format("%.2f м/с", HudStats.speed());
            r.text(job, v, tx + 34 * scale, ty, t.text, false);
            ty += 14 * scale;
        }

        if (showCoords.value) {
            r.text(labelJob, "Позиция", tx, ty, t.textSecondary, false);
            String v = String.format("%d %d %d",
                (int) mc.player.getX(), (int) mc.player.getY(), (int) mc.player.getZ());
            r.text(job, v, tx + 52 * scale, ty, t.text, false);
            ty += 14 * scale;
        }

        if (showFacing.value) {
            r.text(labelJob, "Напр", tx, ty, t.textSecondary, false);
            r.text(job, HudStats.facing(mc), tx + 30 * scale, ty, t.text, false);
        }
    }
}
