package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.client.Aquamarine2Client;
import aquamarine.aquamarine2.client.core.Category;
import aquamarine.aquamarine2.client.core.Module;
import aquamarine.aquamarine2.client.core.ModuleManager;
import aquamarine.aquamarine2.client.core.Setting;
import aquamarine.aquamarine2.client.gui.theme.Theme;
import aquamarine.aquamarine2.client.gui.theme.ThemeManager;
import aquamarine.aquamarine2.client.gui.theme.Themes;
import aquamarine.aquamarine2.client.modules.hud.HudElement;
import aquamarine.aquamarine2.client.modules.misc.InterfaceModule;
import aquamarine.aquamarine2.client.render.AquamarineIcons;
import aquamarine.aquamarine2.client.render.BlurRenderer;
import aquamarine.aquamarine2.client.render.Fonts;
import aquamarine.aquamarine2.client.render.Renderer2D;
import aquamarine.aquamarine2.client.util.Anim;
import aquamarine.aquamarine2.client.util.Color;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Aquamarine ClickGui.
 * Panels with tinted headers and shader neon waves, icon dock at the bottom,
 * per-panel resize/center controls, themes page with 70 presets.
 */
public class ClickGui extends Screen {
    public enum Page {
        RENDER(AquamarineIcons.EYE), PLAYER(AquamarineIcons.PLAYER), MISC(AquamarineIcons.GRID),
        HUD(AquamarineIcons.LAYERS), THEMES(AquamarineIcons.PALETTE), CONFIG(AquamarineIcons.KEY);

        public final int icon;

        Page(int icon) {
            this.icon = icon;
        }
    }

    private static final double PANEL_W = 218;
    private static final double HEADER_H = 30;
    private static final double COL_GAP = 12;
    private static final double TOP = 20;
    private static final int DOCK_COUNT = Page.values().length + 1; // + search

    private Page page = Page.RENDER;
    private boolean searchMode = false;
    private String searchQuery = "";

    private final Anim openAnim = new Anim(0, 9);
    private final Anim pageAnim = new Anim(1, 8);
    private final Anim dockAnim = new Anim(0, 14);
    private final Anim searchAnim = new Anim(0, 12);
    private boolean closing = false;

    private final Widgets.Zones zones = new Widgets.Zones();

    private final Map<String, Panel> panelsById = new LinkedHashMap<>();
    private final List<Panel> visiblePanels = new ArrayList<>();

    private Module bindListening;
    private long bindListeningUntil;

    // Interaction state
    private Panel dragPanel;
    private double dragOffX, dragOffY;
    private Panel resizePanel;
    private double resizeStartY, resizeStartH;
    private Widgets.Zone dragSlider;
    private double pressX, pressY;
    private boolean pressMoved;

    private double lastFrame = System.currentTimeMillis();

    public ClickGui() {
        super(Text.literal("Aquamarine"));
    }

    // ------------------------------------------------------------------
    // Panels
    // ------------------------------------------------------------------

    public static class Panel {
        public final String id;
        public final String title;
        public final int icon;
        public final Module module;          // null for custom panels
        public final Content content;        // null for module panels
        public final int column;

        public double baseX, baseY;
        public double dragX, dragY;
        public double height = 340;
        public double contentHeight = 200;
        public final Anim collapsed = new Anim(0, 16);
        public final Anim scroll = new Anim(0, 18);

        public Panel(String id, String title, int icon, Module module, Content content, int column) {
            this.id = id;
            this.title = title;
            this.icon = icon;
            this.module = module;
            this.content = content;
            this.column = column;
        }

        public interface Content {
            /** Draws panel content and returns consumed height. */
            double render(Renderer2D r, Theme t, Panel p, double x, double y, double w, double delta);
        }
    }

    private Panel modulePanel(Module m, int column) {
        String id = "m_" + m.name;
        return panelsById.computeIfAbsent(id, k -> new Panel(k, m.name, iconOf(m), m, null, column));
    }

    private Panel customPanel(String id, String title, int icon, int column, Panel.Content content) {
        return panelsById.computeIfAbsent(id, k -> new Panel(k, title, icon, null, content, column));
    }

    private static int iconOf(Module m) {
        if (m instanceof HudElement) return AquamarineIcons.LAYERS;
        return switch (m.category) {
            case RENDER -> AquamarineIcons.EYE;
            case PLAYER -> AquamarineIcons.PLAYER;
            default -> AquamarineIcons.GRID;
        };
    }

    private void buildVisiblePanels() {
        visiblePanels.clear();

        if (searchMode) {
            String q = searchQuery.toLowerCase(Locale.ROOT).trim();
            int col = 0;
            for (Module m : ModuleManager.all()) {
                if (q.isEmpty() || m.name.toLowerCase(Locale.ROOT).contains(q)
                    || m.description.toLowerCase(Locale.ROOT).contains(q)) {
                    visiblePanels.add(modulePanel(m, col));
                    col = 1 - col;
                }
            }
            return;
        }

        switch (page) {
            case THEMES -> {
                visiblePanels.add(customPanel("themes", "Темы", AquamarineIcons.PALETTE, 0, this::renderThemesGrid));
                visiblePanels.add(customPanel("themesettings", "Настройки вида", AquamarineIcons.SLIDERS, 1, this::renderThemeSettings));
            }
            case CONFIG -> {
                visiblePanels.add(customPanel("binds", "Бинды", AquamarineIcons.KEY, 0, this::renderBinds));
                visiblePanels.add(customPanel("client", "Клиент", AquamarineIcons.INFO, 1, this::renderClientSettings));
            }
            default -> {
                List<Module> mods = ModuleManager.byCategory(switch (page) {
                    case RENDER -> Category.RENDER;
                    case PLAYER -> Category.PLAYER;
                    case MISC -> Category.MISC;
                    case HUD -> Category.HUD;
                    default -> Category.RENDER;
                });

                int col = 0;
                for (Module m : mods) {
                    visiblePanels.add(modulePanel(m, col));
                    col = 1 - col;
                }
            }
        }
    }

