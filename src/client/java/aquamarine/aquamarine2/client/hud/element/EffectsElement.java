package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Active status effects: the game's own effect icon, name, level and time left. The icon fades in and
 * out when fewer than ten seconds remain, faster as the end gets closer.
 */
public final class EffectsElement extends HudElement {
    private static final float ROW = 20f;
    private static final float PAD = 8f;
    private static final float ICON = 14f;
    private static final float NAME = 9f;
    private static final float TIME = 9f;
    private static final String[] ROMAN = {"", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};

    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Map<String, Odometer> timers = new HashMap<>();
    private final Map<String, Float> phases = new HashMap<>();
    private final List<Row> rows = new ArrayList<>();

    /** One effect line. {@code ticks} is the time left, negative for infinite effects. */
    private record Row(String key, RegistryEntry<StatusEffect> type, String name, String level, String time, int ticks) {
    }

    public EffectsElement() {
        super("effects", "Эффекты", Icons.FLASK, 0f, 0.3f);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.editing || frame.player != null && !frame.player.getStatusEffects().isEmpty();
    }

    private void collect(HudFrame frame) {
        rows.clear();
        if (frame.player != null) {
            for (StatusEffectInstance effect : frame.player.getStatusEffects()) {
                if (!effect.shouldShowIcon()) {
                    continue;
                }
                RegistryEntry<StatusEffect> type = effect.getEffectType();
                int amp = effect.getAmplifier();
                String level = amp < ROMAN.length ? ROMAN[amp] : String.valueOf(amp + 1);
                if (effect.isInfinite()) {
                    rows.add(new Row(effect.getTranslationKey(), type, type.value().getName().getString(), level, "\u2014", -1));
                } else {
                    int ticks = Math.max(0, effect.getDuration());
                    rows.add(new Row(effect.getTranslationKey(), type, type.value().getName().getString(), level, format(ticks / 20), ticks));
                }
            }
        }
        if (rows.isEmpty() && frame.editing) {
            // placeholder rows so the block can be placed in the layout editor
            rows.add(new Row("sample.speed", StatusEffects.SPEED, StatusEffects.SPEED.value().getName().getString(), "II", "1:24", 1680));
            rows.add(new Row("sample.fire", StatusEffects.FIRE_RESISTANCE,
                    StatusEffects.FIRE_RESISTANCE.value().getName().getString(), "", "7:40", 9200));
        }
    }

    private static String format(int seconds) {
        return seconds >= 3600
                ? String.format(Locale.ROOT, "%d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60)
                : String.format(Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60);
    }

    /** Width of a time string with every digit at the tabular advance, so the countdown never jitters. */
    private static float timeWidth(String time) {
        float digit = Fonts.TEXT_BOLD.digitAdvance() * TIME / Fonts.TEXT_BOLD.base();
        float w = 0f;
        for (int i = 0; i < time.length(); i++) {
            char ch = time.charAt(i);
            w += ch >= '0' && ch <= '9' ? digit : Fonts.TEXT_BOLD.width(String.valueOf(ch), TIME);
        }
        return w;
    }

    private static float nameWidth(Row row) {
        float w = Fonts.TEXT.width(row.name, NAME);
        if (!row.level.isEmpty()) {
            w += 4f + Fonts.TEXT_BOLD.width(row.level, NAME);
        }
        return w;
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        float nameW = 0f;
        float timeW = 0f;
        for (Row row : rows) {
            nameW = Math.max(nameW, nameWidth(row));
            timeW = Math.max(timeW, timeWidth(row.time));
        }
        float tw = PAD + ICON + 8f + nameW + 16f + timeW + PAD;
        float th = PAD * 2f + rows.size() * ROW - 4f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(60f, panelW.update(frame.dt, tw));
        height = Math.max(ROW, panelH.update(frame.dt, th));
    }

    /**
     * Icon opacity. Above ten seconds it is solid; below, it eases between full and faint on a sine whose
     * rate rises from about one to three cycles per second as the effect runs out.
     */
    private float iconAlpha(Row row, float dt) {
        if (row.ticks < 0 || row.ticks > 200) {
            phases.remove(row.key);
            return 1f;
        }
        float left = row.ticks / 200f;
        float rate = 1f + 2f * (1f - left);
        float phase = phases.getOrDefault(row.key, 0f) + dt * rate * (float) (Math.PI * 2.0);
        phases.put(row.key, phase % (float) (Math.PI * 2.0));
        return 0.62f + 0.38f * (float) Math.cos(phase);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        frame.panel(c, Shape.rect(x, y, width, height, 10f));
        c.pushClip(x, y, width, height);
        SpriteAtlasTexture atlas = Canvas.spriteAtlas();
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float cy = y + PAD + ROW * 0.5f - 2f + i * ROW;
            if (atlas != null) {
                Sprite sprite = atlas.getSprite(InGameHud.getEffectTexture(row.type));
                c.sprite(sprite, x + PAD, cy - ICON * 0.5f, ICON, ICON,
                        Canvas.multiplyAlpha(0xFFFFFFFF, iconAlpha(row, frame.dt)));
            }
            float tx = x + PAD + ICON + 8f;
            float adv = c.text(Fonts.TEXT, row.name, tx, cy, NAME, Theme.TEXT);
            if (!row.level.isEmpty()) {
                c.text(Fonts.TEXT_BOLD, row.level, tx + adv + 4f, cy, NAME, Theme.TEXT_DIM);
            }
            boolean ending = row.ticks >= 0 && row.ticks <= 200;
            timers.computeIfAbsent(row.key, k -> new Odometer())
                    .draw(c, Fonts.TEXT_BOLD, row.time, x + width - PAD, cy, TIME, ending ? Theme.WARN : Theme.TEXT_DIM, frame.dt);
        }
        c.popClip();
        if (timers.size() > 48) {
            timers.clear();
        }
    }
}
