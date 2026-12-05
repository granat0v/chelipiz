package preview;

import aquamarine.aquamarine2.theme.Theme;
import aquamarine.aquamarine2.theme.ThemeManager;

import javax.imageio.ImageIO;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;

/**
 * Offline preview renderer: composites the client's REAL palettes, fonts and
 * ClickGui/HUD layout over a real in-game screenshot. No AI generation —
 * every pixel comes from the same design constants the game uses.
 *
 * Usage: java preview.Preview &lt;background.png&gt; &lt;outDir&gt;
 */
public final class Preview {
    static final String FONTS = "src/client/resources/assets/aquamarine2/fonts/";
    static Font interReg, interMed, interSemi, jbReg, jbMed, jbSemi;
    static BufferedImage logo;
    static final float HUD_SCALE = 1f;

    public static void main(String[] args) throws Exception {
        String bgPath = args.length > 0 ? args[0] : "tools/preview/bg_world.png";
        String outDir = args.length > 1 ? args[1] : "tools/preview";
        new File(outDir).mkdirs();

        interReg = loadFont("Inter-Regular.ttf");
        interMed = loadFont("Inter-Medium.ttf");
        interSemi = loadFont("Inter-SemiBold.ttf");
        jbReg = loadFont("JetBrainsMono-Regular.ttf");
        jbMed = loadFont("JetBrainsMono-Medium.ttf");
        jbSemi = loadFont("JetBrainsMono-SemiBold.ttf");
        logo = ImageIO.read(new File("src/client/resources/assets/aquamarine2/logo.png"));

        BufferedImage bg = ImageIO.read(new File(bgPath));
        int w = bg.getWidth(), h = bg.getHeight();

        // exact same clamp the ClickGui uses
        float mcScale = 4f;
        float us = Math.min(mcScale, Math.min((w - 48f) / 520f, (h - 150f) / 380f));
        if (us < 1f) us = 1f;

        ThemeManager tm = new ThemeManager(null);
        Theme th = tm.themes().get(0); // "Aquamarine"

        // 1 — pure world HUD
        BufferedImage s1 = copy(bg);
        drawWorldHud(s1, th, tm);
        ImageIO.write(s1, "png", new File(outDir + "/preview1_world_hud.png"));

        // 2 — ClickGui, THEMES page
        BufferedImage s2 = blurAndTint(bg, th);
        drawClickGui(s2, th, tm, us, Page.THEMES);
        ImageIO.write(s2, "png", new File(outDir + "/preview2_clickgui_themes.png"));

        // 3 — ClickGui, HUD page
        BufferedImage s3 = blurAndTint(bg, th);
        drawClickGui(s3, th, tm, us, Page.HUD);
        ImageIO.write(s3, "png", new File(outDir + "/preview3_clickgui_hud.png"));

        System.out.println("OK " + w + "x" + h + " us=" + us);
    }

    enum Page { THEMES, HUD }

    // ---------------------------------------------------------------- utils
    static Font loadFont(String f) throws Exception {
        return Font.createFont(Font.TRUETYPE_FONT, new File(FONTS + f));
    }

    static Color col(int argb) {
        return new Color((argb >> 16) & 0xFF, (argb >> 8) & 0xFF, argb & 0xFF, (argb >>> 24) & 0xFF);
    }

