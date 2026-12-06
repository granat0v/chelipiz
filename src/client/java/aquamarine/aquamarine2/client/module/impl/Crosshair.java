package aquamarine.aquamarine2.client.module.impl;

import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ColorSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import net.minecraft.client.MinecraftClient;

/** Replaces the vanilla crosshair with four lines and an optional dot, drawn by the Aquamarine renderer. */
public final class Crosshair extends Module {
    private final NumberSetting length = add(new NumberSetting("Длина линий", 5, 1, 14, 0.5, " px"));
    private final NumberSetting gap = add(new NumberSetting("Зазор", 2.5, 0, 10, 0.5, " px"));
    private final NumberSetting thickness = add(new NumberSetting("Толщина", 1.5, 0.5, 4, 0.25, " px"));
    private final BoolSetting dot = add(new BoolSetting("Точка в центре", false));
    private final BoolSetting outline = add(new BoolSetting("Обводка", true));
    private final BoolSetting cooldown = add(new BoolSetting("Готовность удара", true));
    private final ColorSetting color = add(new ColorSetting("Цвет", 0xFFFFFFFF, true));

    public Crosshair() {
        super("Crosshair", "Свой прицел вместо стандартного", Category.VISUALS);
    }

    /** True when our crosshair replaces the vanilla one this frame. */
    public static boolean replacesVanilla() {
        MinecraftClient client = MinecraftClient.getInstance();
        return ModuleManager.get(Crosshair.class).isEnabled() && client.options.getPerspective().isFirstPerson();
    }

    public static boolean shouldDraw(MinecraftClient client) {
        return replacesVanilla() && client.player != null && !client.options.hudHidden
                && (client.currentScreen == null || client.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen);
    }

    public void draw(Canvas c, float screenW, float screenH) {
        MinecraftClient client = MinecraftClient.getInstance();
        // keep lines on whole framebuffer pixels so they stay crisp
        float px = 1f / c.scale();
        float cx = Math.round(screenW * 0.5f / px) * px;
        float cy = Math.round(screenH * 0.5f / px) * px;
        float t = Math.max(px, Math.round(thickness.get().floatValue() / px) * px);
        float g = gap.get().floatValue();
        float l = length.get().floatValue();
        int col = color.argb();
        int edge = Colors.withAlpha(Theme.SHADOW, Math.round((col >>> 24) * 0.55f));
        float[][] bars = {
                {cx - t * 0.5f, cy - g - l, t, l},
                {cx - t * 0.5f, cy + g, t, l},
                {cx - g - l, cy - t * 0.5f, l, t},
                {cx + g, cy - t * 0.5f, l, t},
        };
        if (outline.enabled()) {
            for (float[] b : bars) {
                c.rect(b[0] - px, b[1] - px, b[2] + px * 2f, b[3] + px * 2f, 0f, edge);
            }
            if (dot.enabled()) {
                c.rect(cx - t * 0.5f - px, cy - t * 0.5f - px, t + px * 2f, t + px * 2f, 0f, edge);
            }
        }
        for (float[] b : bars) {
            c.rect(b[0], b[1], b[2], b[3], 0f, col);
        }
        if (dot.enabled()) {
            c.rect(cx - t * 0.5f, cy - t * 0.5f, t, t, 0f, col);
        }
        if (cooldown.enabled() && client.player != null) {
            float progress = client.player.getAttackCooldownProgress(0f);
            if (progress < 1f) {
                float w = (g + l) * 2f;
                float y = cy + g + l + 4f;
                c.rect(cx - w * 0.5f, y, w, t, 0f, edge);
                c.rect(cx - w * 0.5f, y, w * progress, t, 0f, col);
            }
        }
    }
}
