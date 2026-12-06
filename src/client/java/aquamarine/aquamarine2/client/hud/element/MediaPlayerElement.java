package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudHeader;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.media.MediaArtwork;
import aquamarine.aquamarine2.client.media.MediaSession;
import aquamarine.aquamarine2.client.media.MediaState;
import aquamarine.aquamarine2.client.media.lyrics.LrcParser;
import aquamarine.aquamarine2.client.media.lyrics.Lyrics;
import aquamarine.aquamarine2.client.media.lyrics.LyricsService;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Now playing: the system's current media session (Spotify, browsers, Yandex Music, the Windows
 * Media Player, any MPRIS player on Linux) with cover art, transport controls, a seek bar and
 * synced lyrics that light up word by word.
 * <p>
 * Two sizes: compact (cover, title, a thin bar and the current lyric line) and expanded (larger
 * cover, buttons, a seek bar with times and a scrolling lyrics pane). In the split view the lyrics
 * get a panel of their own. With the chat open the buttons, the bar and the lyric lines can be
 * clicked (a line seeks to it), and a click on the cover switches the size.
 * <p>
 * Lyrics are fetched in the background by {@link LyricsService}; while it looks, or when it is not
 * sure it found the right song, the lyric area simply stays closed.
 */
public final class MediaPlayerElement extends HudElement {
    private static final String SIZE_COMPACT = "Компактный";
    private static final String SIZE_EXPANDED = "Развёрнутый";

    private static final float PAD = 8f;
    private static final float GAP = 5f;
    private static final float W_COMPACT = 200f;
    private static final float W_EXPANDED = 248f;
    private static final float ART_COMPACT = 36f;
    private static final float ART_EXPANDED = 58f;
    private static final float TITLE = 10f;
    private static final float ARTIST = 8.5f;
    private static final float TIME = 7.5f;
    private static final float BAR = 3f;
    private static final float MARQUEE_GAP = 28f;

    private final ModeSetting size = add(new ModeSetting("Размер", SIZE_COMPACT, SIZE_COMPACT, SIZE_EXPANDED));
    private final BoolSetting lyricsOn = add(new BoolSetting("Текст песни", true));
    private final ModeSetting highlight = add(new ModeSetting("Подсветка", "По словам", "По словам", "По строкам"))
            .visibleWhen(this::lyricsEnabled);
    private final NumberSetting lyricLines = add(new NumberSetting("Строк текста", 5, 3, 9, 1))
            .visibleWhen(() -> lyricsEnabled() && expanded());
    private final NumberSetting lyricSize = add(new NumberSetting("Размер текста", 11, 8, 16, 0.5))
            .visibleWhen(this::lyricsEnabled);
    private final NumberSetting offset = add(new NumberSetting("Сдвиг текста", 0, -2000, 2000, 50, " мс"))
            .visibleWhen(this::lyricsEnabled);
    private final MultiSetting sources = add(new MultiSetting("Источники текста", LyricsService.sourceNames(), LyricsService.defaultSources()))
            .visibleWhen(this::lyricsEnabled);
    private final BoolSetting plain = add(new BoolSetting("Несинхронный текст", false))
            .visibleWhen(this::lyricsEnabled);
    private final BoolSetting cover = add(new BoolSetting("Обложка", true));
    private final BoolSetting controls = add(new BoolSetting("Кнопки управления", true));
    private final BoolSetting progress = add(new BoolSetting("Полоса прогресса", true));
    private final BoolSetting times = add(new BoolSetting("Время", true)).visibleWhen(progress::enabled);
    private final NumberSetting hidePaused = add(new NumberSetting("Скрывать на паузе", 30, 0, 120, 5, " с"));

