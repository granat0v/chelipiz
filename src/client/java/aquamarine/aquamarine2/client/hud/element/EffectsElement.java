package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** Active status effects with their level and a rolling countdown. Replaces the vanilla effect icons. */
public final class EffectsElement extends HudElement {
    private static final float ROW = 15f;
    private static final float PAD = 8f;
    private static final float SIZE = 9f;
    private static final String[] ROMAN = {"", " II", " III", " IV", " V", " VI", " VII", " VIII", " IX", " X"};

    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim panelH = new Anim(-1f, 12f);
    private final Map<String, Odometer> timers = new HashMap<>();
    private final List<Row> rows = new ArrayList<>();

    private record Row(String key, String name, int color, String time, boolean ending) {
    }

    public EffectsElement() {
        super("effects", "Эффекты", Icons.FLASK, 0f, 0.3f);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.player != null && !frame.player.getStatusEffects().isEmpty();
    }

    private void collect(HudFrame frame) {
        rows.clear();
        if (frame.player != null) {
            for (StatusEffectInstance effect : frame.player.getStatusEffects()) {
                if (!effect.shouldShowIcon()) {
                    continue;
                }
                StatusEffect type = effect.getEffectType().value();
                int amp = effect.getAmplifier();
                String level = amp < ROMAN.length ? ROMAN[amp] : " " + (amp + 1);
                String time;
                boolean ending = false;
                if (effect.isInfinite()) {
                    time = "\u2014";
                } else {
                    int seconds = Math.max(0, effect.getDuration() / 20);
                    time = seconds >= 3600
                            ? String.format(Locale.ROOT, "%d:%02d:%02d", seconds / 3600, seconds / 60 % 60, seconds % 60)
                            : String.format(Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60);
                    ending = seconds < 10;
                }
                rows.add(new Row(effect.getTranslationKey(), type.getName().getString() + level,
                        0xFF000000 | type.getColor(), time, ending));
            }
        }
        if (rows.isEmpty() && frame.editing) {
            rows.add(new Row("sample.speed", "Скорость II", 0xFF33EBFF, "1:24", false));
            rows.add(new Row("sample.fire", "Огнестойкость", 0xFFFF9900, "7:40", false));
        }
    }

    @Override
    protected void layout(HudFrame frame) {
        collect(frame);
        float nameW = 0f;
        float timeW = 0f;
        for (Row row : rows) {
            nameW = Math.max(nameW, Fonts.TEXT.width(row.name, SIZE));
            timeW = Math.max(timeW, Fonts.TEXT_BOLD.width(row.time, SIZE));
        }
        float tw = PAD + 10f + nameW + 16f + timeW + PAD;
        float th = PAD * 2f + rows.size() * ROW - 2f;
        if (panelW.get() < 0f) {
            panelW.snap(tw);
            panelH.snap(th);
        }
        width = Math.max(60f, panelW.update(frame.dt, tw));
        height = Math.max(ROW, panelH.update(frame.dt, th));
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (rows.isEmpty()) {
            return;
        }
        frame.panel(c, Shape.rect(x, y, width, height, 10f));
        c.pushClip(x, y, width, height);
        float pulse = 0.55f + 0.45f * (float) Math.cos(System.nanoTime() / 1.0e9 * 6.0);
        for (int i = 0; i < rows.size(); i++) {
            Row row = rows.get(i);
            float cy = y + PAD + ROW * 0.5f - 1f + i * ROW;
            c.pushAlpha(row.ending ? pulse : 1f);
            c.circle(x + PAD + 3f, cy, 2.6f, row.color);
            c.text(Fonts.TEXT, row.name, x + PAD + 10f, cy, SIZE, Theme.TEXT);
            timers.computeIfAbsent(row.key, k -> new Odometer())
                    .draw(c, Fonts.TEXT_BOLD, row.time, x + width - PAD, cy, SIZE, Colors.lerp(Theme.TEXT_DIM, Theme.WARN, row.ending ? 1f : 0f), frame.dt);
            c.popAlpha();
        }
        c.popClip();
    }
}