    // ------------------------------------------------------------------
    // Screen lifecycle
    // ------------------------------------------------------------------

    @Override
    protected void init() {
        closing = false;
        openAnim.setValue(0);
        openAnim.setTarget(1);
    }

    @Override
    public boolean shouldPause() {
        InterfaceModule im = InterfaceModule.get();
        return im != null && im.pauseWorld.value;
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return true;
    }

    /** Fully replaces the vanilla screen background (gradient/blur) with our own shader blur. */
    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    }

    /** Starts the smooth close animation. */
    public void beginClose() {
        if (closing) return;
        closing = true;
        openAnim.setTarget(0);
    }

    @Override
    public void removed() {
        openAnim.setValue(0);
        closing = false;
    }

    // ------------------------------------------------------------------
    // Render
    // ------------------------------------------------------------------

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
        if (!Fonts.isReady()) return; // atlas not baked yet (or failed to load)

        Widgets.mouseX = mouseX;
        Widgets.mouseY = mouseY;

        long now = System.currentTimeMillis();
        double delta = Math.min(50, now - lastFrame) / 1000.0;
        lastFrame = now;
        if (delta <= 0) delta = 1.0 / 60.0;

        openAnim.update(delta);
        pageAnim.update(delta);
        searchAnim.update(delta);
        dockAnim.update(delta);

        if (closing && openAnim.isDone()) {
            this.client.setScreen(null);
            return;
        }

        // Background blur
        if (client.world != null) {
            InterfaceModule im = InterfaceModule.get();
            int strength = im != null ? im.blurStrength.value : 3;
            if (strength > 0) {
                BlurRenderer.get().renderBackground(strength, (float) openAnim.value());
            }
        }

        double sw = width;

        buildVisiblePanels();
        layoutPanels(sw);

        zones.clear();
        double open = openAnim.easeOut();
        double pageOffset = (1 - pageAnim.easeOut()) * 14;
        Renderer2D r = Renderer2D.INSTANCE;

        // Panels
        for (Panel p : visiblePanels) {
            p.collapsed.update(delta);
            p.scroll.update(delta);
            renderPanel(r, p, open, pageOffset, delta);
        }

        // Search bar
        if (searchAnim.value() > 0.01) {
            r.begin();
            r.setAlpha(open);
            renderSearchBar(r, sw);
            r.render(null);
        }

        // Dock
        r.begin();
        renderDock(r, sw, height, delta);
        renderHudEditorButton(r, sw);
        r.render(null);
    }

    /** Small "HUD" toggle pill in the top-right corner. */
    private void renderHudEditorButton(Renderer2D r, double sw) {
        Theme t = ThemeManager.get().current;
        double open = openAnim.easeOut();
        r.setAlpha(open);

        boolean editor = aquamarine.aquamarine2.client.gui.HudRenderer.INSTANCE.isEditorMode();
        double w = 34, h = 16;
        double x = sw - w - 10;
        double y = TOP - 6 + (1 - open) * -8;

        zones.add(new Widgets.Zone("hudeditor", "hudeditor", x, y, w, h, null, 0, 0));

        Color bg = editor ? new Color(t.accent.r, t.accent.g, t.accent.b, 70)
            : new Color(t.bg.r, t.bg.g, t.bg.b, (int) (t.bgAlpha * 1.1));
        if (editor && t.glowEnabled) {
            r.glow(x, y, w, h, h / 2, 0.8 * t.glowIntensity, new Color(t.accent.r, t.accent.g, t.accent.b, 90));
        }
        r.roundRect(x, y, w, h, h / 2, bg);
        r.border(x, y, w, h, h / 2, 1, editor
            ? new Color(t.accent.r, t.accent.g, t.accent.b, 210)
            : new Color(t.border.r, t.border.g, t.border.b, (int) t.borderAlpha));

        var job = Fonts.semiJob(9.5);
        r.text(job, "HUD", x + (w - job.width("HUD")) / 2, y + (h - job.height()) / 2,
            editor ? new Color(t.accent.r, t.accent.g, t.accent.b, 255) : t.textSecondary, false);
    }

    private void layoutPanels(double sw) {
        double blockW = PANEL_W * 2 + COL_GAP;
        double x0 = sw / 2 - blockW / 2;
        double[] colY = {TOP, TOP};

        for (Panel p : visiblePanels) {
            p.baseX = x0 + p.column * (PANEL_W + COL_GAP);
            p.baseY = colY[p.column];

            // Smooth layout: panels below slide while one is collapsing/expanding
            double ease = p.collapsed.easeOut();
            double h = HEADER_H + 2 + (6 + Math.min(p.height, p.contentHeight)) * (1 - ease);
            colY[p.column] += h + 10;
        }
    }

    private void renderPanel(Renderer2D r, Panel p, double open, double pageOffset, double delta) {
        Theme t = ThemeManager.get().current;

        double x = p.baseX + p.dragX;
        double y = p.baseY + p.dragY + pageOffset + (1 - open) * 26;
        double w = PANEL_W;

        double collapsed = p.collapsed.easeOut();
        double contentAvail = Math.min(p.height, p.contentHeight);
        double bodyH = contentAvail * (1 - collapsed) + 2 * collapsed;
        double panelH = HEADER_H + bodyH;

        // ---- Background batch ----
        r.begin();
        r.setAlpha(open);

        // Header drag zone (registered first so content zones get priority)
        zones.add(new Widgets.Zone(p.id + ":header", "header", x, y, w - 60, HEADER_H, null, 0, 0));

        if (t.shadowEnabled) {
            r.shadow(x, y + t.shadowOffsetY, w, panelH, t.radius, t.shadowSigma * 0.85,
                new Color(0, 0, 0, (int) (t.shadowAlpha * 0.85)));
        }

        Color bg = new Color(t.bg.r, t.bg.g, t.bg.b, (int) t.bgAlpha);
        r.roundRect(x, y, w, panelH, t.radius, bg);

        if (p.module != null && p.module.isEnabled() && t.glowEnabled) {
            r.glow(x, y, w, panelH, t.radius, 0.5 * t.glowIntensity, new Color(t.accent.r, t.accent.g, t.accent.b, 55));
        }

        // Neon waves in the body (shader-clipped to the rounded rect)
        if (t.waveCount > 0 && collapsed < 0.98) {
            r.waves(x, y + HEADER_H, w, Math.max(2, bodyH), t.radius,
                t.waveCount, t.waveSpeed, t.waveAmplitude,
                new Color(t.accent.r, t.accent.g, t.accent.b, (int) (t.accent.a * t.waveAlpha * (1 - collapsed))));
        }

        // Header tint (slightly darker)
        Color hdr = new Color(t.bgHeader.r, t.bgHeader.g, t.bgHeader.b, (int) t.bgHeaderAlpha);
        r.roundRect(x, y, w, HEADER_H, t.radius, hdr);
        r.roundRect(x, y + HEADER_H - t.radius, w, t.radius, 0, hdr); // square off bottom of header

        // Header hairline
        r.line(x + 8, y + HEADER_H, x + w - 8, y + HEADER_H, 1,
            new Color(t.border.r, t.border.g, t.border.b, (int) (t.borderAlpha * 0.7)));

        r.border(x, y, w, panelH, t.radius, 1,
            new Color(t.border.r, t.border.g, t.border.b, (int) t.borderAlpha));

        // Header content
        var titleJob = Fonts.semiJob(12.5);
        double tx = x + 10;

        // Module enabled dot
        if (p.module != null) {
            boolean on = p.module.isEnabled();
            Anim dot = zones.anim(p.id + ":dot", 14);
            dot.setTarget(on ? 1 : 0);
            dot.update(delta);

            Color dotCol = Color.lerp(new Color(120, 128, 140, 140), new Color(t.accent.r, t.accent.g, t.accent.b, 255), dot.value());
            if (on && t.glowEnabled) {
                r.glow(tx - 2, y + HEADER_H / 2 - 8, 14, 14, 7, 0.9 * t.glowIntensity, dotCol.alpha(0.5));
            }
            r.circle(tx + 2, y + HEADER_H / 2, 3, dotCol);
            tx += 11;
        }

        r.text(titleJob, p.title, tx, y + (HEADER_H - titleJob.height()) / 2, t.text, false);

        // Center-align button
        double cx = x + w - 44;
        double cy = y + HEADER_H / 2;
        boolean hoverCenter = Widgets.mouseX >= cx - 8 && Widgets.mouseX <= cx + 8
            && Widgets.mouseY >= cy - 8 && Widgets.mouseY <= cy + 8;
        zones.add(new Widgets.Zone(p.id + ":center", "center", cx - 9, cy - 9, 18, 18, null, 0, 0));
        if (hoverCenter) r.circle(cx, cy, 8, new Color(255, 255, 255, 26));
        r.circle(cx, cy, 3.5, new Color(t.textSecondary.r, t.textSecondary.g, t.textSecondary.b, 200));

        // Collapse chevron
        double chx = x + w - 18;
        double chy = y + HEADER_H / 2;
        zones.add(new Widgets.Zone(p.id + ":collapse", "collapse", chx - 9, chy - 9, 18, 18, null, 0, 0));
        boolean hoverChevron = Widgets.mouseX >= chx - 9 && Widgets.mouseX <= chx + 9
            && Widgets.mouseY >= chy - 9 && Widgets.mouseY <= chy + 9;
        if (hoverChevron) r.circle(chx, chy, 9, new Color(255, 255, 255, 26));

        double ang = Math.PI * (0.5 + collapsed * 0.9);
        double la = 4.2;
        r.line(chx + Math.cos(ang - 0.6) * la, chy + Math.sin(ang - 0.6) * la,
            chx + Math.cos(ang) * (la - 0.8), chy + Math.sin(ang) * (la - 0.8), 1.6, t.textSecondary);
        r.line(chx + Math.cos(ang) * (la - 0.8), chy + Math.sin(ang) * (la - 0.8),
            chx + Math.cos(ang + 0.6) * la, chy + Math.sin(ang + 0.6) * la, 1.6, t.textSecondary);

        // Resize triangle (bottom-right corner)
        double rx = x + w - 4, ry = y + panelH - 4;
        zones.add(new Widgets.Zone(p.id + ":resize", "resize", rx - 10, ry - 10, 13, 13, null, 0, 0));
        boolean hoverResize = Widgets.mouseX >= rx - 10 && Widgets.mouseX <= rx + 3
            && Widgets.mouseY >= ry - 10 && Widgets.mouseY <= ry + 3;
        Color triCol = hoverResize
            ? new Color(t.accent.r, t.accent.g, t.accent.b, 220)
            : new Color(t.textSecondary.r, t.textSecondary.g, t.textSecondary.b, 130);
        r.line(rx - 6, ry, rx, ry - 6, 1.4, triCol);
        r.line(rx - 3, ry, rx, ry - 3, 1.4, triCol);

        r.render(null);

        // ---- Content batch (clipped) ----
        if (collapsed < 0.98) {
            r.begin();
            r.setAlpha(open * (1 - collapsed));

            double contentTop = y + HEADER_H + 8;
            double contentBottom = contentTop + contentAvail;

            double consumed;
            if (p.content != null) {
                consumed = p.content.render(r, t, p, x + 10, contentTop - p.scroll.value(), w - 20, delta);
            } else {
                consumed = renderModuleSettings(r, t, p, p.module, x + 10, contentTop - p.scroll.value(), w - 20, delta);
            }
            p.contentHeight = Math.max(consumed, 0) + 10;

            // Scroll indicator
            double maxScroll = Math.max(0, p.contentHeight - contentAvail);
            if (maxScroll > 2) {
                double barH = Math.max(14, contentAvail * contentAvail / (p.contentHeight + 1));
                double barMax = contentAvail - barH;
                double barY = contentTop + (p.scroll.value() / maxScroll) * barMax;
                r.roundRect(x + w - 3.5, barY, 2, barH, 1, new Color(255, 255, 255, 45));
            }

            int[] clip = new int[]{(int) Math.floor(x) - 1, (int) Math.floor(y + HEADER_H - 2),
                (int) Math.ceil(w) + 2, (int) Math.ceil(bodyH) + 6};
            r.render(clip);
        }

        r.setAlpha(open);
    }

    /** Module settings content. Returns consumed height. */
    private double renderModuleSettings(Renderer2D r, Theme t, Panel p, Module m, double x, double y, double w, double delta) {
        double startY = y;

        // Keybind row for every module
        double used = Widgets.keyRow(r, t, zones, p.id + ":bind", x, y, w, "Бинд", m.key, bindListening == m, delta);
        y += used + 2;

        for (Setting<?> s : m.settings) {
            y += renderSettingRow(r, t, p, s, x, y, w, delta);
        }

        // Footer: reset button
        double ry = y + 2;
        zones.add(new Widgets.Zone(p.id + ":reset", "reset", x, ry, w, 18, null, 0, 0));
        boolean hover = Widgets.mouseX >= x && Widgets.mouseX <= x + w && Widgets.mouseY >= ry && Widgets.mouseY <= ry + 18;
        r.roundRect(x, ry, w, 18, 7, new Color(t.checkbox.r, t.checkbox.g, t.checkbox.b, hover ? 190 : 120));
        var resetJob = Fonts.semiJob(10.5);
        String resetText = "Сбросить настройки";
        r.text(resetJob, resetText, x + (w - resetJob.width(resetText)) / 2, ry + 3.5,
            hover ? t.text : t.textSecondary, false);

        return y + 24 - startY;
    }

    /** Renders one Setting as a row, dispatching by type. Returns consumed height. */
    private double renderSettingRow(Renderer2D r, Theme t, Panel p, Setting<?> s, double x, double y, double w, double delta) {
        String key = p.id + ":" + s.name;
        if (s instanceof Setting.Bool b) {
            return Widgets.bool(r, t, zones, key, x, y, w, s.name, b.value, delta) + 2;
        } else if (s instanceof Setting.Int i) {
            return Widgets.slider(r, t, zones, key, x, y, w, s.name, i.value, i.min, i.max, "%.0f", delta, isDragging(key)) + 2;
        } else if (s instanceof Setting.DoubleS d) {
            return Widgets.slider(r, t, zones, key, x, y, w, s.name, d.value, d.min, d.max, "%.2f", delta, isDragging(key)) + 2;
        } else if (s instanceof Setting.EnumS<?> e) {
            return Widgets.enumRow(r, t, zones, key, x, y, w, s.name, prettyEnum(e.value), delta) + 2;
        } else if (s instanceof Setting.ColorS c) {
            return Widgets.colorRow(r, t, zones, key, x, y, w, s.name, c.value, delta) + 2;
        }
        return 0;
    }

    private boolean isDragging(String key) {
        return dragSlider != null && dragSlider.key.equals(key);
    }

    private String prettyEnum(Enum<?> e) {
        String n = e.name().toLowerCase(Locale.ROOT).replace('_', ' ');
        return Character.toUpperCase(n.charAt(0)) + n.substring(1);
    }

    // ------------------------------------------------------------------
    // Themes grid
    // ------------------------------------------------------------------

    private double renderThemesGrid(Renderer2D r, Theme t, Panel p, double x, double y, double w, double delta) {
        List<Theme> themes = Themes.all();
        int perRow = 2;
        double cardW = (w - (perRow - 1) * 8) / perRow;
        double cardH = 42;
        var nameJob = Fonts.semiJob(10.5);

        Theme active = ThemeManager.get().preset;

        int i = 0;
        for (Theme theme : themes) {
            int row = i / perRow;
            int col = i % perRow;
            double cx = x + col * (cardW + 8);
            double cy = y + row * (cardH + 8);

            String key = "theme:" + theme.id;
            zones.add(new Widgets.Zone(key, "theme", cx, cy, cardW, cardH, null, 0, 0));

            boolean hovered = Widgets.mouseX >= cx && Widgets.mouseX <= cx + cardW
                && Widgets.mouseY >= cy && Widgets.mouseY <= cy + cardH;
            boolean selected = active == theme;

            Anim hover = zones.anim(key + ":hover", 12);
            hover.setTarget(hovered || selected ? 1 : 0);
            hover.update(delta);

            r.roundRect(cx, cy, cardW, cardH, 8,
                new Color(t.bgHeader.r, t.bgHeader.g, t.bgHeader.b, (int) (t.bgHeaderAlpha * 0.75)));

            // Accent chip
            double chipX = cx + 8, chipY = cy + 8;
            double chipS = cardH - 16;
            r.roundRect(chipX, chipY, chipS, chipS, 6, new Color(theme.accent.r, theme.accent.g, theme.accent.b, 235));
            r.roundRect(chipX + chipS * 0.42, chipY, chipS * 0.58, chipS, 6,
                new Color(theme.accent2.r, theme.accent2.g, theme.accent2.b, 235));

            if (selected && t.glowEnabled) {
                r.glow(cx, cy, cardW, cardH, 8, 0.5 * t.glowIntensity, new Color(theme.accent.r, theme.accent.g, theme.accent.b, 90));
            }

            r.text(nameJob, theme.title, chipX + chipS + 7, cy + (cardH - nameJob.height()) / 2,
                selected ? new Color(theme.accent.r, theme.accent.g, theme.accent.b, 255) : t.text, false);

            if (hover.value() > 0.02) {
                r.border(cx, cy, cardW, cardH, 8, 1.2,
                    new Color(theme.accent.r, theme.accent.g, theme.accent.b, (int) (170 * hover.value())));
            }

            i++;
        }

        int rows = (themes.size() + perRow - 1) / perRow;
        return rows * (cardH + 8) + 6;
    }

    private double renderThemeSettings(Renderer2D r, Theme t, Panel p, double x, double y, double w, double delta) {
        ThemeManager tm = ThemeManager.get();
        double startY = y;

        y += renderSettingRow(r, t, p, tm.wavesEnabled, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.waveCount, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.waveSpeed, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.waveAmplitude, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.waveAlpha, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.shadowEnabled, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.shadowAlpha, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.shadowSigma, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.shadowOffsetY, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.glowEnabled, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.radius, x, y, w, delta);
        y += renderSettingRow(r, t, p, tm.bgAlpha, x, y, w, delta);

        return y - startY + 6;
    }

    // ------------------------------------------------------------------
    // Config (binds) and client panel
    // ------------------------------------------------------------------

    private double renderBinds(Renderer2D r, Theme t, Panel p, double x, double y, double w, double delta) {
        double startY = y;
        for (Module m : ModuleManager.all()) {
            String key = "bind:" + m.name;
            double used = Widgets.keyRow(r, t, zones, key, x, y, w, m.name, m.key, bindListening == m, delta);
            y += used + 2;
        }
        if (bindListening != null && System.currentTimeMillis() > bindListeningUntil) {
            bindListening = null;
        }
        return y - startY + 4;
    }

    private double renderClientSettings(Renderer2D r, Theme t, Panel p, double x, double y, double w, double delta) {
        InterfaceModule im = InterfaceModule.get();
        double startY = y;

        if (im != null) {
            y += renderSettingRow(r, t, p, im.hideHudInGui, x, y, w, delta);
            y += renderSettingRow(r, t, p, im.pauseWorld, x, y, w, delta);
            y += renderSettingRow(r, t, p, im.blurStrength, x, y, w, delta);
        }

        // Info footer
        var job = Fonts.mainJob(10.5);
        var mono = Fonts.monoJob(10);
        double iy = y + 8;
        r.text(job, "Версия", x, iy, t.textSecondary, false);
        r.text(mono, Aquamarine2Client.VERSION, x + w - mono.width(Aquamarine2Client.VERSION), iy, t.text, false);
        iy += 14;
        String mcVersion = SharedConstants.getGameVersion().name();
        r.text(job, "Minecraft", x, iy, t.textSecondary, false);
        r.text(mono, mcVersion, x + w - mono.width(mcVersion), iy, t.text, false);

        return iy + job.height() + 6 - startY;
    }

    // ------------------------------------------------------------------
    // Search bar
    // ------------------------------------------------------------------

    private void renderSearchBar(Renderer2D r, double sw) {
        Theme t = ThemeManager.get().current;
        double a = searchAnim.easeOut();

        double w = 320;
        double h = 30;
        double x = sw / 2 - w / 2;
        double y = TOP - 14 - (1 - a) * 10;

        if (t.shadowEnabled) {
            r.shadow(x, y + t.shadowOffsetY, w, h, t.radius, t.shadowSigma * 0.7, new Color(0, 0, 0, (int) (t.shadowAlpha * 0.7)));
        }
        r.roundRect(x, y, w, h, t.radius, new Color(t.bg.r, t.bg.g, t.bg.b, (int) t.bgAlpha));
        r.border(x, y, w, h, t.radius, 1, new Color(t.accent.r, t.accent.g, t.accent.b, (int) (t.borderAlpha * 1.6)));

        AquamarineIcons.draw(r, AquamarineIcons.SEARCH, x + 9, y + (h - 12) / 2, 12,
            new Color(t.textSecondary.r, t.textSecondary.g, t.textSecondary.b, 220));

        var job = Fonts.mainJob(12);
        String query = searchQuery.isEmpty() ? "Поиск модулей..." : searchQuery + (blink() ? "_" : "");
        Color col = searchQuery.isEmpty() ? new Color(t.textSecondary.r, t.textSecondary.g, t.textSecondary.b, 180) : t.text;
        r.text(job, query, x + 30, y + (h - job.height()) / 2, col, false);
    }

    private boolean blink() {
        return (System.currentTimeMillis() / 500) % 2 == 0;
    }

    // ------------------------------------------------------------------
    // Dock
    // ------------------------------------------------------------------

    private void renderDock(Renderer2D r, double sw, double sh, double delta) {
        Theme t = ThemeManager.get().current;
        double spacing = 34;
        double w = DOCK_COUNT * spacing + 20;
        double h = 44;
        double x = sw / 2 - w / 2;
        double y = sh - h - 12;

        double open = openAnim.easeOut();
        r.setAlpha(open);
        y += (1 - open) * 24;

        if (t.shadowEnabled) {
            r.shadow(x, y + t.shadowOffsetY, w, h, h / 2, t.shadowSigma * 0.8, new Color(0, 0, 0, (int) (t.shadowAlpha * 0.9)));
        }

        Color bg = new Color(t.bg.r, t.bg.g, t.bg.b, (int) Math.min(255, t.bgAlpha * 1.15));
        r.roundRect(x, y, w, h, h / 2, bg);
        r.border(x, y, w, h, h / 2, 1, new Color(t.border.r, t.border.g, t.border.b, (int) (t.borderAlpha * 1.1)));

        int selectedIdx = searchMode ? DOCK_COUNT - 1 : page.ordinal();
        dockAnim.setTarget(selectedIdx * spacing + spacing / 2);
        if (!dockAnim.isDone()) dockAnim.update(delta);

        // Selection pill
        double pillW = 26, pillH = 26;
        double px = x + 10 + dockAnim.value() - pillW / 2;
        double py = y + (h - pillH) / 2;
        if (t.glowEnabled) {
            r.glow(px, py, pillW, pillH, pillH / 2, 0.9 * t.glowIntensity, new Color(t.accent.r, t.accent.g, t.accent.b, 110));
        }
        r.roundRect(px, py, pillW, pillH, pillH / 2, new Color(t.accent.r, t.accent.g, t.accent.b, 60));
        r.border(px, py, pillW, pillH, pillH / 2, 1.2, new Color(t.accent.r, t.accent.g, t.accent.b, 200));

        // Icons
        for (int i = 0; i < DOCK_COUNT; i++) {
            double ix = x + 10 + i * spacing + spacing / 2;
            double iy = y + h / 2;
            boolean isSearch = i == DOCK_COUNT - 1;
            boolean selected = isSearch ? searchMode : page.ordinal() == i && !searchMode;

            double bx = ix - 9, by = iy - 9;
            zones.add(new Widgets.Zone(isSearch ? "dock:search" : "dock:" + Page.values()[i].name(), "dock",
                bx, by, 18, 18, null, 0, 0));

            boolean hovered = Widgets.mouseX >= bx && Widgets.mouseX <= bx + 18
                && Widgets.mouseY >= by && Widgets.mouseY <= by + 18;
            if (hovered && !selected) {
                r.circle(ix, iy, 12, new Color(255, 255, 255, 22));
            }

            int icon = isSearch ? AquamarineIcons.SEARCH : Page.values()[i].icon;
            Color iconCol = selected ? new Color(t.accent.r, t.accent.g, t.accent.b, 255)
                : hovered ? Color.WHITE.alpha(0.95) : new Color(t.textSecondary.r, t.textSecondary.g, t.textSecondary.b, 200);
            AquamarineIcons.draw(r, icon, ix - 6.5, iy - 6.5, 13, iconCol);
        }

        r.setAlpha(1);
    }

    // ------------------------------------------------------------------
    // Input
    // ------------------------------------------------------------------

    @Override
    public void mouseMoved(double mouseX, double mouseY) {
        Widgets.mouseX = mouseX;
        Widgets.mouseY = mouseY;
        super.mouseMoved(mouseX, mouseY);
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.gui.Click click, boolean doubled) {
        double mx = click.x();
        double my = click.y();
        int button = click.button();
        if (button != 0 && button != 1) return false;

        pressX = mx;
        pressY = my;
        pressMoved = false;

        // Bind listener consumes clicks
        if (bindListening != null) {
            return true;
        }

        // Zones (reversed = topmost first)
        for (int i = zones.list.size() - 1; i >= 0; i--) {
            Widgets.Zone z = zones.list.get(i);
            if (mx < z.x || mx > z.x + z.w || my < z.y || my > z.y + z.h) continue;

            switch (z.type) {
                case "bool" -> {
                    if (resolveSetting((String) z.key) instanceof Setting.Bool b) b.set(!b.value);
                    ThemeManager.get().refreshOverrides();
                }
                case "enum" -> {
                    if (resolveSetting((String) z.key) instanceof Setting.EnumS<?> e) {
                        e.setByOrdinal(e.value.ordinal() + 1);
                    }
                    ThemeManager.get().refreshOverrides();
                }
                case "color" -> {
                    Boolean exp = zones.expanded.get(z.key);
                    zones.expanded.put(z.key, exp == null || !exp);
                }
                case "key" -> {
                    Module target = resolveBindTarget((String) z.key);
                    if (target != null) {
                        bindListening = target;
                        bindListeningUntil = System.currentTimeMillis() + 15000;
                    }
                }
                case "reset" -> {
                    Panel p = panelByPrefix((String) z.key);
                    if (p != null && p.module != null) {
                        for (Setting<?> s : p.module.settings) s.reset();
                        ThemeManager.get().refreshOverrides();
                    }
                }
                case "theme" -> {
                    String id = ((String) z.key).substring("theme:".length());
                    Theme preset = Themes.byId(id);
                    if (preset != null) {
                        ThemeManager.get().applyPreset(preset);
                        ThemeManager.get().refreshOverrides();
                    }
                }
                case "hudeditor" -> {
                    aquamarine.aquamarine2.client.Aquamarine2Client.toggleHudEditor(this.client);
                }
                case "dock" -> {
                    String name = (String) z.key;
                    if (name.equals("dock:search")) {
                        searchMode = true;
                        searchQuery = "";
                        searchAnim.setValue(0);
                        searchAnim.setTarget(1);
                        pageAnim.setValue(0);
                        pageAnim.setTarget(1);
                    } else {
                        Page clicked = Page.valueOf(name.substring("dock:".length()));
                        if (searchMode) {
                            searchMode = false;
                            searchAnim.setTarget(0);
                            pageAnim.setValue(0);
                            pageAnim.setTarget(1);
                        }
                        if (clicked != page) {
                            page = clicked;
                            pageAnim.setValue(0);
                            pageAnim.setTarget(1);
                        }
                    }
                }
                case "center" -> {
                    Panel p = panelByPrefix((String) z.key);
                    if (p != null) {
                        p.dragX = width / 2 - PANEL_W / 2 - p.baseX;
                    }
                }
                case "collapse" -> {
                    Panel p = panelByPrefix((String) z.key);
                    if (p != null) {
                        p.collapsed.setTarget(p.collapsed.getTarget() < 0.5 ? 1 : 0);
                    }
                }
                case "slider" -> {
                    dragSlider = z;
                    applySlider(z, mx);
                }
                case "hsv" -> {
                    dragSlider = z;
                    applyHsvSlider(z, mx);
                }
                case "header" -> {
                    Panel p = panelByPrefix((String) z.key);
                    if (p != null) {
                        dragPanel = p;
                        dragOffX = mx - (p.baseX + p.dragX);
                        dragOffY = my - (p.baseY + p.dragY);
                    }
                }
                case "resize" -> {
                    Panel p = panelByPrefix((String) z.key);
                    if (p != null) {
                        resizePanel = p;
                        resizeStartY = my;
                        resizeStartH = p.height;
                    }
                }
            }
            return true;
        }

        return false;
    }

    @Override
    public boolean mouseDragged(net.minecraft.client.gui.Click click, double offsetX, double offsetY) {
        double mx = Widgets.mouseX;
        double my = Widgets.mouseY;
        pressMoved = Math.abs(mx - pressX) > 4 || Math.abs(my - pressY) > 4;

        if (dragSlider != null) {
            if (dragSlider.type.equals("hsv")) applyHsvSlider(dragSlider, mx);
            else applySlider(dragSlider, mx);
            return true;
        }

        if (dragPanel != null) {
            dragPanel.dragX = mx - dragOffX - dragPanel.baseX;
            dragPanel.dragY = my - dragOffY - dragPanel.baseY;
            return true;
        }

        if (resizePanel != null) {
            resizePanel.height = Math.max(90, Math.min(700, resizeStartH + (my - resizeStartY)));
            return true;
        }

        return false;
    }

    @Override
    public boolean mouseReleased(net.minecraft.client.gui.Click click) {
        dragSlider = null;
        dragPanel = null;
        resizePanel = null;
        return true;
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        for (Panel p : visiblePanels) {
            double x = p.baseX + p.dragX;
            double y = p.baseY + p.dragY;
            double h = HEADER_H + Math.min(p.height, p.contentHeight) * (1 - p.collapsed.easeOut());
            if (mouseX >= x && mouseX <= x + PANEL_W && mouseY >= y && mouseY <= y + h) {
                double maxScroll = Math.max(0, p.contentHeight - Math.min(p.height, p.contentHeight));
                double target = Math.max(0, Math.min(maxScroll, p.scroll.getTarget() - verticalAmount * 28));
                p.scroll.setTarget(target);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean keyPressed(net.minecraft.client.input.KeyInput input) {
        int key = input.key();

        if (bindListening != null) {
            if (key == GLFW.GLFW_KEY_ESCAPE) {
                bindListening.setKey(GLFW.GLFW_KEY_UNKNOWN);
            } else {
                bindListening.setKey(key);
            }
            bindListening = null;
            return true;
        }

        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (searchMode) {
                searchMode = false;
                searchAnim.setTarget(0);
                pageAnim.setValue(0);
                pageAnim.setTarget(1);
                return true;
            }
            beginClose();
            return true;
        }

        if (searchMode && key == GLFW.GLFW_KEY_BACKSPACE) {
            if (!searchQuery.isEmpty()) {
                searchQuery = searchQuery.substring(0, searchQuery.length() - 1);
            }
            return true;
        }

        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(net.minecraft.client.input.CharInput input) {
        if (searchMode && input.isValidChar()) {
            searchQuery += input.asString();
            return true;
        }
        return super.charTyped(input);
    }

    // ------------------------------------------------------------------
    // Zone resolution helpers
    // ------------------------------------------------------------------

    /** Zone keys look like "panelId:settingName". */
    private Setting<?> resolveSetting(String key) {
        int sep = key.indexOf(':');
        if (sep < 0) return null;
        String panelId = key.substring(0, sep);
        String settingName = key.substring(sep + 1);

        // Theme manager settings live in the "themesettings" panel
        if (panelId.equals("themesettings")) {
            ThemeManager tm = ThemeManager.get();
            for (Setting<?> s : new Setting<?>[]{
                tm.wavesEnabled, tm.waveCount, tm.waveSpeed, tm.waveAmplitude, tm.waveAlpha,
                tm.shadowEnabled, tm.shadowAlpha, tm.shadowSigma, tm.shadowOffsetY,
                tm.glowEnabled, tm.radius, tm.bgAlpha}) {
                if (s.name.equals(settingName)) return s;
            }
            return null;
        }

        // Client panel
        if (panelId.equals("client")) {
            InterfaceModule im = InterfaceModule.get();
            if (im != null) {
                for (Setting<?> s : im.settings) {
                    if (s.name.equals(settingName)) return s;
                }
            }
            return null;
        }

        // Module panels
        for (Panel p : visiblePanels) {
            if (!p.id.equals(panelId) || p.module == null) continue;
            for (Setting<?> s : p.module.settings) {
                if (s.name.equals(settingName)) return s;
            }
        }
        return null;
    }

    private Module resolveBindTarget(String key) {
        if (key.startsWith("bind:")) {
            String name = key.substring("bind:".length());
            for (Module m : ModuleManager.all()) {
                if (m.name.equals(name)) return m;
            }
        }
        if (key.endsWith(":bind")) {
            String panelId = key.substring(0, key.length() - ":bind".length());
            for (Panel p : visiblePanels) {
                if (p.id.equals(panelId) && p.module != null) return p.module;
            }
        }
        return null;
    }

    private Panel panelByPrefix(String key) {
        int sep = key.indexOf(':');
        String panelId = sep >= 0 ? key.substring(0, sep) : key;
        for (Panel p : visiblePanels) {
            if (p.id.equals(panelId)) return p;
        }
        return null;
    }

    private void applySlider(Widgets.Zone z, double mx) {
        double norm = Math.max(0, Math.min(1, (mx - z.x) / z.w));
        double value = z.min + (z.max - z.min) * norm;

        Setting<?> s = resolveSetting((String) z.key);
        if (s != null) {
            setNumeric(s, value);
        }
        ThemeManager.get().refreshOverrides();
    }

    private void setNumeric(Setting<?> s, double value) {
        if (s instanceof Setting.Int i) {
            i.set((int) Math.round(value));
        } else if (s instanceof Setting.DoubleS d) {
            d.set(value);
        }
    }

    private void applyHsvSlider(Widgets.Zone z, double mx) {
        String key = (String) z.key;
        String base = key.substring(0, key.lastIndexOf(":hsv"));
        int channel = Character.getNumericValue(key.charAt(key.length() - 1));

        float[] hsvv = zones.hsv.computeIfAbsent(base, k -> {
            if (resolveSetting(base) instanceof Setting.ColorS c) return c.value.toHSV();
            return new float[]{0, 1, 1};
        });

        double norm = Math.max(0, Math.min(1, (mx - z.x) / z.w));
        hsvv[channel] = (float) (z.min + (z.max - z.min) * norm);

        if (resolveSetting(base) instanceof Setting.ColorS c) {
            Color nc = Color.fromHSV(hsvv[0], hsvv[1], hsvv[2], c.value.a);
            c.set(nc);
        }
    }
}