    private final Anim panelW = new Anim(-1f, 12f);
    private final Anim playerH = new Anim(-1f, 12f);
    private final Anim lyricsH = new Anim(0f, 9f);
    private final Anim artIn = new Anim(0f, 7f);
    private final Anim change = new Anim(1f, 7f);
    private final Anim playIcon = new Anim(0f, 14f);
    private final Anim[] buttonHover = {new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f)};
    private final Spring[] buttonPress = {new Spring(1f, 420f, 18f), new Spring(1f, 420f, 18f), new Spring(1f, 420f, 18f)};
    private final Anim barHover = new Anim(0f, 14f);
    private final Anim artHover = new Anim(0f, 14f);
    private final Spring scroll = new Spring(0f, 120f, 20f);
    private final Anim compactLine = new Anim(1f, 7f);

    /** What is drawn: the live state, the last one while fading out, or the editor sample. */
    private MediaState shown = MediaState.NONE;
    private long position;
    private boolean sample;
    private long pausedSince = -1L;
    private String trackKey = "";
    private String prevTitle = "";
    private String prevArtist = "";
    private int artVersion = -1;
    private float marqueeTime;
    private float dt;

    private boolean seeking;
    private float seekFrac;

    // geometry of the current frame, local units
    private float artX, artY, art;
    private float textX, textRight, titleCy, artistCy, albumCy;
    private final float[] btnX = new float[3];
    private float btnY;
    private final float[] btnR = new float[3];
    private float barX, barY, barW;
    private float timeCy;
    private float playerHeight;
    private float lyricsTop;
    private float paneX, paneY, paneW, paneH;

    // lyrics state
    private Lyrics lyrics;
    private Lyrics laidOut;
    private float laidWidth;
    private float laidSize;
    private LineLayout[] layouts = new LineLayout[0];
    private float[] emphasis = new float[0];
    private float[] openness = new float[0];
    private float[] lineTop = new float[0];
    private int currentLine = -1;
    private int compactShown = -1;
    private int compactPrev = -1;
    private int lyricHover = -1;

    /** Word positions of one lyric line wrapped to the pane width at the lyric size. */
    private record LineLayout(String[] words, float[] x, int[] row, float[] w, int rows) {
    }

    private static final Lyrics SAMPLE_LYRICS = LrcParser.parseLrc(String.join("\n",
            "[00:00.60]Здесь появится текст песни",
            "[00:04.20]слово за словом, в такт музыке",
            "[00:08.40]",
            "[00:11.00]обложка, кнопки и перемотка",
            "[00:14.60]работают из открытого чата"), 19000L, "sample");

    public MediaPlayerElement() {
        super("media", "Музыка", Icons.MUSIC, 0f, 0.34f);
        views(false, VIEW_FULL);
        headerSetting(true);
    }

    private boolean lyricsEnabled() {
        return lyricsOn.enabled();
    }

    private boolean expanded() {
        return size.is(SIZE_EXPANDED);
    }

    // ------------------------------------------------------------------ state

    @Override
    protected boolean hasContent(HudFrame frame) {
        if (frame.editing) {
            return true;
        }
        MediaState s = MediaSession.state();
        if (!s.present()) {
            return false;
        }
        double hide = hidePaused.get();
        return s.playing() || hide <= 0 || pausedSince < 0L || (System.nanoTime() - pausedSince) / 1.0e9 < hide;
    }

    private void track(HudFrame frame) {
        if (visible() && HudManager.isActive()) {
            MediaSession.want();
        }
        LyricsService.configure(lyricsOn.enabled() && visible(), sources.get(), plain.enabled());
        MediaState live = MediaSession.state();
        sample = false;
        if (live.present()) {
            shown = live;
        } else if (frame.editing) {
            long t = (System.currentTimeMillis() % 19000L);
            shown = new MediaState("", "Название трека", "Исполнитель", "Альбом", 19000L, t, System.nanoTime(), true, 1.0);
            sample = true;
        }
        if (live.present()) {
            if (live.playing()) {
                pausedSince = -1L;
            } else if (pausedSince < 0L) {
                pausedSince = System.nanoTime();
            }
        }
        position = shown.positionNow();
        String key = shown.trackKey();
        if (!key.equals(trackKey)) {
            if (!trackKey.isEmpty()) {
                change.snap(0f);
            }
            trackKey = key;
            marqueeTime = 0f;
            artIn.snap(0f);
            artVersion = -1;
            scroll.snap(0f);
            compactShown = -1;
            compactPrev = -1;
            seeking = false;
        }
        if (change.get() >= 0.999f) {
            prevTitle = shown.title();
            prevArtist = shown.artist();
        }
        if (MediaArtwork.has(key) && artVersion != MediaArtwork.version()) {
            artVersion = MediaArtwork.version();
            artIn.snap(0f);
        }

        if (sample) {
            lyrics = lyricsOn.enabled() ? SAMPLE_LYRICS : null;
        } else if (lyricsOn.enabled() && shown.present()) {
            LyricsService.Result r = LyricsService.current(shown);
            Lyrics next = r.status() == LyricsService.Status.FOUND ? r.lyrics() : null;
            if (next != null && !next.synced() && !expanded()) {
                // unsynced text has no "current line" to show in one row
                next = null;
            }
            lyrics = next;
        } else {
            lyrics = null;
        }
    }

    // ------------------------------------------------------------------ layout

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        track(frame);
        boolean big = expanded();
        float w = big ? W_EXPANDED : W_COMPACT;
        float top = headerOn() ? HudHeader.HEIGHT + 2f : 0f;

        art = cover.enabled() ? (big ? ART_EXPANDED : ART_COMPACT) : 0f;
        artX = PAD;
        artY = top + PAD;
        textX = art > 0f ? artX + art + 9f : PAD;
        textRight = w - PAD;
        boolean ctl = controls.enabled();
        float rowH = Math.max(art, big ? 46f : 30f);
        if (big) {
            titleCy = artY + 9f;
            artistCy = artY + 21f;
            albumCy = artY + 32f;
            btnY = artY + rowH - 9f;
            btnR[0] = 9f;
            btnR[1] = 11f;
            btnR[2] = 9f;
            btnX[0] = textX + 9f;
            btnX[1] = textX + 9f + 26f;
            btnX[2] = textX + 9f + 52f;
        } else {
            titleCy = artY + rowH * 0.5f - 6f;
            artistCy = artY + rowH * 0.5f + 6.5f;
            btnR[0] = 8f;
            btnR[1] = 10f;
            btnR[2] = 8f;
            btnY = artY + rowH * 0.5f;
            btnX[2] = w - PAD - btnR[2];
            btnX[1] = btnX[2] - btnR[2] - 4f - btnR[1];
            btnX[0] = btnX[1] - btnR[1] - 4f - btnR[0];
            if (ctl) {
                textRight = btnX[0] - btnR[0] - 6f;
            }
        }
        float y = artY + rowH;
        boolean bar = progress.enabled() && shown.durationMs() > 0L;
        if (bar) {
            if (big) {
                barX = PAD;
                barW = w - PAD * 2f;
                barY = y + 9f;
                timeCy = barY + BAR + 7f;
                y = times.enabled() ? timeCy + 5f : barY + BAR;
            } else if (times.enabled()) {
                float tw = Fonts.TEXT.width("00:00", TIME);
                barX = PAD + tw + 6f;
                barW = w - PAD * 2f - (tw + 6f) * 2f;
                barY = y + 8f;
                timeCy = barY + BAR * 0.5f;
                y = barY + BAR + 2f;
            } else {
                barX = PAD;
                barW = w - PAD * 2f;
                barY = y + 7f;
                y = barY + BAR;
            }
        }
        float ph = y + PAD;

        float lyricTarget = lyricsTarget(big, w);
        lyricsH.update(frame.dt, lyricTarget);
        if (panelW.get() < 0f) {
            panelW.snap(w);
            playerH.snap(ph);
        }
        width = panelW.update(frame.dt, w);
        playerHeight = playerH.update(frame.dt, ph);
        boolean split = view() == View.SPLIT;
        float lh = lyricsH.get();
        lyricsTop = split ? playerHeight + GAP : playerHeight - 2f;
        paneX = PAD;
        paneW = width - PAD * 2f;
        paneY = lyricsTop + (split ? PAD - 2f : 2f);
        paneH = Math.max(0f, lh - (split ? PAD * 2f - 4f : PAD));
        height = lh > 0.5f ? lyricsTop + lh : playerHeight;
        updateLyrics(frame.dt);
    }

    /** Full height of the lyric area for the current lyrics, or 0 to keep it closed. */
    private float lyricsTarget(boolean big, float w) {
        if (lyrics == null || lyrics.empty()) {
            return 0f;
        }
        float s = lyricSizeNow();
        layoutLyrics(w - PAD * 2f, s);
        float rowH = s * 1.32f;
        boolean split = view() == View.SPLIT;
        float frameExtra = split ? PAD * 2f - 4f : PAD;
        if (big) {
            return lyricLines.get().floatValue() * (rowH + s * 0.5f) + frameExtra;
        }
        int line = lyrics.synced() ? lyrics.lineAt(position + offsetMs()) : -1;
        int rows = 1;
        if (line >= 0 && line < layouts.length && !lyrics.lines().get(line).gap()) {
            rows = Math.min(2, layouts[line].rows);
        }
        if (line < 0 && !introGap()) {
            return 0f;
        }
        return rows * rowH + 4f + frameExtra;
    }

    private float lyricSizeNow() {
        float s = lyricSize.get().floatValue();
        return expanded() ? s : s * 0.9f;
    }

    private long offsetMs() {
        return offset.get().longValue();
    }

    /** Before the first line, after a long intro: the dots show. */
    private boolean introGap() {
        return lyrics != null && lyrics.synced() && !lyrics.empty() && lyrics.lines().get(0).start() > 2500L
                && position + offsetMs() < lyrics.lines().get(0).start();
    }

    private void layoutLyrics(float maxW, float s) {
        if (lyrics == laidOut && Math.abs(maxW - laidWidth) < 0.5f && Math.abs(s - laidSize) < 0.01f) {
            return;
        }
        boolean sameLyrics = lyrics == laidOut;
        laidOut = lyrics;
        laidWidth = maxW;
        laidSize = s;
        List<Lyrics.Line> lines = lyrics.lines();
        layouts = new LineLayout[lines.size()];
        SdfFont font = Fonts.TEXT_BOLD;
        for (int i = 0; i < lines.size(); i++) {
            Lyrics.Line line = lines.get(i);
            List<Lyrics.Word> words = line.words().isEmpty() && !line.gap()
                    ? List.of(new Lyrics.Word(line.text(), line.start(), line.end())) : line.words();
            int n = words.size();
            String[] text = new String[n];
            float[] x = new float[n];
            int[] row = new int[n];
            float[] wd = new float[n];
            float px = 0f;
            int r = 0;
            for (int k = 0; k < n; k++) {
                String t = words.get(k).text();
                float full = font.width(t, s);
                float ink = font.width(t.stripTrailing(), s);
                if (px > 0f && px + ink > maxW) {
                    r++;
                    px = 0f;
                }
                text[k] = t;
                x[k] = px;
                row[k] = r;
                wd[k] = ink;
                px += full;
            }
            layouts[i] = new LineLayout(text, x, row, wd, n == 0 ? 1 : r + 1);
        }
        if (!sameLyrics) {
            emphasis = new float[lines.size()];
            openness = new float[lines.size()];
            lineTop = new float[lines.size()];
            currentLine = -1;
            int now = lyrics.synced() ? lyrics.lineAt(position + offsetMs()) : -1;
            if (now >= 0) {
                emphasis[now] = 1f;
                openness[now] = 1f;
            }
        }
    }

    private void updateLyrics(float dt) {
        if (lyrics == null || lyrics.empty() || layouts.length != lyrics.lines().size()) {
            currentLine = -1;
            return;
        }
        long t = position + offsetMs();
        int cur = lyrics.synced() ? lyrics.lineAt(t) : -1;
        if (cur >= 0 && cur < lyrics.lines().size()) {
            Lyrics.Line line = lyrics.lines().get(cur);
            boolean next = cur + 1 < lyrics.lines().size();
            // a line that ended long before the next one gives way to the dots
            if (!line.gap() && t > line.end() && next && lyrics.lines().get(cur + 1).start() - line.end() >= 4000L) {
                cur = -2 - cur;
            }
        }
        currentLine = cur;
        float k = 1f - (float) Math.exp(-dt * 9f);
        for (int i = 0; i < emphasis.length; i++) {
            float target = i == cur ? 1f : 0f;
            emphasis[i] += (target - emphasis[i]) * k;
            openness[i] += ((lyrics.lines().get(i).gap() && i == cur ? 1f : 0f) - openness[i]) * k;
        }
        int compactTarget = cur >= 0 ? cur : -1;
        if (compactTarget != compactShown) {
            compactPrev = compactShown;
            compactShown = compactTarget;
            compactLine.snap(0f);
        }
        compactLine.update(dt, 1f);
    }

    // ------------------------------------------------------------------ input

    private boolean chatControls(HudFrame frame) {
        return frame.chatOpen && !sample && shown.present();
    }

    private int buttonAt(float lx, float ly) {
        if (!controls.enabled()) {
            return -1;
        }
        for (int i = 0; i < 3; i++) {
            float r = btnR[i] + 2f;
            if ((lx - btnX[i]) * (lx - btnX[i]) + (ly - btnY) * (ly - btnY) <= r * r) {
                return i;
            }
        }
        return -1;
    }

    private boolean overBar(float lx, float ly) {
        return progress.enabled() && shown.durationMs() > 0L && lx >= barX - 3f && lx <= barX + barW + 3f
                && ly >= barY - 5f && ly <= barY + BAR + 5f;
    }

    private boolean overArt(float lx, float ly) {
        return art > 0f && lx >= artX && lx <= artX + art && ly >= artY && ly <= artY + art;
    }

    /** Index of the lyric line under a point of the expanded pane, or -1. */
    private int lyricAt(float lx, float ly) {
        if (lyrics == null || !lyrics.synced() || !expanded() || paneH < 4f
                || lx < paneX || lx > paneX + paneW || ly < paneY || ly > paneY + paneH) {
            return -1;
        }
        float s = laidSize;
        float rowH = s * 1.32f;
        for (int i = 0; i < lineTop.length && i < layouts.length; i++) {
            if (lyrics.lines().get(i).gap()) {
                continue;
            }
            float top = paneY + lineTop[i] - scroll.get();
            float h = layouts[i].rows * rowH;
            if (ly >= top - 2f && ly <= top + h + 2f) {
                return i;
            }
        }
        return -1;
    }

    @Override
    protected boolean overControl(float lx, float ly) {
        if (sample || !shown.present()) {
            return false;
        }
        return buttonAt(lx, ly) >= 0 || overBar(lx, ly) || overArt(lx, ly) || lyricAt(lx, ly) >= 0;
    }

    @Override
    protected boolean click(float lx, float ly) {
        if (sample || !shown.present()) {
            return false;
        }
        int b = buttonAt(lx, ly);
        if (b >= 0) {
            buttonPress[b].snap(0.82f);
            buttonPress[b].target(1f);
            switch (b) {
                case 0 -> MediaSession.previous();
                case 1 -> MediaSession.togglePlay();
                default -> MediaSession.next();
            }
            return true;
        }
        if (overBar(lx, ly)) {
            seeking = true;
            seekFrac = Easing.clamp01((lx - barX) / Math.max(1f, barW));
            return true;
        }
        if (overArt(lx, ly)) {
            size.set(expanded() ? SIZE_COMPACT : SIZE_EXPANDED);
            HudManager.save();
            return true;
        }
        int line = lyricAt(lx, ly);
        if (line >= 0) {
            MediaSession.seek(Math.max(0L, lyrics.lines().get(line).start() - offsetMs()));
            return true;
        }
        return false;
    }

    @Override
    protected void clickDrag(float lx, float ly) {
        if (seeking) {
            seekFrac = Easing.clamp01((lx - barX) / Math.max(1f, barW));
        }
    }

    @Override
    protected void clickRelease(float lx, float ly) {
        if (seeking) {
            seeking = false;
            if (!Float.isNaN(lx)) {
                seekFrac = Easing.clamp01((lx - barX) / Math.max(1f, barW));
                MediaSession.seek((long) (seekFrac * shown.durationMs()));
            }
        }
    }

    // ------------------------------------------------------------------ drawing

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (!shown.present()) {
            return;
        }
        float lx = Float.NaN;
        float ly = Float.NaN;
        boolean interactive = chatControls(frame);
        if (interactive) {
            lx = localX(frame.mouseX);
            ly = localY(frame.mouseY);
        }
        int hoverBtn = interactive ? buttonAt(lx, ly) : -1;
        for (int i = 0; i < 3; i++) {
            buttonHover[i].update(dt, hoverBtn == i ? 1f : 0f);
            buttonPress[i].update(dt);
        }
        barHover.update(dt, interactive && (overBar(lx, ly) || seeking) ? 1f : 0f);
        artHover.update(dt, interactive && overArt(lx, ly) ? 1f : 0f);
        lyricHover = interactive ? lyricAt(lx, ly) : -1;
        playIcon.update(dt, shown.playing() ? 1f : 0f);
        change.update(dt, 1f);
        marqueeTime += dt;

        boolean split = view() == View.SPLIT;
        float lh = lyricsH.get();
        if (split) {
            frame.panel(c, Shape.rect(x, y, width, playerHeight, 12f));
            if (lh > 1f) {
                c.pushAlpha(Easing.clamp01(lh / 14f));
                frame.panel(c, Shape.rect(x, y + lyricsTop, width, lh, 12f));
                c.popAlpha();
            }
        } else {
            frame.panel(c, Shape.rect(x, y, width, height, 12f));
        }

        if (headerOn()) {
            float hcy = y + PAD + HudHeader.HEIGHT * 0.5f - 3f;
            headerView.draw(c, icon(), title(), sample ? "" : shown.appName(), x + PAD, hcy, x + width - PAD, dt);
            headerView.rule(c, x + PAD, y + HudHeader.HEIGHT + 3f, width - PAD * 2f);
        }

        drawArt(c, x, y);
        drawTitles(c, x, y);
        if (controls.enabled()) {
            drawButtons(c, x, y);
        }
        if (progress.enabled() && shown.durationMs() > 0L) {
            drawBar(c, x, y);
        }
        if (lh > 1f && lyrics != null) {
            if (!split) {
                c.rect(x + PAD, y + lyricsTop, width - PAD * 2f, 1f, 0f, Colors.alpha(Theme.HAIRLINE, Easing.clamp01(lh / 10f)));
            }
            c.pushClip(x + paneX - 2f, y + paneY - 1f, paneW + 4f, paneH + 2f);
            if (expanded()) {
                drawLyricsPane(c, x, y);
            } else {
                drawLyricsCompact(c, x, y);
            }
            c.popClip();
        }
    }

    private void drawArt(Canvas c, float x, float y) {
        if (art <= 0f) {
            return;
        }
        float ax = x + artX;
        float ay = y + artY;
        float r = expanded() ? 9f : 7f;
        Shape box = Shape.rect(ax, ay, art, art, r);
        c.rect(ax, ay, art, art, r, Theme.WELL);
        boolean has = !sample && MediaArtwork.has(trackKey);
        float a = artIn.update(dt, has ? 1f : 0f);
        if (a < 0.999f) {
            c.icon(Icons.ALBUM, ax + art * 0.5f, ay + art * 0.5f, art * 0.42f, Colors.alpha(Theme.TEXT_FAINT, 1f - a));
        }
        if (has && a > 0.002f) {
            float k = 0.94f + 0.06f * Easing.outCubic(a);
            c.pushScale(ax + art * 0.5f, ay + art * 0.5f, k);
            c.shadow(box, 10f, Colors.alpha(Theme.SHADOW, 0.45f * a), true);
            c.artwork(box, Colors.alpha(0xFFFFFFFF, a));
            c.popTransform();
        }
        float hv = artHover.get();
        if (hv > 0.01f) {
            c.rect(ax, ay, art, art, r, Colors.alpha(0xFF000000, 0.35f * hv));
            c.icon(expanded() ? Icons.CHEVRON_DOWN : Icons.LAYOUT, ax + art * 0.5f, ay + art * 0.5f, 12f, Colors.alpha(0xFFFFFFFF, hv));
        }
    }

    private void drawTitles(Canvas c, float x, float y) {
        float tx = x + textX;
        float maxW = Math.max(10f, textRight - textX);
        float e = Easing.outCubic(change.get());
        String title = shown.title();
        String artist = shown.artist().isEmpty() ? shown.appName() : shown.artist();
        if (e < 0.999f) {
            c.pushAlpha(1f - e);
            marquee(c, Fonts.TEXT_BOLD, prevTitle, tx, y + titleCy - 5f * e, TITLE, maxW, Theme.TEXT, 0f);
            marquee(c, Fonts.TEXT, prevArtist, tx, y + artistCy - 5f * e, ARTIST, maxW, Theme.TEXT_DIM, 0f);
            c.popAlpha();
        }
        c.pushAlpha(e);
        float rise = 5f * (1f - e);
        marquee(c, Fonts.TEXT_BOLD, title, tx, y + titleCy + rise, TITLE, maxW, Theme.TEXT, marqueeTime);
        marquee(c, Fonts.TEXT, artist, tx, y + artistCy + rise, ARTIST, maxW, Theme.TEXT_DIM, marqueeTime);
        if (expanded() && !shown.album().isEmpty() && !shown.album().equals(title)) {
            marquee(c, Fonts.TEXT, shown.album(), tx, y + albumCy + rise, ARTIST - 0.5f, maxW, Theme.TEXT_FAINT, marqueeTime);
        }
        c.popAlpha();
    }

    /** Text that does not fit scrolls slowly to the left after a pause, then starts over. */
    private void marquee(Canvas c, SdfFont font, String text, float x, float cy, float size, float maxW, int color, float time) {
        if (text == null || text.isEmpty()) {
            return;
        }
        float w = font.width(text, size);
        if (w <= maxW) {
            c.text(font, text, x, cy, size, color);
            return;
        }
        float distance = w + MARQUEE_GAP;
        float scrollTime = distance / 24f;
        float cycle = 3f + scrollTime;
        float t = time % cycle;
        float off = t < 3f ? 0f : distance * Easing.inOutCubic(Math.min(1f, (t - 3f) / scrollTime));
        c.pushClip(x, cy - size, maxW, size * 2f);
        c.text(font, text, x - off, cy, size, color);
        if (off > 0f) {
            c.text(font, text, x - off + distance, cy, size, color);
        }
        c.popClip();
    }

    private void drawButtons(Canvas c, float x, float y) {
        int[] icons = {Icons.PREV, 0, Icons.NEXT};
        for (int i = 0; i < 3; i++) {
            float cx = x + btnX[i];
            float cy = y + btnY;
            float k = buttonPress[i].get();
            float hv = buttonHover[i].get();
            float r = btnR[i];
            if (i == 1) {
                c.circle(cx, cy, r * k, Colors.lerp(Colors.alpha(Theme.accent, 0.16f), Colors.alpha(Theme.accent, 0.28f), hv));
            } else if (hv > 0.01f) {
                c.circle(cx, cy, r * k, Colors.alpha(Theme.SURFACE_HOVER, hv));
            }
            float size = (i == 1 ? 11f : 9.5f) * k;
            if (i == 1) {
                float p = playIcon.get();
                // pause while playing, play while paused; the two cross-fade with a small turn
                if (p > 0.01f) {
                    c.icon(Icons.PAUSE, cx, cy, size * (0.7f + 0.3f * p), (1f - p) * 0.6f, Colors.alpha(Theme.accent, p));
                }
                if (p < 0.99f) {
                    c.icon(Icons.PLAY, cx + 0.6f, cy, size * (0.7f + 0.3f * (1f - p)), -p * 0.6f, Colors.alpha(Theme.accent, 1f - p));
                }
            } else {
                c.icon(icons[i], cx, cy, size, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv));
            }
        }
    }

    private void drawBar(Canvas c, float x, float y) {
        long dur = shown.durationMs();
        float frac = seeking ? seekFrac : Easing.clamp01(position / (float) dur);
        float hv = barHover.get();
        float h = BAR + hv * 1.5f;
        float bx = x + barX;
        float by = y + barY + BAR * 0.5f - h * 0.5f;
        c.rect(bx, by, barW, h, h * 0.5f, Theme.WELL);
        if (frac > 0f) {
            c.rect(bx, by, Math.max(h, barW * frac), h, h * 0.5f, Colors.lerp(Colors.alpha(Theme.accent, 0.85f), Theme.accent, hv));
        }
        if (hv > 0.01f) {
            float kx = bx + barW * frac;
            c.circle(kx, by + h * 0.5f, 3.5f * hv + 1f, Colors.alpha(Theme.KNOB, hv));
        }
        if (!times.enabled()) {
            return;
        }
        long at = seeking ? (long) (seekFrac * dur) : position;
        String elapsed = clock(at);
        String remaining = "−" + clock(Math.max(0L, dur - at));
        if (expanded()) {
            c.text(Fonts.TEXT, elapsed, bx, y + timeCy, TIME, Theme.TEXT_FAINT);
            c.textRight(Fonts.TEXT, remaining, bx + barW, y + timeCy, TIME, Theme.TEXT_FAINT);
        } else {
            c.textRight(Fonts.TEXT, elapsed, bx - 6f, y + timeCy, TIME, Theme.TEXT_FAINT);
            c.text(Fonts.TEXT, clock(dur), bx + barW + 6f, y + timeCy, TIME, Theme.TEXT_FAINT);
        }
    }

    private static String clock(long ms) {
        long s = ms / 1000L;
        if (s >= 3600L) {
            return String.format(Locale.ROOT, "%d:%02d:%02d", s / 3600L, s / 60L % 60L, s % 60L);
        }
        return String.format(Locale.ROOT, "%d:%02d", s / 60L, s % 60L);
    }

    // ------------------------------------------------------------------ lyrics

    /** Expanded pane: every line stacked, the current one centered a little above the middle. */
    private void drawLyricsPane(Canvas c, float x, float y) {
        float s = laidSize;
        float rowH = s * 1.32f;
        float lineGap = s * 0.5f;
        List<Lyrics.Line> lines = lyrics.lines();
        if (lineTop.length != lines.size()) {
            return;
        }
        // positions: gap lines open only while they play
        float introH = rowH * (introGap() ? 1f : 0f);
        float cursor = introH > 0f ? introH + lineGap : 0f;
        for (int i = 0; i < lines.size(); i++) {
            lineTop[i] = cursor;
            float h = lines.get(i).gap() ? rowH * openness[i] : layouts[i].rows * rowH;
            cursor += h + (lines.get(i).gap() ? lineGap * openness[i] : lineGap);
        }
        float total = cursor;
        float target;
        int cur = currentLine >= 0 ? currentLine : currentLine <= -2 ? -2 - currentLine : -1;
        if (!lyrics.synced()) {
            float p = shown.durationMs() > 0L ? Easing.clamp01(position / (float) shown.durationMs()) : 0f;
            target = Math.max(0f, (total - paneH) * p);
        } else if (cur < 0) {
            target = 0f;
        } else {
            float h = lines.get(cur).gap() ? rowH : layouts[cur].rows * rowH;
            target = lineTop[cur] + h * 0.5f - paneH * 0.4f;
        }
        target = Math.max(0f, Math.min(target, Math.max(0f, total - paneH * 0.5f)));
        scroll.target(target);
        scroll.update(dt);
        float sc = scroll.get();
        float ox = x + paneX;
        float oy = y + paneY - sc;
        float fade = Math.min(16f, paneH * 0.25f);
        long t = position + offsetMs();

        if (introH > 0f) {
            Lyrics.Line first = lines.get(0);
            drawDots(c, ox, oy + rowH * 0.5f, s, Easing.clamp01(t / (float) Math.max(1L, first.start())), edgeAlpha(rowH * 0.5f - sc, fade));
        }
        for (int i = 0; i < lines.size(); i++) {
            float top = lineTop[i];
            Lyrics.Line line = lines.get(i);
            float h = line.gap() ? rowH * openness[i] : layouts[i].rows * rowH;
            if (top - sc + h < -rowH || top - sc > paneH + rowH) {
                continue;
            }
            float edge = edgeAlpha(top - sc + h * 0.5f, fade);
            if (edge <= 0.01f) {
                continue;
            }
            if (line.gap()) {
                if (openness[i] > 0.02f) {
                    long gapEnd = i + 1 < lines.size() ? lines.get(i + 1).start() : line.end();
                    float p = Easing.clamp01((t - line.start()) / (float) Math.max(1L, gapEnd - line.start()));
                    drawDots(c, ox, oy + top + h * 0.5f, s * openness[i], p, edge * openness[i]);
                }
                continue;
            }
            float e = emphasis[i];
            boolean active = i == currentLine;
            // lines that are not playing sit back a little: smaller and fainter, the farther the fainter
            float distance = cur < 0 ? Math.abs(i) : Math.abs(i - cur);
            float rest = lyrics.synced() ? Math.max(0.28f, 1f - 0.2f * distance) : 0.85f;
            float alpha = edge * (rest + (1f - rest) * e);
            if (lyricHover == i && !active) {
                alpha = Math.max(alpha, edge * 0.9f);
            }
            float k = 0.92f + 0.08f * e;
            c.pushScale(ox, oy + top + h * 0.5f, k);
            c.pushAlpha(alpha);
            drawLine(c, i, ox, oy + top, rowH, s, active && lyrics.synced(), lyrics.synced() ? e : 0f, t);
            c.popAlpha();
            c.popTransform();
        }
    }

    /** Lines fade out toward the top and bottom edges of the pane instead of being cut off. */
    private float edgeAlpha(float centerInPane, float fade) {
        float top = Easing.clamp01((centerInPane + fade * 0.25f) / fade);
        float bottom = Easing.clamp01((paneH - centerInPane + fade * 0.25f) / fade);
        return top * bottom;
    }

    /** Compact: only the current line; a new line rises in while the previous one leaves upward. */
    private void drawLyricsCompact(Canvas c, float x, float y) {
        float s = laidSize;
        float rowH = s * 1.32f;
        float ox = x + paneX;
        float oy = y + paneY + 2f;
        long t = position + offsetMs();
        float e = Easing.outCubic(compactLine.get());
        if (compactPrev >= 0 && e < 0.999f && compactPrev < layouts.length) {
            c.pushAlpha(1f - e);
            drawCompactLine(c, compactPrev, ox, oy - 8f * e, rowH, s, t, false);
            c.popAlpha();
        }
        c.pushAlpha(e);
        float rise = 8f * (1f - e);
        if (compactShown >= 0 && compactShown < layouts.length) {
            drawCompactLine(c, compactShown, ox, oy + rise, rowH, s, t, true);
        } else if (introGap()) {
            drawDots(c, ox, oy + rise + rowH * 0.5f, s, Easing.clamp01(t / (float) Math.max(1L, lyrics.lines().get(0).start())), 1f);
        } else if (currentLine <= -2) {
            int last = -2 - currentLine;
            Lyrics.Line line = lyrics.lines().get(last);
            long gapEnd = last + 1 < lyrics.lines().size() ? lyrics.lines().get(last + 1).start() : line.end();
            drawDots(c, ox, oy + rise + rowH * 0.5f, s, Easing.clamp01((t - line.end()) / (float) Math.max(1L, gapEnd - line.end())), 1f);
        }
        c.popAlpha();
    }

    private void drawCompactLine(Canvas c, int index, float ox, float oy, float rowH, float s, long t, boolean active) {
        Lyrics.Line line = lyrics.lines().get(index);
        if (line.gap()) {
            long gapEnd = index + 1 < lyrics.lines().size() ? lyrics.lines().get(index + 1).start() : line.end();
            drawDots(c, ox, oy + rowH * 0.5f, s, Easing.clamp01((t - line.start()) / (float) Math.max(1L, gapEnd - line.start())), 1f);
            return;
        }
        c.pushClip(ox - 2f, oy - 2f, paneW + 4f, rowH * 2f + 2f);
        drawLine(c, index, ox, oy, rowH, s, active, active ? 1f : 0f, t);
        c.popClip();
    }

    /**
     * One lyric line. While it plays, sung words are bright, the coming ones faint, and the word
     * being sung fills from left to right; sung words also rise by a hair, as in Apple Music.
     */
    private void drawLine(Canvas c, int index, float ox, float oy, float rowH, float s, boolean active, float e, long t) {
        LineLayout layout = layouts[index];
        Lyrics.Line line = lyrics.lines().get(index);
        List<Lyrics.Word> words = line.words();
        boolean byWord = highlight.is("По словам") && active && words.size() == layout.words().length;
        int bright = Theme.TEXT;
        int faint = Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, 0.35f);
        int lineColor = Colors.lerp(faint, bright, e);
        for (int k = 0; k < layout.words().length; k++) {
            String text = layout.words()[k].stripTrailing();
            if (text.isEmpty()) {
                continue;
            }
            float wx = ox + layout.x()[k];
            float cy = oy + layout.row()[k] * rowH + rowH * 0.5f;
            if (!byWord) {
                c.text(Fonts.TEXT_BOLD, text, wx, cy, s, active && !lyrics.synced() ? Theme.TEXT_DIM : lineColor);
                continue;
            }
            Lyrics.Word w = words.get(k);
            float p = w.end() <= w.start() ? (t >= w.start() ? 1f : 0f)
                    : Easing.clamp01((t - w.start()) / (float) (w.end() - w.start()));
            float lift = -0.9f * Easing.outCubic(Easing.clamp01((t - w.start()) / 260f));
            if (p >= 1f) {
                c.text(Fonts.TEXT_BOLD, text, wx, cy + lift, s, bright);
            } else if (p <= 0f) {
                c.text(Fonts.TEXT_BOLD, text, wx, cy, s, faint);
            } else {
                float ww = layout.w()[k];
                float feather = Math.max(3f, s * 0.6f);
                float sweep = wx - feather + (ww + feather * 2f) * p;
                c.beginGradient(sweep - feather, cy, sweep + feather, cy, faint);
                c.text(Fonts.TEXT_BOLD, text, wx, cy + lift, s, bright);
                c.endGradient();
            }
        }
    }

    /** Three dots for an instrumental break; they light up one after another as it passes, then fold away. */
    private static void drawDots(Canvas c, float x, float cy, float s, float p, float alpha) {
        float r = Math.max(1.2f, s * 0.2f);
        float spacing = r * 3.4f;
        float out = p > 0.9f ? Easing.clamp01((1f - p) / 0.1f) : 1f;
        float grow = 0.85f + 0.15f * Easing.clamp01(p / 0.9f);
        int faint = Colors.alpha(Theme.TEXT_FAINT, alpha);
        int lit = Colors.alpha(Theme.TEXT, alpha);
        for (int k = 0; k < 3; k++) {
            float f = Easing.clamp01(p * 3.3f - k);
            float rr = r * grow * out;
            if (rr > 0.2f) {
                c.circle(x + r + k * spacing, cy, rr, Colors.lerp(faint, lit, f));
            }
        }
    }
}
