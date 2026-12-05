package aquamarine.aquamarine2.client.gui;

import aquamarine.aquamarine2.client.config.Config;
import aquamarine.aquamarine2.client.font.FontManagerAq;
import aquamarine.aquamarine2.client.hud.HudRenderer;
import aquamarine.aquamarine2.client.hud.NotificationManager;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.render.Draw;
import aquamarine.aquamarine2.client.settings.BooleanSetting;
import aquamarine.aquamarine2.client.settings.ColorSetting;
import aquamarine.aquamarine2.client.settings.DoubleSetting;
import aquamarine.aquamarine2.client.settings.ModeSetting;
import aquamarine.aquamarine2.client.settings.Setting;
import aquamarine.aquamarine2.client.theme.Style;
import aquamarine.aquamarine2.client.theme.Theme;
import aquamarine.aquamarine2.client.theme.ThemeManager;
import net.minecraft.client.MinecraftClient;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Main interface: bottom icon dock, module list with inline settings,
 * dedicated themes page, window drag/resize with auto-centering.
 * Draws no background of its own — the world stays visible and the blur
 * hook composites the blur underneath before this screen renders.
 */
public class ClickGuiScreen extends Screen {
    private static final int THEME_PAGE = Module.Category.values().length;
    private static final FontManagerAq.Family F = FontManagerAq.Family.INTER;
    private static final FontManagerAq.Weight REG = FontManagerAq.Weight.REGULAR;
    private static final FontManagerAq.Weight MED = FontManagerAq.Weight.MEDIUM;
    private static final FontManagerAq.Weight SEMI = FontManagerAq.Weight.SEMIBOLD;

    /** Shared with the world blur hook for the fade in/out. */
    private static final Anim OPEN = new Anim(0, 10);

    private final Anim scrollAnim = new Anim(0, 16);
    private final Anim settingsScrollAnim = new Anim(0, 16);
    private final Anim expandAnim = new Anim(0, 14);
    private final Anim winXAnim = new Anim(0, 18);
    private final Anim winYAnim = new Anim(0, 18);
    private final Anim winWAnim = new Anim(0, 22);
    private final Anim winHAnim = new Anim(0, 22);

    private double winW = Config.guiW;
    private double winH = Config.guiH;

    private int categoryIndex;
    private String search = "";
    private boolean searchFocused;

    private Module expanded;
    private DoubleSetting activeSlider;
    private DoubleSetting activeThemeSlider;
    private ColorSetting activeColor;
    private boolean activeAccentHue;

    private boolean draggingWindow;
    private double dragOffsetX;
    private double dragOffsetY;
    private boolean resizing;
    private double resizeStartX;
    private double resizeStartY;
    private double resizeStartW;
    private double resizeStartH;

    private boolean closing;
    private long lastFrameNanos = System.nanoTime();

    // per-frame geometry, reused by input handlers
    private double rectX;
    private double rectY;
    private double rectW;
    private double rectH;
    private double contentX;
    private double contentY;
    private double contentW;
    private double contentH;
    private double listY;
    private double listH;
    private double contentScrollMax;
    private double settingsScrollMax;
    private float openAmount = 1f;

    public ClickGuiScreen() {
        super(Text.literal("Aquamarine"));
    }

    /** 0..1 — read by the world blur hook. */
    public static float openFraction() {
        return (float) OPEN.get();
    }

    @Override
    protected void init() {
        closing = false;
        double sw = client.getWindow().getScaledWidth();
        double sh = client.getWindow().getScaledHeight();

        if (Config.guiX == Integer.MIN_VALUE) {
            winXAnim.snap((sw - winW) / 2);
            winYAnim.snap((sh - winH) / 2);
        } else {
            winXAnim.snap(Math.min(Config.guiX, Math.max(0, sw - 80)));
            winYAnim.snap(Math.min(Config.guiY, Math.max(0, sh - 60)));
        }
        winWAnim.snap(winW);
        winHAnim.snap(winH);

        OPEN.setTarget(1);
        scrollAnim.snap(0);
        settingsScrollAnim.snap(0);
        lastFrameNanos = System.nanoTime();
    }

    @Override
    public void close() {
        if (closing) return;
        closing = true;
        OPEN.setTarget(0);
        Config.guiX = (int) winXAnim.get();
        Config.guiY = (int) winYAnim.get();
        Config.guiW = (int) winW;
        Config.guiH = (int) winH;
        Config.save();
    }

    // ================================================================ rendering

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        long now = System.nanoTime();
        double dt = Math.min(0.05, (now - lastFrameNanos) / 1_000_000_000.0);
        lastFrameNanos = now;

        OPEN.update(dt);
        if (closing && OPEN.isDone()) {
            MinecraftClient c = client;
            c.execute(() -> c.setScreen(null));
            return;
        }

