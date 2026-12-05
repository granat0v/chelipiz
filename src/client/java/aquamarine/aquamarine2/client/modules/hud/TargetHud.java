package aquamarine.aquamarine2.client.modules.hud;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.render.AquamarineIcons;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

/**
 * Health card of the current attack/hurt target.
 */
public class TargetHud extends HudElement {
    private static TargetHud instance;

    private LivingEntity target;
    private final Anim hp = new Anim(1, 14);
    private long lastSeen;

    public final Setting.Bool showDistance = add(new Setting.Bool("Дистанция", true));

    public TargetHud() {
        super(Category.HUD, "TargetHUD", "Информация о цели");
        instance = this;
    }

    public static TargetHud get() {
        return instance;
    }

    @Override
    public double width(double scale) {
        return 168 * scale;
    }

    @Override
    public double height(double scale) {
        return 40 * scale;
    }

    public void setTarget(LivingEntity entity) {
        if (entity != target && entity != null) {
            hp.setValue(1);
        }
        target = entity;
        lastSeen = System.currentTimeMillis();
    }

    @Override
    public void render(Renderer2D r, double scale) {
        MinecraftClient mc = MinecraftClient.getInstance();

        // Crosshair target
        Entity crosshair = mc.targetedEntity;
        if (crosshair instanceof LivingEntity living && living != mc.player) {
            setTarget(living);
        }

        if (target != null && (System.currentTimeMillis() - lastSeen > 3000 || !target.isAlive())) {
            target = null;
        }

        if (target == null) return;

        Theme t = theme();
        var nameJob = Fonts.semiJob(12 * scale);
        var subJob = Fonts.mainJob(10.5 * scale);

        double w = width(scale);
        double h = height(scale);
        double x = this.x;
        double y = this.y;

        panel(r, scale, x, y, w, h);

        // Avatar circle
        double avSize = 26 * scale;
        double ax = x + 8 * scale;
        double ay = y + (h - avSize) / 2;

        Color accent = new Color(t.accent.r, t.accent.g, t.accent.b, 255);
        r.circle(ax + avSize / 2, ay + avSize / 2, avSize / 2 + 1.5 * scale,
                new Color(t.accent.r, t.accent.g, t.accent.b, 70));
        r.circle(ax + avSize / 2, ay + avSize / 2, avSize / 2,
                new Color(t.accent.r, t.accent.g, t.accent.b, 40));
        AquamarineIcons.draw(r, AquamarineIcons.PLAYER, ax + 5 * scale, ay + 4.5 * scale, avSize - 10 * scale, Color.WHITE.alpha(0.95));

        double tx = ax + avSize + 8 * scale;

        // Name
        String name = target.getName().getString();
        name = name.length() > 14 ? name.substring(0, 13) + "..." : name;
        r.text(nameJob, name, tx, y + 6 * scale, t.text, false);

        // HP bar
        float maxHp = Math.max(target.getMaxHealth(), 1);
        float curHp = Math.max(target.getHealth(), 0);
        hp.setTarget(curHp / maxHp);
        hp.update(1.0 / 60.0);

        double barX = tx;
        double barY = y + h - 14 * scale;
        double barW = w - (tx - x) - 10 * scale;
        double barH = 3.5 * scale;

        r.roundRect(barX, barY, barW, barH, barH / 2, new Color(255, 255, 255, 28));

        Color hpColor = hp.value() > 0.55 ? new Color(87, 217, 140, 255)
            : hp.value() > 0.28 ? new Color(240, 190, 70, 255)
            : new Color(235, 80, 80, 255);

        if (t.glowEnabled) {
            r.glow(barX, barY - barH, Math.max(4, barW * hp.value()), barH * 3, barH,
                    0.9, hpColor.alpha(0.5));
        }
        r.roundRect(barX, barY, Math.max(2, barW * hp.value()), barH, barH / 2, hpColor);

        // Sub info
        String info;
        if (showDistance.value) {
            double dist = mc.player != null && mc.player.distanceTo(target) >= 0
                ? mc.player.distanceTo(target) : 0;
            info = String.format("%.1f м  %d/%d", dist, (int) curHp, (int) maxHp);
        } else {
            info = String.format("%d/%d HP", (int) curHp, (int) maxHp);
        }
        r.text(subJob, info, barX, barY - subJob.height() - 3 * scale, t.textSecondary, false);
    }
}
