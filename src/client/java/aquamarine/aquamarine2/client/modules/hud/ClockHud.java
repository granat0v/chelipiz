package aquamarine.aquamarine2.client.modules.hud;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.render.AquamarineIcons;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Color;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Clock with date.
 */
public class ClockHud extends HudElement {
    private static ClockHud instance;

    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter SECS = DateTimeFormatter.ofPattern("ss");
    private static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM");

    public final Setting.Bool showSeconds = add(new Setting.Bool("Секунды", true));
    public final Setting.Bool showDate = add(new Setting.Bool("Дата", true));

    public ClockHud() {
        super(Category.HUD, "Clock", "Часы и дата");
        instance = this;
    }

    public static ClockHud get() {
        return instance;
    }

    @Override
    public double width(double scale) {
        var job = Fonts.monoJob(15 * scale);
        var small = Fonts.monoJob(10 * scale);
        var sec = Fonts.monoJob(10 * scale);

        LocalTime now = LocalTime.now();
        double w = job.width(now.format(TIME)) + 16 * scale;
        if (showSeconds.value) w += sec.width(now.format(SECS)) + 5 * scale;
        if (showDate.value) w += small.width(now.format(DATE)) + 8 * scale;
        return w + 12 * scale;
    }

    @Override
    public double height(double scale) {
        return 26 * scale;
    }

    @Override
    public void render(Renderer2D r, double scale) {
        Theme t = theme();
        var job = Fonts.monoJob(15 * scale);
        var small = Fonts.monoJob(10 * scale);
        var sec = Fonts.monoJob(10 * scale);

        LocalTime now = LocalTime.now();
        double w = width(scale);
        double h = height(scale);

        panel(r, scale, x, y, w, h);

        AquamarineIcons.draw(r, AquamarineIcons.CLOCK, x + 8 * scale, y + (h - 12 * scale) / 2, 12 * scale,
            new Color(t.accent.r, t.accent.g, t.accent.b, 220));

        double tx = x + 26 * scale;
        double ty = y + (h - job.height()) / 2;

        r.text(job, now.format(TIME), tx, ty, t.text, false);
        tx += job.width(now.format(TIME)) + 5 * scale;

        if (showSeconds.value) {
            r.text(sec, now.format(SECS), tx, y + (h - sec.height()) / 2 + 1 * scale, t.accent, false);
            tx += sec.width(now.format(SECS)) + 4 * scale;
        }

        if (showDate.value) {
            r.text(small, now.format(DATE), tx, y + (h - small.height()) / 2 + 1 * scale, t.textSecondary, false);
        }
    }
}