        MinecraftClient mc = MinecraftClient.getInstance();
        GpuTextureView view = mc.getFramebuffer().getColorAttachmentView();
        float sw = mc.getWindow().getScaledWidth();
        float sh = mc.getWindow().getScaledHeight();
        float time = (float) (now / 1_000_000_000.0 % 3600.0);

        openAmount = (float) OPEN.get();
        updateGeometry(dt);

        Draw.begin(view, sw, sh, time);
        drawWindow(mouseX, mouseY, time);
        HudRenderer.drawNotifications(dt);
        Draw.end();
    }

    private void updateGeometry(double dt) {
        scrollAnim.update(dt);
        settingsScrollAnim.update(dt);
        expandAnim.update(dt);
        winXAnim.update(dt);
        winYAnim.update(dt);
        winWAnim.update(dt);
        winHAnim.update(dt);

        double scale = 0.955 + 0.045 * openAmount;
        double cx = winXAnim.get() + winWAnim.get() / 2;
        double cy = winYAnim.get() + winHAnim.get() / 2;
        rectW = winWAnim.get() * scale;
        rectH = winHAnim.get() * scale;
        rectX = cx - rectW / 2;
        rectY = cy - rectH / 2;

        contentX = rectX + 14;
        contentW = rectW - 28;
        contentY = rectY + 40;
        contentH = rectH - 40 - 56;
        listY = contentY + 26;
        listH = contentH - 26;
    }

    private void drawWindow(int mouseX, int mouseY, float time) {
        double r = Style.radius();

        Draw.shadow(rectX, rectY, rectW, rectH, r, Style.shadowSize(), fade(Style.shadowColor()));
        Draw.roundRect(rectX, rectY, rectW, rectH, r, fade(Style.background()));

        // slightly tinted header
        int header = fade(Style.headerBackground());
        Draw.roundRect(rectX, rectY, rectW, 40 + r, r, header);
        Draw.rect(rectX, rectY + 40 - r, rectW, r, header);
        Draw.rect(rectX, rectY + 40, rectW, r, header);

        Draw.stroke(rectX, rectY, rectW, rectH, r, 1, fade(Style.stroke()));
        if (Style.waves()) {
            double phase = time * ThemeManager.WAVE_SPEED.get() * 1.7;
            Draw.waveBorder(rectX + 0.5, rectY + 0.5, rectW - 1, rectH - 1, r, 1.5,
                phase, Style.waveAmplitude(), fade(withAccentAlpha(165)));
        }

        drawHeader();
        drawContent(mouseX, mouseY);
        drawDock(mouseX, mouseY);
        drawResizeHandle(mouseX, mouseY);
    }

    private void drawHeader() {
        double size = 15 * Style.textScale();
        double x = rectX + 16;
        double y = rectY + 11;
        double w = Draw.text(F, SEMI, "aquamarine", x, y, size, fade(Style.text()));
        Draw.text(F, SEMI, ".", w, y, size, fade(Style.accent()));

        String status = categoryIndex == THEME_PAGE
            ? "themes"
            : Module.Category.values()[categoryIndex].getTitle().toLowerCase();
        Draw.text(F, REG, status, rectX + 17, rectY + 27, 10 * Style.textScale(), fade(Style.textDim()));

        String version = "release 1.0";
        double vw = Draw.textWidth(F, REG, version, 10 * Style.textScale());
        Draw.text(F, REG, version, rectX + rectW - 16 - vw, rectY + 15, 10 * Style.textScale(), fade(Style.textDim()));
    }

    private void drawContent(int mouseX, int mouseY) {
        String title = searchFocused || !search.isEmpty()
            ? "search"
            : (categoryIndex == THEME_PAGE ? "themes" : Module.Category.values()[categoryIndex].getTitle());
        Draw.text(F, SEMI, title, contentX, contentY + 2, 14 * Style.textScale(), fade(Style.text()));

        drawSearchBox(mouseX, mouseY);

        if (categoryIndex == THEME_PAGE) {
            drawThemePage(mouseX, mouseY);
        } else {
            drawModuleList(mouseX, mouseY);
        }
    }

    private void drawSearchBox(int mouseX, int mouseY) {
        double w = 132;
        double h = 19;
        double x = contentX + contentW - w;
        double y = contentY;

        int bg = searchFocused ? Style.withAlpha(0xFF000000, 78) : Style.withAlpha(0xFF000000, 54);
        Draw.roundRect(x, y, w, h, h / 2, fade(bg));
        if (searchFocused) {
            Draw.stroke(x, y, w, h, h / 2, 1, fade(Style.withAlpha(Style.accent(), 150)));
        }
        Icons.search(x + 11, y + h / 2, 12, fade(searchFocused ? Style.accent() : Style.textDim()));

        boolean placeholder = search.isEmpty() && !searchFocused;
        String shown = placeholder ? "search..." : search;
        double ts = 11 * Style.textScale();
        String clipped = Draw.fit(F, REG, shown, ts, w - 36);
        double tx = x + 24;
        Draw.text(F, REG, clipped, tx, y + 5, ts, fade(placeholder ? Style.textDim() : Style.text()));

        if (searchFocused && (System.nanoTime() / 500_000_000L) % 2 == 0) {
            double cx = tx + Draw.textWidth(F, REG, clipped, ts);
            Draw.rect(cx + 1, y + 4, 1, h - 8, fade(Style.accent()));
        }
    }

    // ---------------------------------------------------------------- module list

    private List<Module> visibleModules() {
        String q = search.trim().toLowerCase();
        List<Module> list = new ArrayList<>();
        if (!q.isEmpty()) {
            for (Module m : ModuleManager.all()) {
                if (m.getName().toLowerCase().contains(q) || m.getDescription().toLowerCase().contains(q)) {
                    list.add(m);
                }
            }
        } else {
            list.addAll(ModuleManager.byCategory(Module.Category.values()[categoryIndex]));
        }
        return list;
    }

    private void drawModuleList(int mouseX, int mouseY) {
        List<Module> modules = visibleModules();
        double rowH = 30;
        double gap = 6;
        double settingsRowH = 23;

        double totalH = 0;
        for (Module m : modules) {
            totalH += rowH + gap;
            if (m == expanded) totalH += expandedHeight(m, settingsRowH) * expandAnim.get();
        }
        contentScrollMax = Math.max(0, totalH - listH);
        double scroll = clampScroll(scrollAnim, contentScrollMax);

        Draw.pushScissor(contentX, listY, contentW, listH);

        double y = listY - scroll;
        for (Module m : modules) {
            double extra = (m == expanded) ? expandedHeight(m, settingsRowH) * expandAnim.get() : 0;
            boolean visible = y + rowH + extra >= listY - 4 && y <= listY + listH + 4;
            if (visible) {
                drawModuleRow(m, contentX, y, contentW, rowH, mouseX, mouseY);
                if (extra > 1) {
                    drawSettings(m, contentX + 12, y + rowH + 2, contentW - 24, extra,
                        mouseX, mouseY, settingsRowH);
                }
            }
            y += rowH + gap + extra;
        }

        Draw.popScissor();

        if (modules.isEmpty()) {
            String hint = search.isEmpty() ? "nothing here" : "no matches";
            double ts = 12 * Style.textScale();
            double hw = Draw.textWidth(F, REG, hint, ts);
            Draw.text(F, REG, hint, contentX + (contentW - hw) / 2, listY + 18, ts, fade(Style.textDim()));
        }
    }

    private double expandedHeight(Module m, double settingsRowH) {
        int n = 0;
        for (Setting<?> s : m.getSettings()) if (s.isVisible()) n++;
        if (n == 0) return 0;
        return 6 + n * settingsRowH + 4;
    }

    private void drawModuleRow(Module m, double x, double y, double w, double h,
                               int mouseX, int mouseY) {
        double r = Math.min(8, Style.radius());
        boolean hover = inside(mouseX, mouseY, x, y, w, h);
        boolean on = m.isEnabled();

        int bg = Style.background();
        int bgAlpha = (bg >>> 24) & 0xFF;
        bg = (bg & 0x00FFFFFF) | (Math.min(255, bgAlpha + (hover ? 30 : 14)) << 24);

        if (on) {
            int glowA = (int) (30 * Style.glow() * openAmount);
            Draw.shadow(x, y, w, h, r, 5, fade(withAccentAlpha(glowA)));
        }

        Draw.roundRect(x, y, w, h, r, fade(bg));

        if (on) {
            Draw.roundRect(x, y + 6, 3, h - 12, 1.5, fade(Style.accent()));
            Draw.roundRect(x + 5, y + 1, w * 0.38, h - 2, r - 2, fade(withAccentAlpha((int) (14 * openAmount))));
        }

        int nameColor = fade(on ? Style.text() : Style.mixDim(Style.text(), 0.84));
        double ns = 13 * Style.textScale();
        Draw.text(F, SEMI, m.getName(), x + 14, y + 7, ns, nameColor);

        if (m != expanded) {
            double ds = 10 * Style.textScale();
            String desc = Draw.fit(F, REG, m.getDescription(), ds, w - 150);
            double dw = Draw.textWidth(F, REG, desc, ds);
            Draw.text(F, REG, desc, x + w - 64 - dw, y + 10, ds, fade(Style.textDim()));
        }

        drawToggle(x + w - 52, y + (h - 16) / 2, 34, 16, on);
    }

    private void drawToggle(double x, double y, double w, double h, boolean on) {
        double r = h / 2;
        int track = on ? withAccentAlpha(235) : Style.withAlpha(0xFF000000, 95);
        Draw.roundRect(x, y, w, h, r, fade(track));
        if (!on) Draw.stroke(x, y, w, h, r, 1, fade(Style.stroke()));

        double knobR = h / 2 - 3;
        double knobX = on ? x + w - h / 2 : x + h / 2;
        if (on) {
            Draw.shadow(knobX - knobR, y + 3, knobR * 2, knobR * 2, knobR, 4,
                fade(withAccentAlpha((int) (70 * Style.glow()))));
        }
        Draw.circle(knobX, y + h / 2, knobR, fade(on ? 0xFFFFFFFF : 0xFFB9C0CC));
    }

    // ---------------------------------------------------------------- settings

    private void drawSettings(Module m, double x, double y, double w, double totalH,
                              int mouseX, int mouseY, double rowH) {
        double r = Math.min(8, Style.radius());
        Draw.roundRect(x, y - 2, w, totalH, r, fade(Style.withAlpha(0xFF000000, 42)));

        double sy = y + 4;
        for (Setting<?> setting : m.getSettings()) {
            if (!setting.isVisible()) continue;
            drawSettingRow(setting, x + 10, sy, w - 20, rowH, mouseX, mouseY);
            sy += rowH;
        }
    }

    private void drawSettingRow(Setting<?> setting, double x, double y, double w, double h,
                                int mouseX, int mouseY) {
        boolean hover = inside(mouseX, mouseY, x, y, w, h);
        int nameColor = fade(hover ? Style.text() : Style.mixDim(Style.text(), 0.9));
        double ts = 11 * Style.textScale();
        Draw.text(F, REG, Draw.fit(F, REG, setting.getName(), ts, w * 0.55), x, y + 4, ts, nameColor);

        if (setting instanceof BooleanSetting bool) {
            drawToggle(x + w - 30, y + (h - 14) / 2, 28, 14, bool.isEnabled());
        } else if (setting instanceof DoubleSetting num) {
            double trackX = x + w * 0.5;
            double trackW = w * 0.3;
            double ty = y + h / 2;
            double t = num.getNormalized();

            Draw.roundRect(trackX, ty - 1.5, trackW, 3, 1.5, fade(Style.withAlpha(0xFF000000, 115)));
            Draw.roundRect(trackX, ty - 1.5, Math.max(3, trackW * t), 3, 1.5, fade(Style.accent()));

            double knobX = trackX + trackW * t;
            Draw.shadow(knobX - 4, ty - 4, 8, 8, 4, 3, fade(withAccentAlpha((int) (60 * Style.glow()))));
            Draw.circle(knobX, ty, 4, fade(Style.text()));

            String value = num.format();
            double vw = Draw.textWidth(F, MED, value, ts);
            Draw.text(F, MED, value, x + w - vw, y + 4, ts, fade(Style.textDim()));
        } else if (setting instanceof ModeSetting mode) {
            String value = mode.get();
            double vw = Draw.textWidth(F, MED, value, ts);
            Draw.text(F, MED, value, x + w - vw - 12, y + 4, ts, fade(Style.accent()));
            Icons.chevronRight(x + w - 5, y + h / 2, 11, fade(Style.textDim()));
        } else if (setting instanceof ColorSetting color) {
            double sw = 40;
            double sh = 13;
            double sx = x + w - sw;
            Draw.roundRect(sx, y + (h - sh) / 2, sw, sh, 4, fade(color.get() | 0xFF000000));
            Draw.stroke(sx, y + (h - sh) / 2, sw, sh, 4, 1, fade(Style.withAlpha(0xFFFFFFFF, 60)));
        }
    }

    // ---------------------------------------------------------------- theme page

    private void drawThemePage(int mouseX, int mouseY) {
        List<Theme> themes = ThemeManager.themes();
        double rightW = 216;
        double leftW = contentW - rightW - 14;
        double cardGap = 8;
        double cardW = (leftW - cardGap * 3) / 4;
        double cardH = 64;
        int cols = 4;

        int rows = (themes.size() + cols - 1) / cols;
        double totalH = rows * (cardH + cardGap);
        contentScrollMax = Math.max(0, totalH - listH);
        double scroll = clampScroll(scrollAnim, contentScrollMax);

        Draw.pushScissor(contentX, listY, leftW, listH);
        for (int i = 0; i < themes.size(); i++) {
            int col = i % cols;
            int row = i / cols;
            double cx = contentX + col * (cardW + cardGap);
            double cy = listY + row * (cardH + cardGap) - scroll;
            if (cy + cardH < listY - 4 || cy > listY + listH + 4) continue;
            drawThemeCard(themes.get(i), i, cx, cy, cardW, cardH, mouseX, mouseY);
        }
        Draw.popScissor();

        // right panel with extended theme settings
        double px = contentX + leftW + 14;
        double py = listY - 6;
        double pH = listH + 6;
        double r = Math.min(8, Style.radius());
        Draw.roundRect(px, py, rightW, pH, r, fade(Style.withAlpha(0xFF000000, 48)));
        Draw.stroke(px, py, rightW, pH, r, 1, fade(Style.stroke()));

        Draw.text(F, SEMI, "theme settings", px + 12, py + 10, 11 * Style.textScale(), fade(Style.text()));

        Draw.pushScissor(px + 2, py + 30, rightW - 4, pH - 38);
        double rowH = 22;
        double settingsTotal = (ThemeManager.SETTINGS.size() + 2) * rowH;
        settingsScrollMax = Math.max(0, settingsTotal - (pH - 44));
        double sy = py + 34 - clampScroll(settingsScrollAnim, settingsScrollMax);

        // accent override
        drawThemeSettingLabel("Custom accent", px + 12, sy);
        boolean ov = ThemeManager.isAccentOverride();
        drawToggle(px + rightW - 44, sy - 1, 28, 14, ov);
        sy += rowH;
        if (ov) {
            double sw = rightW - 24;
            float[] hsv = ColorSetting.toHsvStatic(ThemeManager.getAccentOverride());
            Draw.roundRect(px + 12, sy + 5, sw, 11, 4, fade(ColorSetting.fromHsv(hsv[0], 1, 1, 255)));
            Draw.stroke(px + 12, sy + 5, sw, 11, 4, 1, fade(Style.withAlpha(0xFFFFFFFF, 70)));
            sy += rowH;
        }

        for (DoubleSetting setting : ThemeManager.SETTINGS) {
            drawThemeSettingLabel(setting.getName(), px + 12, sy);
            String value = setting.format();
            double vs = 10 * Style.textScale();
            double vw = Draw.textWidth(F, MED, value, vs);
            Draw.text(F, MED, value, px + rightW - 12 - vw, sy, vs, fade(Style.accent()));

            double t = setting.getNormalized();
            double tx = px + 12;
            double tw = rightW - 24;
            double ty = sy + 15;
            Draw.roundRect(tx, ty, tw, 3, 1.5, fade(Style.withAlpha(0xFF000000, 115)));
            Draw.roundRect(tx, ty, Math.max(3, tw * t), 3, 1.5, fade(Style.accent()));
            Draw.circle(tx + tw * t, ty + 1.5, 4, fade(Style.text()));
            sy += rowH;
        }
        Draw.popScissor();
    }

    private void drawThemeSettingLabel(String name, double x, double y) {
        double ts = 10 * Style.textScale();
        Draw.text(F, REG, Draw.fit(F, REG, name, ts, 130), x, y, ts, fade(Style.textDim()));
    }

    private void drawThemeCard(Theme theme, int index, double x, double y, double w, double h,
                               int mouseX, int mouseY) {
        boolean hover = inside(mouseX, mouseY, x, y, w, h);
        boolean selected = index == ThemeManager.selectedIndex();
        double r = Math.min(8, Style.radius());

        int bg = Style.background();
        int bgAlpha = (bg >>> 24) & 0xFF;
        bg = (bg & 0x00FFFFFF) | (Math.min(255, bgAlpha + (hover ? 32 : 15)) << 24);
        Draw.roundRect(x, y, w, h, r, fade(bg));

        // accent preview strip
        Draw.roundRect(x + 6, y + 6, w - 12, 10, 5, fade(theme.accent | 0xFF000000));
        Draw.roundRect(x + 6, y + 6, (w - 12) * 0.45, 10, 5, fade(theme.accentAlt | 0xFF000000));

        double ns = 11 * Style.textScale();
        Draw.text(F, MED, Draw.fit(F, MED, theme.name, ns, w - 16),
            x + 8, y + 24, ns, fade(selected ? Style.text() : Style.mixDim(Style.text(), 0.9)));

        if (theme.wave) {
            Draw.text(F, REG, "wave", x + 8, y + 42, 9 * Style.textScale(), fade(theme.accent | 0xFF000000));
        }

        if (selected) {
            Draw.stroke(x, y, w, h, r, 1.5, fade(theme.accent | 0xFF000000));
            int glowA = (int) (46 * Style.glow() * openAmount);
            Draw.shadow(x, y, w, h, r, 5, fade((theme.accent & 0x00FFFFFF) | (glowA << 24)));
        } else if (hover) {
            Draw.stroke(x, y, w, h, r, 1, fade(Style.stroke()));
        }
    }

    // ---------------------------------------------------------------- dock

    private void drawDock(int mouseX, int mouseY) {
        double dockY = rectY + rectH - 56;
        double centerX = rectX + rectW / 2;
        double spacing = 40;
        int count = THEME_PAGE + 1;

        for (int i = 0; i < count; i++) {
            double cx = centerX + (i - (count - 1) / 2.0) * spacing + (i == THEME_PAGE ? 12 : 0);
            double cy = dockY + 26;
            boolean active = i == categoryIndex;
            boolean hover = Math.hypot(mouseX - cx, mouseY - cy) <= 15;
            double r = 14;

            if (active) {
                int glowA = (int) (55 * Style.glow() * openAmount);
                Draw.shadow(cx - r, cy - r, r * 2, r * 2, r, 8, fade(withAccentAlpha(glowA)));
                Draw.circle(cx, cy, r, fade(Style.accent() | 0xFF000000));
            } else {
                Draw.circle(cx, cy, r, fade(Style.withAlpha(0xFF000000, hover ? 95 : 64)));
                Draw.circleStroke(cx, cy, r, 1,
                    fade(hover ? Style.withAlpha(Style.accent(), 155) : Style.stroke()));
            }

            int iconColor = active ? fade(0xFF081018) : fade(hover ? Style.text() : Style.textDim());
            if (i == THEME_PAGE) {
                Icons.themes(cx, cy, 15, iconColor);
            } else {
                Icons.draw(Module.Category.values()[i], cx, cy, 15, iconColor);
            }

            if (hover && !active) {
                String label = i == THEME_PAGE ? "Themes" : Module.Category.values()[i].getTitle();
                double ts = 10 * Style.textScale();
                double tw = Draw.textWidth(F, MED, label, ts) + 14;
                double tx = cx - tw / 2;
                double ty = cy - 36;
                Draw.roundRect(tx, ty, tw, 17, 8, fade(Style.withAlpha(0xFF000000, 175)));
                Draw.text(F, MED, label, cx - tw / 2 + 7, ty + 4, ts, fade(Style.text()));
            }
        }
    }

    private void drawResizeHandle(int mouseX, int mouseY) {
        double cx = rectX + rectW - 15;
        double cy = rectY + rectH - 15;
        boolean hover = Math.hypot(mouseX - cx, mouseY - cy) < 14;
        int color = fade(hover ? Style.accent() : Style.withAlpha(Style.textDim(), 190));
        Draw.triangle(cx, cy, 13, 13, -Math.PI / 4, color);
    }

    // ================================================================ input

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();
        int button = click.button();

        if (!inside(mouseX, mouseY, rectX, rectY, rectW, rectH)) {
            close();
            return true;
        }

        // resize handle
        double hx = rectX + rectW - 15;
        double hy = rectY + rectH - 15;
        if (Math.hypot(mouseX - hx, mouseY - hy) < 16 && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            resizing = true;
            resizeStartX = mouseX;
            resizeStartY = mouseY;
            resizeStartW = winW;
            resizeStartH = winH;
            return true;
        }

        // header drag
        if (mouseY <= rectY + 40 && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            draggingWindow = true;
            dragOffsetX = mouseX - winXAnim.get();
            dragOffsetY = mouseY - winYAnim.get();
            playClick();
            return true;
        }

        // search field
        double sw = 132;
        double sx = contentX + contentW - sw;
        if (inside(mouseX, mouseY, sx, contentY, sw, 19)) {
            searchFocused = true;
            playClick();
            return true;
        }
        searchFocused = false;

        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT && button != GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
            return super.mouseClicked(click, doubled);
        }

        if (categoryIndex == THEME_PAGE) {
            return clickThemePage(mouseX, mouseY, button);
        }
        return clickModuleList(mouseX, mouseY, button);
    }

    private boolean clickModuleList(double mouseX, double mouseY, int button) {
        if (!inside(mouseX, mouseY, contentX, listY, contentW, listH)) {
            return false;
        }

        List<Module> modules = visibleModules();
        double rowH = 30;
        double gap = 6;
        double settingsRowH = 23;
        double scroll = clampScroll(scrollAnim, contentScrollMax);
        double y = listY - scroll;

        for (Module m : modules) {
            double extra = (m == expanded) ? expandedHeight(m, settingsRowH) * expandAnim.get() : 0;

            if (inside(mouseX, mouseY, contentX, y, contentW, rowH)) {
                if (button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                    m.toggle();
                    playClick();
                    NotificationManager.show(m.getName(), m.isEnabled() ? "enabled" : "disabled", Style.accent());
                } else if (button == GLFW.GLFW_MOUSE_BUTTON_RIGHT) {
                    if (expanded == m) {
                        expandAnim.setTarget(0);
                    } else {
                        expanded = m;
                        expandAnim.snap(0);
                        expandAnim.setTarget(1);
                    }
                    playClick();
                }
                return true;
            }

            if (extra > 0 && mouseY >= y + rowH && mouseY <= y + rowH + extra) {
                clickSetting(m, contentX + 12, y + rowH + 2, contentW - 24, settingsRowH, mouseX, mouseY);
                return true;
            }

            y += rowH + gap + extra;
        }
        return false;
    }

    private void clickSetting(Module m, double x, double y, double w, double rowH,
                              double mouseX, double mouseY) {
        double sy = y + 4;
        for (Setting<?> setting : m.getSettings()) {
            if (!setting.isVisible()) continue;
            if (inside(mouseX, mouseY, x, sy, w, rowH)) {
                if (setting instanceof BooleanSetting bool) {
                    bool.toggle();
                    playClick();
                } else if (setting instanceof ModeSetting mode) {
                    mode.cycle(1);
                    playClick();
                } else if (setting instanceof DoubleSetting num) {
                    activeSlider = num;
                    activeThemeSlider = null;
                    updateSlider(num, x, w, mouseX);
                } else if (setting instanceof ColorSetting color) {
                    activeColor = color;
                    activeSlider = null;
                    updateColorSlider(color, x, w, mouseX);
                }
                return;
            }
            sy += rowH;
        }
    }

    private boolean clickThemePage(double mouseX, double mouseY, int button) {
        double rightW = 216;
        double leftW = contentW - rightW - 14;
        double cardGap = 8;
        double cardW = (leftW - cardGap * 3) / 4;
        double cardH = 64;

        double px = contentX + leftW + 14;
        double py = listY - 6;
        double pH = listH + 6;
        if (inside(mouseX, mouseY, px, py, rightW, pH) && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            double scroll = clampScroll(settingsScrollAnim, settingsScrollMax);
            double sy = py + 34 - scroll;
            double rowH = 22;

            boolean ov = ThemeManager.isAccentOverride();
            if (inside(mouseX, mouseY, px + rightW - 48, sy - 4, 44, 20)) {
                ThemeManager.setAccentOverride(!ov, ThemeManager.getAccentOverride());
                playClick();
                return true;
            }
            sy += rowH;
            if (ov) {
                if (inside(mouseX, mouseY, px + 12, sy, rightW - 24, rowH)) {
                    activeAccentHue = true;
                    applyAccentHue(mouseX, px, rightW);
                    return true;
                }
                sy += rowH;
            }

            for (DoubleSetting setting : ThemeManager.SETTINGS) {
                if (inside(mouseX, mouseY, px + 12, sy - 3, rightW - 24, 20)) {
                    activeThemeSlider = setting;
                    activeSlider = null;
                    activeAccentHue = false;
                    double t = (mouseX - (px + 12)) / (rightW - 24);
                    setting.setNormalized(t);
                    playClick();
                    return true;
                }
                sy += rowH;
            }
            return true;
        }

        if (inside(mouseX, mouseY, contentX, listY, leftW, listH) && button == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            double scroll = clampScroll(scrollAnim, contentScrollMax);
            int cols = 4;
            double rowFull = cardH + cardGap;
            int row = (int) Math.floor((mouseY - listY + scroll) / rowFull);
            int col = (int) Math.floor((mouseX - contentX) / (cardW + cardGap));
            if (row >= 0 && col >= 0 && col < cols) {
                int index = row * cols + col;
                if (index >= 0 && index < ThemeManager.themes().size()) {
                    ThemeManager.select(index);
                    playClick();
                    NotificationManager.show("Theme", ThemeManager.get().name, Style.accent());
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        double mouseX = click.x();
        double mouseY = click.y();

        if (draggingWindow) {
            double sw = client.getWindow().getScaledWidth();
            double sh = client.getWindow().getScaledHeight();
            winXAnim.snap(Math.max(-winW + 90, Math.min(sw - 70, mouseX - dragOffsetX)));
            winYAnim.snap(Math.max(0, Math.min(sh - 46, mouseY - dragOffsetY)));
            return true;
        }
        if (resizing) {
            double sw = client.getWindow().getScaledWidth();
            double sh = client.getWindow().getScaledHeight();
            double newW = clamp(resizeStartW + (mouseX - resizeStartX), 460, sw * 0.9);
            double newH = clamp(resizeStartH + (mouseY - resizeStartY), 340, sh * 0.9);
            winW = newW;
            winH = newH;
            winWAnim.setTarget(newW);
            winHAnim.setTarget(newH);
            return true;
        }
        if (activeSlider != null) {
            double rowW = contentW - 24;
            double x = contentX + 12;
            double trackX = x + rowW * 0.5;
            double trackW = rowW * 0.3;
            activeSlider.setNormalized((mouseX - trackX) / trackW);
            return true;
        }
        if (activeColor != null) {
            double rowW = contentW - 24;
            double x = contentX + 12;
            updateColorSlider(activeColor, x, rowW, mouseX);
            return true;
        }
        if (activeThemeSlider != null) {
            double rightW = 216;
            double leftW = contentW - rightW - 14;
            double px = contentX + leftW + 14;
            activeThemeSlider.setNormalized((mouseX - (px + 12)) / (rightW - 24));
            return true;
        }
        if (activeAccentHue) {
            double rightW = 216;
            double leftW = contentW - rightW - 14;
            double px = contentX + leftW + 14;
            applyAccentHue(mouseX, px, rightW);
            return true;
        }
        return super.mouseDragged(click, offsetX, offsetY);
    }

    @Override
    public boolean mouseReleased(Click click) {
        if (draggingWindow) {
            draggingWindow = false;
            return true;
        }
        if (resizing) {
            resizing = false;
            double sw = client.getWindow().getScaledWidth();
            double sh = client.getWindow().getScaledHeight();
            winXAnim.setTarget((sw - winWAnim.getTarget()) / 2);
            winYAnim.setTarget((sh - winHAnim.getTarget()) / 2);
            Config.guiW = (int) winW;
            Config.guiH = (int) winH;
            return true;
        }
        activeSlider = null;
        activeColor = null;
        activeThemeSlider = null;
        activeAccentHue = false;
        return super.mouseReleased(click);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (!inside(mouseX, mouseY, rectX, rectY, rectW, rectH)) return true;

        double rightW = 216;
        double leftW = contentW - rightW - 14;
        double px = contentX + leftW + 14;

        if (categoryIndex == THEME_PAGE && inside(mouseX, mouseY, px, listY - 6, rightW, listH + 6)) {
            settingsScrollAnim.setTarget(clamp(settingsScrollAnim.getTarget() - scrollY * 16, 0, settingsScrollMax));
            return true;
        }

        scrollAnim.setTarget(clamp(scrollAnim.getTarget() - scrollY * 22, 0, contentScrollMax));
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (searchFocused) {
            if (input.key() == GLFW.GLFW_KEY_BACKSPACE) {
                if (!search.isEmpty()) search = search.substring(0, search.length() - 1);
                return true;
            }
            if (input.key() == GLFW.GLFW_KEY_ENTER || input.key() == GLFW.GLFW_KEY_KP_ENTER) {
                searchFocused = false;
                return true;
            }
            if (input.key() == GLFW.GLFW_KEY_ESCAPE) {
                if (!search.isEmpty()) {
                    search = "";
                    return true;
                }
                searchFocused = false;
                return true;
            }
        }
        return super.keyPressed(input);
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (searchFocused && input.isValidChar()) {
            String typed = input.asString();
            if (typed != null && !typed.isEmpty() && search.length() + typed.length() <= 20) {
                search += typed;
                scrollAnim.setTarget(0);
                return true;
            }
        }
        return super.charTyped(input);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    // ================================================================ helpers

    private void applyAccentHue(double mouseX, double px, double panelW) {
        double t = clamp((mouseX - (px + 12)) / (panelW - 24), 0, 1);
        float[] hsv = ColorSetting.toHsvStatic(ThemeManager.getAccentOverride());
        float s = hsv[1] < 0.05f ? 1f : hsv[1];
        float v = hsv[2] < 0.05f ? 1f : hsv[2];
        ThemeManager.setAccentOverride(true, ColorSetting.fromHsv((float) (t * 360), s, v, 255));
    }

    private int fade(int argb) {
        int a = (int) (((argb >>> 24) & 0xFF) * openAmount);
        return (argb & 0x00FFFFFF) | (Math.min(255, a) << 24);
    }

    private int withAccentAlpha(int alpha) {
        return (Style.accent() & 0x00FFFFFF) | (((int) clamp(alpha, 0, 255)) << 24);
    }

    private static boolean inside(double mx, double my, double x, double y, double w, double h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    private static double clamp(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }

    private static double clampScroll(Anim anim, double max) {
        return Math.max(0, Math.min(max, anim.get()));
    }

    private void updateSlider(DoubleSetting num, double rowX, double rowW, double mouseX) {
        double trackX = rowX + rowW * 0.5;
        double trackW = rowW * 0.3;
        num.setNormalized((mouseX - trackX) / trackW);
    }

    private void updateColorSlider(ColorSetting color, double rowX, double rowW, double mouseX) {
        double trackX = rowX + rowW - 40;
        double t = clamp((mouseX - trackX) / 40, 0, 1);
        float[] hsv = color.toHsv();
        color.set(ColorSetting.fromHsv((float) (t * 360), hsv[1], hsv[2], 255));
    }

    private void playClick() {
        var gui = ModuleManager.clickGui();
        if (gui != null && !gui.sounds.get()) return;
        if (client == null || client.getSoundManager() == null) return;
        client.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.UI_BUTTON_CLICK.value(), 0.8f, 1));
    }
}
