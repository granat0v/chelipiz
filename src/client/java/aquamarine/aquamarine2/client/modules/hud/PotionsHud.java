package aquamarine.aquamarine2.client.modules.hud;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;

import java.util.ArrayList;
import java.util.List;

/**
 * Active potion effects with timers.
 */
public class PotionsHud extends HudElement {
    private static PotionsHud instance;

    public PotionsHud() {
        super(Category.HUD, "Potions", "Активные эффекты зелий");
        instance = this;
    }

    public static PotionsHud get() {
        return instance;
    }

    private List<StatusEffectInstance> effects() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return List.of();

        List<StatusEffectInstance> out = new ArrayList<>();
        for (StatusEffectInstance e : mc.player.getStatusEffects()) {
            out.add(e);
        }
        return out;
    }

    private String nameOf(StatusEffectInstance e) {
        StatusEffect type = e.getEffectType().value();
        String key = type.getName().getString();
        return key.length() > 14 ? key.substring(0, 13) + "..." : key;
    }

    private String timeOf(StatusEffectInstance e) {
        int seconds = e.getDuration() / 20;
        if (seconds >= 3600) {
            return String.format("%d:%02d:%02d", seconds / 3600, (seconds % 3600) / 60, seconds % 60);
        }
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    @Override
    public double width(double scale) {
        var job = Fonts.mainJob(11 * scale);
        var timeJob = Fonts.monoJob(10 * scale);
        double w = 0;
        for (StatusEffectInstance e : effects()) {
            double row = job.width(nameOf(e)) + timeJob.width(timeOf(e)) + 30 * scale;
            w = Math.max(w, row);
        }
        return w + 14 * scale;
    }

    @Override
    public double height(double scale) {
        int n = effects().size();
        if (n == 0) return 14 * scale;
        return n * 16 * scale + 10 * scale;
    }

    @Override
    public void render(Renderer2D r, double scale) {
        Theme t = theme();
        var job = Fonts.mainJob(11 * scale);
        var timeJob = Fonts.monoJob(10 * scale);

        List<StatusEffectInstance> effects = effects();
        if (effects.isEmpty()) return;

        double w = width(scale);
        double h = height(scale);

        panel(r, scale, x, y, w, h);

        double ty = y + 6 * scale;
        double tx = x + 7 * scale;

        for (StatusEffectInstance e : effects) {
            boolean good = e.getEffectType().value().isBeneficial();

            Color dotColor = good ? new Color(87, 217, 140, 255) : new Color(235, 90, 90, 255);
            r.circle(tx + 3 * scale, ty + 6 * scale, 3 * scale, dotColor);

            r.text(job, nameOf(e), tx + 12 * scale, ty, t.text, false);
            String time = timeOf(e);
            r.text(timeJob, time, x + w - timeJob.width(time) - 7 * scale, ty + 0.8 * scale, t.textSecondary, false);

            ty += 16 * scale;
        }
    }
}
