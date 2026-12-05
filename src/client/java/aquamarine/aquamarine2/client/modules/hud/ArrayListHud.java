package aquamarine.aquamarine2.client.modules.hud;

import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Module;
import aquamarine.aquamarine2.client.core.ModuleManager;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;

import java.util.ArrayList;
import java.util.List;

/**
 * Active module list in the top-left corner.
 */
public class ArrayListHud extends HudElement {
    private static ArrayListHud instance;

    public enum Align { LEFT, RIGHT }

    public final Setting.Bool showCategory = add(new Setting.Bool("Показывать категорию", false));

    private final List<Entry> entries = new ArrayList<>();
    private long lastSort;

    private static class Entry {
        Module module;
        Anim anim = new Anim(0, 12);
        double width;
    }

    public ArrayListHud() {
        super(Category.HUD, "ArrayList", "Список активных модулей");
        instance = this;
    }

    public static ArrayListHud get() {
        return instance;
    }

    @Override
    public double width(double scale) {
        double w = 0;
        var job = Fonts.semiJob(12.5 * scale);
        for (Entry e : entries) {
            if (e.anim.value() < 0.02) continue;
            w = Math.max(w, e.width);
        }
        return w + 10 * scale;
    }

    @Override
    public double height(double scale) {
        double n = 0;
        for (Entry e : entries) n += e.anim.value();
        return n * 14 * scale + 2 * scale;
    }

    @Override
    public void render(Renderer2D r, double scale) {
        Theme t = theme();
        var job = Fonts.semiJob(12.5 * scale);

        rebuild(job);

        // Sort: enabled first, then by width descending (visual stability)
        long now = System.currentTimeMillis();
        if (now - lastSort > 500) {
            entries.sort((a, b) -> {
                if (a.module.isEnabled() != b.module.isEnabled()) return a.module.isEnabled() ? -1 : 1;
                return Double.compare(b.width, a.width);
            });
            lastSort = now;
        }

        double y = this.y;
        double x = this.x;

        for (Entry e : entries) {
            e.anim.update(1.0 / 60.0);
            double a = e.anim.value();
            if (a < 0.01) continue;

            Module m = e.module;
            double tw = job.width(label(m));
            e.width = tw;

            double slide = (1 - a) * 14 * scale;
            Color col = Color.lerp(t.textSecondary, new Color(t.accent.r, t.accent.g, t.accent.b, 255), a);
            col = col.alpha(a);

            int alpha = (int) (255 * a);

            // Accent bar
            r.roundRect(x + slide, y, 2.5 * scale, 13 * scale, 1.2 * scale,
                new Color(t.accent.r, t.accent.g, t.accent.b, alpha));
            r.text(job, label(m), x + slide + 7 * scale, y + 1 * scale, col, false);

            y += 14 * scale * a;
        }
    }

    private String label(Module m) {
        if (showCategory.value) {
            String cat = m.category.title;
            return cat.substring(0, Math.min(3, cat.length())) + " · " + m.name;
        }
        return m.name;
    }

    private void rebuild(Fonts.FontJob job) {
        List<Module> active = new ArrayList<>(ModuleManager.enabled());

        // Remove dead entries
        entries.removeIf(e -> !active.contains(e.module));

        // Add new ones
        for (Module m : active) {
            boolean found = false;
            for (Entry e : entries) {
                if (e.module == m) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                Entry e = new Entry();
                e.module = m;
                e.width = job.width(label(m));
                e.anim.setValue(0);
                e.anim.setTarget(1);
                entries.add(e);
            }
        }
    }
}