    static BufferedImage copy(BufferedImage src) {
        BufferedImage img = new BufferedImage(src.getWidth(), src.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.drawImage(src, 0, 0, null);
        g.dispose();
        return img;
    }

    static BufferedImage blurAndTint(BufferedImage src, Theme th) {
        int w = src.getWidth(), h = src.getHeight();
        int f = 10;
        Image tiny = src.getScaledInstance(Math.max(1, w / f), Math.max(1, h / f), Image.SCALE_AREA_AVERAGING);
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(tiny, 0, 0, w, h, null);
        g.setComposite(AlphaComposite.SrcOver);
        g.setColor(col((th.bg & 0xFFFFFF) | (215 << 24)));
        g.fillRect(0, 0, w, h);
        g.dispose();
        return out;
    }

    static Graphics2D gfx(BufferedImage img) {
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        return g;
    }

    static RoundRectangle2D rr(float x, float y, float w, float h, float r) {
        float a = Math.min(r * 2, Math.min(w, h));
        return new RoundRectangle2D.Float(x, y, w, h, a, a);
    }

    static void shadow(Graphics2D dst, float x, float y, float w, float h, float r, float spread, int argb) {
        int pad = (int) Math.ceil(spread) + 4;
        int bw = (int) Math.ceil(w) + pad * 2, bh = (int) Math.ceil(h) + pad * 2;
        if (bw <= 2 || bh <= 2) return;
        BufferedImage lay = new BufferedImage(bw, bh, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = gfx(lay);
        g.setColor(col(argb));
        g.fill(rr(pad, pad, w, h, r));
        g.dispose();
        int f = Math.max(2, (int) (spread * 0.55f));
        Image tiny = lay.getScaledInstance(Math.max(1, bw / f), Math.max(1, bh / f), Image.SCALE_AREA_AVERAGING);
        dst.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        dst.drawImage(tiny, (int) (x - pad), (int) (y - pad), bw, bh, null);
    }

    static void grad(Graphics2D g, float x, float y, float w, float h, float r, int top, int bot) {
        g.setPaint(new java.awt.GradientPaint(0, y, col(top), 0, y + h, col(bot)));
        g.fill(rr(x, y, w, h, r));
    }

    static void stroke(Graphics2D g, float x, float y, float w, float h, float r, float wd, int argb) {
        g.setColor(col(argb));
        g.setStroke(new BasicStroke(wd, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(rr(x, y, w, h, r));
    }

    static float textW(String s, Font f, float size) {
        return (float) f.deriveFont(size).getStringBounds(s, new java.awt.font.FontRenderContext(null, true, true)).getWidth();
    }

    static void text(Graphics2D g, String s, float x, float y, float size, int argb, Font base) {
        g.setFont(base.deriveFont(size));
        g.setColor(col(argb));
        g.drawString(s, x, y + size * 0.78f); // approximates our baseline-top convention
    }

    static void monoText(Graphics2D g, String s, float x, float y, float size, int argb, Font base) {
        text(g, s, x, y, size, argb, base);
    }

    // ---------------------------------------------------------------- icons
    static void bar(Graphics2D g, float cx, float cy, float len, float t, double ang, int argb) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(col(argb));
        g2.setStroke(new BasicStroke(t, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        double dx = Math.cos(ang) * len / 2, dy = Math.sin(ang) * len / 2;
        g2.drawLine((int) Math.round(cx - dx), (int) Math.round(cy - dy),
                (int) Math.round(cx + dx), (int) Math.round(cy + dy));
        g2.dispose();
    }

    static void iconHud(Graphics2D g, float cx, float cy, float s, int c) {
        float w = s, h = s * 0.72f, x = cx - w / 2, y = cy - h / 2 - s * 0.06f;
        stroke(g, x, y, w, h, s * 0.14f, Math.max(1.2f, s * 0.08f), c);
        g.setColor(col(c));
        g.fill(rr(cx - s * 0.07f, y + h, s * 0.14f, s * 0.14f, s * 0.03f));
        g.fill(rr(cx - s * 0.24f, y + h + s * 0.14f, s * 0.48f, s * 0.09f, s * 0.045f));
    }

    static void iconUi(Graphics2D g, float cx, float cy, float s, int c) {
        float track = Math.max(1.4f, s * 0.07f);
        float x1 = cx - s * 0.28f, x2 = cx + s * 0.10f;
        g.setColor(col(c));
        g.fill(rr(x1, cy - s * 0.42f, track, s * 0.84f, track / 2));
        g.fill(rr(x2, cy - s * 0.42f, track, s * 0.84f, track / 2));
        g.fill(rr(x1 - s * 0.14f, cy - s * 0.06f, s * 0.36f, s * 0.14f, s * 0.07f));
        g.fill(rr(x2 - s * 0.06f, cy - s * 0.30f, s * 0.36f, s * 0.14f, s * 0.07f));
    }

    static void iconThemes(Graphics2D g, float cx, float cy, float s, int c) {
        float r = s * 0.42f;
        stroke(g, cx - r, cy - r, r * 2, r * 2, r, Math.max(1.4f, s * 0.09f), c);
        g.setColor(col(c));
        g.fill(rr(cx - s * 0.12f, cy - s * 0.12f, s * 0.24f, s * 0.24f, s * 0.12f));
    }

    static void iconClient(Graphics2D g, float cx, float cy, float s, int c) {
        float r = s * 0.30f;
        stroke(g, cx - r, cy - r, r * 2, r * 2, r, Math.max(1.4f, s * 0.09f), c);
        float t = Math.max(1.4f, s * 0.10f), e = r + s * 0.14f;
        g.setColor(col(c));
        g.fill(rr(cx - t / 2, cy - e, t, s * 0.16f, t / 2));
        g.fill(rr(cx - t / 2, cy + e - s * 0.16f, t, s * 0.16f, t / 2));
        g.fill(rr(cx - e, cy - t / 2, s * 0.16f, t, t / 2));
        g.fill(rr(cx + e - s * 0.16f, cy - t / 2, s * 0.16f, t, t / 2));
    }

    static void iconClose(Graphics2D g, float cx, float cy, float s, int c) {
        float t = Math.max(1.6f, s * 0.15f), len = s * 0.9f;
        bar(g, cx, cy, len, t, Math.PI / 4, c);
        bar(g, cx, cy, len, t, -Math.PI / 4, c);
    }

    static void iconChevron(Graphics2D g, float cx, float cy, float s, int c) {
        float t = Math.max(1.4f, s * 0.14f), len = s * 0.55f;
        bar(g, cx, cy - s * 0.1f, len, t, Math.PI * 0.25, c);
        g.setColor(col(c));
        g.fill(rr(cx - len * 0.75f, cy + s * 0.10f, len * 0.7f, t, t / 2));
    }

    static void dot(Graphics2D g, float cx, float cy, float r, int c) {
        g.setColor(col(c));
        g.fill(new java.awt.geom.Ellipse2D.Float(cx - r, cy - r, r * 2, r * 2));
    }

    // ------------------------------------------------------------ controls
    static void toggle(Graphics2D g, float x, float y, boolean on, Theme th) {
        float w = 36, h = 18, r = h / 2;
        g.setColor(col(on ? th.accent : th.bg));
        g.fill(rr(x, y, w, h, r));
        stroke(g, x, y, w, h, r, 1f, on ? th.accent : th.border);
        float kx = on ? x + w - h + 2 : x + 2;
        g.setColor(Color.WHITE);
        g.fill(new java.awt.geom.Ellipse2D.Float(kx, y + 2, h - 4, h - 4));
    }

    static void slider(Graphics2D g, float x, float y, float w, String label, float t, Theme th) {
        text(g, label, x, y, 12, th.text, interReg);
        String val = String.format("%.2f", t);
        text(g, val, x + w - textW(val, jbReg, 11), y + 1, 11, th.accent, jbReg);
        float ty = y + 20, track = 5;
        g.setColor(col(th.bg));
        g.fill(rr(x, ty, w, track, track / 2));
        g.setColor(col(th.accent));
        g.fill(rr(x, ty, w * t, track, track / 2));
        g.setColor(Color.WHITE);
        float kx = x + w * t - track;
        g.fill(new java.awt.geom.Ellipse2D.Float(kx, ty - 3, track * 2, track + 6));
    }

    // ---------------------------------------------------------- world HUD
    static void drawWorldHud(BufferedImage img, Theme th, ThemeManager tm) {
        Graphics2D g = gfx(img);
        int w = img.getWidth(), h = img.getHeight();
        float time = 21.07f;

        // watermark
        {
            float s = 18 * HUD_SCALE, x = 0.02f * w, y = 0.03f * h, logoH = s * 1.5f;
            float lw = logoH * (logo.getWidth() / (float) logo.getHeight());
            g.drawImage(logo, (int) x, (int) y, (int) lw, (int) logoH, null);
            float tx = x + lw + 6;
            text(g, "aquamarine", tx, y + (logoH - s) * 0.5f - 1, s, th.text, interSemi);
            float nw = textW("aquamarine", interSemi, s);
            text(g, "2", tx + nw + 3, y + (logoH - s) * 0.5f - 1, s, th.accent, interSemi);
        }
        // fps pill
        {
            float s = 15 * HUD_SCALE, x = 0.02f * w, y = 0.10f * h;
            String label = "144";
            float tw = textW(label, jbMed, s), pw = tw + 22, ph = s + 12;
            shadow(g, x, y, pw, ph, ph / 2, 8, (th.accent & 0xFFFFFF) | (90 << 24));
            grad(g, x, y, pw, ph, ph / 2, th.panel, th.panelAlt);
            stroke(g, x, y, pw, ph, ph / 2, 1f, (th.border & 0xFFFFFF) | (150 << 24));
            text(g, label, x + 11, y + (ph - s) * 0.5f - 1, s, th.accent, jbMed);
            text(g, " fps", x + 11 + tw, y + (ph - s) * 0.5f - 1, s, th.textDim, jbReg);
        }
        // dynamic island
        {
            float s = 13 * HUD_SCALE, pw = 92, ph = 30;
            float x = 0.5f * w - pw / 2, y = 0.03f * h;
            shadow(g, x, y, pw, ph, ph / 2, 12, (th.accent & 0xFFFFFF) | (110 << 24));
            grad(g, x, y, pw, ph, ph / 2, th.panel, th.panelAlt);
            stroke(g, x, y, pw, ph, ph / 2, 1.4f, th.accent);
            String clock = "21:04";
            float cx = x + 14;
            text(g, clock, cx, y + (ph - s) * 0.5f - 1, s, th.text, jbMed);
            float cw = textW(clock, jbMed, s);
            dot(g, cx + cw + 10, y + ph / 2, 2.2f, th.accent);
            text(g, "144 fps", cx + cw + 18, y + (ph - s) * 0.5f - 1, s, th.textDim, jbReg);
        }
        // info corner
        {
            float s = 13 * HUD_SCALE;
            String[] lines = {"144 fps", "42 ms", "124 64 -312"};
            float maxW = 0;
            for (String l : lines) maxW = Math.max(maxW, textW(l, jbReg, s));
            float pw = maxW + 24, lh = s + 7, ph = lines.length * lh + 14;
            float x = 0.98f * w - pw, y = 0.03f * h;
            shadow(g, x, y, pw, ph, 12, 10, (th.bg & 0xFFFFFF) | (160 << 24));
            grad(g, x, y, pw, ph, 12, (th.panel & 0xFFFFFF) | (235 << 24), th.panelAlt);
            stroke(g, x, y, pw, ph, 12, 1f, (th.border & 0xFFFFFF) | (130 << 24));
            float ty = y + 9;
            for (int i = 0; i < lines.length; i++) {
                float tw = textW(lines[i], jbReg, s);
                text(g, lines[i], x + pw - 12 - tw, ty, s,
                        i == 0 ? th.accent : th.textDim, i == 0 ? jbMed : jbReg);
                ty += lh;
            }
        }
        // clock
        {
            float s = 16 * HUD_SCALE;
            String t1 = "21:04", t2 = "Sun, Dec 6";
            float tw = Math.max(textW(t1, jbSemi, s), textW(t2, jbReg, 11));
            float pw = tw + 26, ph = 46;
            float x = 0.98f * w - pw, y = 0.88f * h;
            shadow(g, x, y, pw, ph, 12, 10, (th.bg & 0xFFFFFF) | (170 << 24));
            grad(g, x, y, pw, ph, 12, th.panel, th.panelAlt);
            stroke(g, x, y, pw, ph, 12, 1f, (th.border & 0xFFFFFF) | (130 << 24));
            text(g, t1, x + 13, y + 7, s, th.text, jbSemi);
            text(g, t2, x + 13, y + 7 + s + 3, 11, th.textDim, jbReg);
        }
        // session
        {
            float s = 13 * HUD_SCALE;
            String t1 = "session", t2 = "00:42:17";
            float pw = Math.max(textW(t1, interSemi, s), textW(t2, jbReg, s)) + 26;
            float ph = 44, x = 0.02f * w, y = 0.88f * h;
            shadow(g, x, y, pw, ph, 12, 10, (th.bg & 0xFFFFFF) | (170 << 24));
            grad(g, x, y, pw, ph, 12, th.panel, th.panelAlt);
            stroke(g, x, y, pw, ph, 12, 1f, (th.border & 0xFFFFFF) | (130 << 24));
            text(g, t1, x + 13, y + 7, s, th.textDim, interSemi);
            text(g, t2, x + 13, y + 9 + s, s, th.accent, jbMed);
        }
        g.dispose();
    }

    // ----------------------------------------------------------- ClickGui
    static void drawClickGui(BufferedImage img, Theme th, ThemeManager tm, float us, Page page) {
        Graphics2D g = gfx(img);
        int w = img.getWidth(), h = img.getHeight();

        float dockIcon = 34 * us, dockGap = 14 * us;
        float dockY = h - (34 + 30) * us;
        float panelW = 500 * us, panelH = 360 * us;
        float panelX = (w - panelW) / 2f;
        float panelY = dockY - 18 * us - panelH;
        if (panelY < 12) panelY = 12;

        // panel
        float pad = 18 * us, r = th.radius * us * 1.2f;
        shadow(g, panelX, panelY, panelW, panelH, r, th.shadow * us, (th.accent & 0xFFFFFF) | (120 << 24));
        grad(g, panelX, panelY, panelW, panelH, r,
                (th.panel & 0xFFFFFF) | (244 << 24), (th.panelAlt & 0xFFFFFF) | (245 << 24));
        stroke(g, panelX, panelY, panelW, panelH, r, 1.4f, (th.accent & 0xFFFFFF) | (217 << 24));

        String title = page == Page.THEMES ? "THEMES" : "HUD";
        String sub = page == Page.THEMES ? "pick a palette" : "arrange and toggle your modules";
        text(g, title, panelX + pad, panelY + pad, 15 * us, th.text, interSemi);
        text(g, sub, panelX + pad, panelY + pad + 17 * us, 11 * us, th.textDim, interReg);
        iconClose(g, panelX + panelW - pad - 8 * us, panelY + pad + 6 * us, 14 * us, th.textDim);
        iconChevron(g, panelX + 14 * us, panelY + 14 * us, 16 * us, th.textDim);

        float cx = panelX + pad, cy = panelY + pad + 40 * us;
        float cw = panelW - pad * 2, ch = panelH - pad * 2 - 40 * us;

        if (page == Page.THEMES) {
            int cols = 8;
            float cell = (cw - (cols - 1) * 8 * us) / cols;
            float swatch = cell - 8 * us;
            int maxRows = Math.max(1, (int) ((ch - 92 * us) / cell));
            int shown = Math.min(tm.themes().size(), cols * maxRows);
            for (int i = 0; i < shown; i++) {
                int col = i % cols, row = i / cols;
                float sx = cx + col * cell, sy = cy + row * cell;
                Theme t = tm.themes().get(i);
                grad(g, sx, sy, swatch, swatch, 7 * us, t.panel, t.bg);
                g.setColor(col(t.accent));
                g.fill(rr(sx, sy + swatch * 0.55f, swatch, swatch * 0.45f, 7 * us));
                g.setColor(col(t.accent2));
                g.fill(rr(sx, sy + swatch - 7 * us, swatch, 7 * us, 0));
                if (i == 0) stroke(g, sx - 1.5f, sy - 1.5f, swatch + 3, swatch + 3, 8 * us, 2f, th.accent);
                else stroke(g, sx, sy, swatch, swatch, 7 * us, 1f, (th.border & 0xFFFFFF) | (120 << 24));
            }
            float rowsUsed = (int) Math.ceil(shown / (float) cols);
            float sy = cy + rowsUsed * cell + 6 * us;
            slider(g, cx, sy, cw, "Border wave", th.waveAmp, th);
            slider(g, cx, sy + 40 * us, cw, "Glow", Math.min(1f, th.shadow / 40f), th);
        } else {
            String[][] rows = {
                    {"Watermark", "on"}, {"FPS", "on"}, {"Dynamic Island", "on"}, {"Info Corner", "on"},
                    {"Scoreboard", "off"}, {"Notifications", "on"}, {"Clock", "on"}, {"Session", "on"},
            };
            float rowH = 30 * us;
            float colW = (cw - 14 * us) / 2;
            for (int i = 0; i < rows.length; i++) {
                int col = i / 4, row = i % 4;
                float rx = cx + col * (colW + 14 * us);
                float ry = cy + row * rowH;
                boolean on = rows[i][1].equals("on");
                g.setColor(col((th.bg & 0xFFFFFF) | (140 << 24)));
                g.fill(rr(rx, ry, colW, rowH - 6, 8 * us));
                text(g, rows[i][0], rx + 10 * us, ry + (rowH - 6 - 12 * us) / 2, 12 * us,
                        on ? th.text : th.textDim, interReg);
                toggle(g, rx + colW - 44 * us, ry + 5 * us, on, th);
            }
            float ey = cy + 4 * rowH + 10 * us;
            g.setColor(col(th.panelAlt));
            g.fill(rr(cx, ey, 150 * us, 30 * us, 8 * us));
            stroke(g, cx, ey, 150 * us, 30 * us, 8 * us, 1f, th.border);
            String lbl = "Edit HUD positions";
            text(g, lbl, cx + (150 * us - textW(lbl, interSemi, 12 * us)) / 2,
                    ey + (30 * us - 12 * us) / 2 - 1, 12 * us, th.text, interSemi);
            text(g, "drag elements in-game, then return here",
                    cx + 165 * us, ey + 9 * us, 11 * us, th.textDim, interReg);
        }

        // dock
        Page[] pages = {Page.HUD, Page.THEMES}; // HUD + THEMES highlighted states
        String[] names = {"HUD", "THEMES"};
        float totalW = 4 * dockIcon + 3 * dockGap;
        float dx = (w - (4 * dockIcon + 3 * dockGap)) / 2f;
        float barPad = 12 * us;
        shadow(g, dx - barPad, dockY - barPad, 4 * dockIcon + 3 * dockGap + barPad * 2,
                dockIcon + barPad * 2, (dockIcon + barPad * 2) / 2, 16 * us, (th.bg & 0xFFFFFF) | (200 << 24));
        grad(g, dx - barPad, dockY - barPad, 4 * dockIcon + 3 * dockGap + barPad * 2,
                dockIcon + barPad * 2, (dockIcon + barPad * 2) / 2, th.panel, th.panelAlt);
        stroke(g, dx - barPad, dockY - barPad, 4 * dockIcon + 3 * dockGap + barPad * 2,
                dockIcon + barPad * 2, (dockIcon + barPad * 2) / 2, 1.2f, (th.border & 0xFFFFFF) | (150 << 24));

        for (int i = 0; i < 4; i++) {
            boolean active = (i == 0 && page == Page.HUD) || (i == 2 && page == Page.THEMES);
            float icx = dx + dockIcon / 2, icy = dockY + dockIcon / 2;
            if (active) {
                shadow(g, dx, dockY, dockIcon, dockIcon, dockIcon / 2, 10 * us, (th.accent & 0xFFFFFF) | (140 << 24));
                grad(g, dx, dockY, dockIcon, dockIcon, dockIcon / 2, th.accent, th.accent2);
            } else {
                g.setColor(col((th.panelAlt & 0xFFFFFF) | (230 << 24)));
                g.fill(rr(dx, dockY, dockIcon, dockIcon, dockIcon / 2));
                stroke(g, dx, dockY, dockIcon, dockIcon, dockIcon / 2, 1f, (th.border & 0xFFFFFF) | (150 << 24));
            }
            int c = active ? 0xFFFFFFFF : th.textDim;
            float s = dockIcon * 0.52f;
            switch (i) {
                case 0 -> iconHud(g, icx, icy, s, c);
                case 1 -> iconUi(g, icx, icy, s, c);
                case 2 -> iconThemes(g, icx, icy, s, c);
                case 3 -> iconClient(g, icx, icy, s, c);
            }
            dx += dockIcon + dockGap;
        }
        float cxR = (w - (4 * dockIcon + 3 * dockGap)) / 2f + (4 * dockIcon + 3 * dockGap) + 34 * us;
        float br = dockIcon * 0.32f;
        g.setColor(col((th.panelAlt & 0xFFFFFF) | (220 << 24)));
        g.fill(new java.awt.geom.Ellipse2D.Float(cxR - br, dockY + dockIcon / 2 - br, br * 2, br * 2));
        stroke(g, cxR - br, dockY + dockIcon / 2 - br, br * 2, br * 2, br, 1f, (th.border & 0xFFFFFF) | (140 << 24));
        dot(g, cxR, dockY + dockIcon / 2, br * 0.22f, th.textDim);
        float cx2 = cxR + dockIcon * 0.8f;
        g.setColor(col((th.panelAlt & 0xFFFFFF) | (220 << 24)));
        g.fill(new java.awt.geom.Ellipse2D.Float(cx2 - br, dockY + dockIcon / 2 - br, br * 2, br * 2));
        stroke(g, cx2 - br, dockY + dockIcon / 2 - br, br * 2, br * 2, br, 1f, (th.border & 0xFFFFFF) | (140 << 24));
        iconClose(g, cx2, dockY + dockIcon / 2, br * 2.2f, th.textDim);

        g.dispose();
    }
}
