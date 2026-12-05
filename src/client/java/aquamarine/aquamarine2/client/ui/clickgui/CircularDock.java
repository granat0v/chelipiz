package aquamarine.aquamarine2.client.ui.clickgui;

import aquamarine.aquamarine2.client.Aquamarine;
import aquamarine.aquamarine2.client.api.Category;
import aquamarine.aquamarine2.client.render.FontRenderer;
import aquamarine.aquamarine2.client.render.Renderer;
import aquamarine.aquamarine2.client.render.VectorIcons;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import aquamarine.aquamarine2.client.theme.ThemeSettings;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import aquamarine.aquamarine2.client.util.Maths;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Bottom-center circular icon dock replacing traditional sidebars and page tabs.
 * Each category and the Themes page is a circular button with smooth hover lift,
 * luminous shader glow, crisp vector iconography, and floating hover tooltip.
 */
public final class CircularDock {

    public static final class DockButton {
        public final Category category; // Category.THEME represents the dedicated Themes page
        public final Anim hoverAnim = new Anim(0f);
        public final Anim activeAnim = new Anim(0f);
        public float cx, cy, r;

        public DockButton(Category category) {
            this.category = category;
        }
    }

    private final List<DockButton> buttons = new ArrayList<>();
    private float capsuleX, capsuleY, capsuleW, capsuleH;

    public CircularDock() {
        rebuild();
    }

    public void rebuild() {
        buttons.clear();
        for (Category c : Aquamarine.get().modules().activeCategories()) {
            buttons.add(new DockButton(c));
        }
        buttons.add(new DockButton(Category.THEME));
    }

    public float reservedBottomSpace() {
        float ds = Aquamarine.get().themes().settings().dockScale;
        return 66f * ds;
    }

    public void render(float screenW, float screenH, Category active, double mx, double my, float alpha) {
        ThemeManager tm = Aquamarine.get().themes();
        Theme t = tm.current();
        ThemeSettings ts = tm.settings();
        FontRenderer p = Aquamarine.get().fonts().primary();

        float ds = ts.dockScale;
        float baseR = 17.5f * ds;
        float gap = 11f * ds;
        int n = buttons.size();

        float totalBtnsW = n * (baseR * 2f) + (n - 1) * gap;
        capsuleW = totalBtnsW + 22f * ds;
        capsuleH = baseR * 2f + 12f * ds;
        capsuleX = (screenW - capsuleW) * 0.5f;
        capsuleY = screenH - capsuleH - 13f * ds;

        // Subtle glass dock halo capsule behind the circular buttons
        Renderer.panelChrome(capsuleX, capsuleY, capsuleW, capsuleH, capsuleH * 0.5f, 0f, alpha * 0.94f, ts.blur, 0.70f);

        DockButton hoveredBtn = null;
        float startX = capsuleX + 11f * ds + baseR;
        float centerY = capsuleY + capsuleH * 0.5f;

        for (int i = 0; i < n; i++) {
            DockButton b = buttons.get(i);
            float bx = startX + i * (baseR * 2f + gap);

            boolean isHov = Math.hypot(mx - bx, my - centerY) <= baseR + 2.5f;
            boolean isAct = (b.category == active);

            b.hoverAnim.setTarget(isHov ? 1f : 0f);
            b.activeAnim.setTarget(isAct ? 1f : 0f);
            float hv = b.hoverAnim.update(ts.animSpeed * 1.45f);
            float ac = b.activeAnim.update(ts.animSpeed * 1.35f);

            float lift = (hv * 3.2f + ac * 1.8f) * ds;
            float r = baseR * (1f + hv * 0.08f + ac * 0.05f);
            float by = centerY - lift;

            b.cx = bx;
            b.cy = by;
            b.r = r;

            if (isHov) hoveredBtn = b;

            // Luminous circular shader glow on hover & active selection
            float glowStrength = Math.max(hv * 0.72f, ac);
            if (ts.glow && glowStrength > 0.02f) {
                int glowCol = b.category == Category.THEME ? tm.waveB() : tm.accent();
                Renderer.glow(bx - r, by - r, r * 2f, r * 2f, r,
                              ts.glowRadius * (0.75f + ac * 0.35f),
                              Color.mulAlpha(glowCol, 0.52f * ts.glowIntensity * glowStrength * alpha));
            }

            int fillBase = Color.lerp(t.surface, tm.headerBg(), 0.4f);
            int fillActive = Color.lerp(fillBase, Color.withAlpha(tm.accent(), 85), ac * 0.85f + hv * 0.35f);
            int ringCol = Color.lerp(t.border, tm.accent(), Math.max(ac, hv * 0.65f));

            Renderer.circleBorder(bx, by, r, Color.mulAlpha(fillActive, alpha),
                                  1.25f + ac * 0.45f, Color.mulAlpha(ringCol, alpha));

            if (ts.neon && ac > 0.05f) {
                Renderer.neonBorder(bx - r, by - r, r * 2f, r * 2f, r, 1.3f,
                                    tm.waveA(), tm.waveB(), 0.85f * ac * alpha, ts.neonSpeed);
            }

            int iconCol = Color.lerp(t.text2, 0xFFFFFFFF, Math.max(ac, hv * 0.8f));
            if (ac > 0.5f && !t.dark) iconCol = tm.accent();
            int finalIconCol = Color.mulAlpha(iconCol, alpha);

            float iconR = r * 0.46f;
            if (b.category == Category.THEME) {
                VectorIcons.drawThemesPalette(bx, by, iconR, finalIconCol);
            } else {
                VectorIcons.drawCategory(b.category, bx, by, iconR, finalIconCol);
            }

            // Active luminous dot beneath the circle
            if (ac > 0.03f) {
                Renderer.circle(bx, capsuleY + capsuleH - 3.2f * ds, 1.8f * ds * ac,
                                Color.mulAlpha(tm.accent(), alpha * ac));
            }
        }

        // Clean floating tooltip pill above hovered circular icon
        if (hoveredBtn != null) {
            float hv = hoveredBtn.hoverAnim.value();
            if (hv > 0.08f) {
                String label = hoveredBtn.category.label;
                float fs = ts.fontScale;
                float tw = p.width(label, 0.86f * fs) + 14f;
                float th = 18f * fs;
                float tx = hoveredBtn.cx - tw * 0.5f;
                float ty = hoveredBtn.cy - hoveredBtn.r - th - 6f * ds;
                float ta = alpha * hv;
                Renderer.panelChrome(tx, ty, tw, th, th * 0.5f, 0f, ta, ts.blur, 0.5f);
                p.drawCentered(label, hoveredBtn.cx, ty + (th - p.height(0.86f * fs)) * 0.5f,
                               0.86f * fs, Color.mulAlpha(t.text, ta));
            }
        }
    }

    public boolean mouseClicked(double mx, double my, int button, Consumer<Category> onSelect) {
        if (button != 0) return false;
        for (DockButton b : buttons) {
            if (Math.hypot(mx - b.cx, my - b.cy) <= b.r + 3f) {
                onSelect.accept(b.category);
                return true;
            }
        }
        return Maths.inBounds(mx, my, capsuleX, capsuleY, capsuleW, capsuleH);
    }

    public boolean isHovered(double mx, double my) {
        return Maths.inBounds(mx, my, capsuleX - 4f, capsuleY - 8f, capsuleW + 8f, capsuleH + 14f);
    }
}
