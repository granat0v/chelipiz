package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudManager;
import zombie.client.media.MediaArtwork;
import zombie.client.media.MediaSession;
import zombie.client.media.MediaState;
import zombie.client.media.lyrics.LrcParser;
import zombie.client.media.lyrics.Lyrics;
import zombie.client.media.lyrics.LyricsService;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.Shape;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.Icons;
import zombie.client.render.font.SdfFont;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;
import zombie.client.ui.anim.Spring;

import java.util.List;
import java.util.Locale;

/**
 * Now playing: the system's current media session (Spotify, browsers, Yandex Music, the Windows
 * Media Player, any MPRIS player on Linux) with its cover and synced lyrics that fill word by word.
 * <p>
 * One quiet card: cover, title and artist, a hairline progress bar, and under it the lyric lines in
 * the same card (the current one, optionally the next ones), no header and no second panel. The
 * transport buttons appear with the open chat, where they can be used; otherwise level bars show
 * that the track plays. In the "island" mode the card hides and the {@link IslandElement island}
 * shows the track instead, cover and the sung line inside the pill.
 * <p>
 * Lyrics are fetched in the background by {@link LyricsService}; while it looks, or when it is not
 * sure it found the right song, the lyric area simply stays closed.
 */
public final class MediaPlayerElement extends HudElement {
    public static final String MODE_CARD = "Карточка";
    public static final String MODE_ISLAND = "В островке";
    public static final String MODE_UNDER_ISLAND = "Под островком";
    public static final String STYLE_LINES = "По строкам";
    public static final String STYLE_INLINE = "В строчку";
    public static final String STYLE_SEPARATE = "Отдельно";
    private static final String BY_WORD = "По словам";

    private static final float PAD = 5.5f;
    private static final float W = 154f;
    private static final float ART = 23f;
    private static final float TITLE = 8.1f;
    private static final float ARTIST = 6.9f;
    private static final float TIME = 6.2f;
    private static final float BAR = 1.9f;
    private static final float MARQUEE_GAP = 22f;

    private final ModeSetting mode = add(new ModeSetting("Режим", MODE_CARD, MODE_CARD, MODE_ISLAND, MODE_UNDER_ISLAND));
    private final BoolSetting lyricsOn = add(new BoolSetting("Текст песни", true));
    private final ModeSetting lyricStyle = add(new ModeSetting("Стиль текста", STYLE_LINES, STYLE_LINES, STYLE_INLINE, STYLE_SEPARATE))
            .visibleWhen(() -> lyricsOn.enabled() && !inIslandMode())
            .describe("По строкам — внутри карточки; В строчку — плавная лента по песне; Отдельно — отдельный блок Lyrics");
    private final BoolSetting plainLyrics = add(new BoolSetting("Текст без тайминга", true))
            .visibleWhen(lyricsOn::enabled);
    private final NumberSetting lyricLines = add(new NumberSetting("Строк текста", 1, 1, 3, 1))
            .visibleWhen(() -> lyricsOn.enabled() && !inIslandMode() && lyricStyle.is(STYLE_LINES));
    private final NumberSetting lyricSize = add(new NumberSetting("Размер текста", 7.2, 6.5, 11, 0.5))
            .visibleWhen(() -> lyricsOn.enabled() && !inIslandMode() && !lyricStyle.is(STYLE_SEPARATE));
    private final ModeSetting highlight = add(new ModeSetting("Подсветка", BY_WORD, BY_WORD, "По строкам"))
            .visibleWhen(lyricsOn::enabled);
    private final NumberSetting offset = add(new NumberSetting("Сдвиг текста", 0, -2000, 2000, 50, " мс"))
            .visibleWhen(lyricsOn::enabled);
    private final BoolSetting cover = add(new BoolSetting("Обложка", true));
    private final ModeSetting artStyle = add(new ModeSetting("Форма обложки", "Скруглённая", "Скруглённая", "Круг"))
            .visibleWhen(cover::enabled);
    private final BoolSetting progress = add(new BoolSetting("Полоса прогресса", true));
    private final BoolSetting times = add(new BoolSetting("Время", true)).visibleWhen(() -> progress.enabled() && !inIslandMode());
    private final NumberSetting hidePaused = add(new NumberSetting("Скрывать на паузе", 30, 0, 120, 5, " с"));

    private final Anim cardH = new Anim(-1f, 12f);
    private final Anim lyricsH = new Anim(0f, 10f);
    private final Anim artIn = new Anim(0f, 7f);
    private final Anim change = new Anim(1f, 7f);
    private final Anim playIcon = new Anim(0f, 14f);
    private final Anim controlsIn = new Anim(0f, 10f);
    private final Anim[] buttonHover = {new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f)};
    private final Spring[] buttonPress = {new Spring(1f, 420f, 18f), new Spring(1f, 420f, 18f), new Spring(1f, 420f, 18f)};
    private final Anim barHover = new Anim(0f, 14f);
    private final Spring scroll = new Spring(0f, 130f, 21f);
    /** First line in the lyric window; before the current one only near the end of the song. */
    private int windowFirst;
    private final MediaDraw.Levels levels = new MediaDraw.Levels();
    private final MediaDraw.Stream inlineStream = new MediaDraw.Stream();
    private boolean wasSeparate;

    /** What is drawn: the live state, the last one while fading out, or the editor sample. */
    private MediaState shown = MediaState.NONE;
    private long position;
    private boolean sample;
    private boolean live;
    private long pausedSince = -1L;
    private String trackKey = "";
    private String prevTitle = "";
    private String prevArtist = "";
    private int artVersion = -1;
    private float marqueeTime;
    private float dt;
    private boolean chat;

    private boolean seeking;
    private float seekFrac;

    // geometry of the current frame, local units
    private float cardW = W;
    private float art;
    private float textX;
    private float textRight;
    private float rightW;
    private final float[] btnX = new float[3];
    private final float[] btnR = {5.5f, 7f, 5.5f};
    private float rowCy;
    private float barX;
    private float barY;
    private float barW;
    private float lyricsTop;
    private float paneW;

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
    private int lyricHover = -1;

    /** Word positions of one lyric line wrapped to the pane width at the lyric size. */
    private record LineLayout(float[] x, int[] row, int rows) {
    }

    static final Lyrics SAMPLE_LYRICS = LrcParser.parseLrc(String.join("\n",
            "[00:00.60]Текст песни в такт музыке",
            "[00:04.20]Слово за словом, без шума",
            "[00:07.80]Слова подсвечиваются по такту",
            "[00:11.20]Управление из открытого чата",
            "[00:14.80]Чистый звук и живое стекло"), 19000L, "sample");

    public MediaPlayerElement() {
        super("media", "Media", Icons.MUSIC, 0f, 0.3f);
        plainLyrics.describe("Показывать полный текст (в том числе с Genius), если синхронный не найден");
    }

    // ------------------------------------------------------------------ island bridge

    /** Whether the track is shown in the island instead of the card. */
    public boolean inIslandMode() {
        return mode.is(MODE_ISLAND);
    }

    /** Whether the player card docks right beneath the island and matches its width. */
    public boolean underIsland() {
        return mode.is(MODE_UNDER_ISLAND);
    }

    @Override
    protected boolean fixedPosition() {
        return underIsland();
    }

    /** True when the island should show the track now: island mode, a live session, not hidden for the pause. */
    public boolean islandActive() {
        return visible() && inIslandMode() && live && !hiddenByPause();
    }

    /** Whether the track plays (the island lets boss bars win while it is paused). */
    public boolean playing() {
        return shown.playing();
    }

    public MediaState state() {
        return shown;
    }

    public long positionMs() {
        return seeking ? (long) (seekFrac * shown.durationMs()) : position;
    }

    /** Lyric time: the position with the user's offset. */
    public long lyricTime() {
        return position + offset.get().longValue();
    }

    /** Current lyrics, or null. */
    public Lyrics lyrics() {
        return lyrics;
    }

    /** Index of the line playing now (it may be a break line), -1 before the first. */
    public int currentLine() {
        return currentLine;
    }

    public boolean byWord() {
        return highlight.is(BY_WORD) && (lyrics == null || lyrics.synced());
    }

    boolean lyricsEnabled() {
        return lyricsOn.enabled();
    }

    boolean plainLyricsEnabled() {
        return plainLyrics.enabled();
    }

    /** Active line index for both synced lyrics (timestamped) and plain lyrics (proportional to playback progress). */
    private int activeLine(Lyrics l) {
        if (l == null || l.empty()) {
            return -1;
        }
        if (l.synced()) {
            return l.lineAt(lyricTime());
        }
        long dur = shown.durationMs();
        if (dur <= 0L) {
            for (int i = 0; i < l.lines().size(); i++) {
                if (!l.lines().get(i).gap()) {
                    return i;
                }
            }
            return 0;
        }
        int count = 0;
        for (Lyrics.Line line : l.lines()) {
            if (!line.gap()) {
                count++;
            }
        }
        if (count == 0) {
            return -1;
        }
        double frac = Math.max(0.0, Math.min(0.9999, position / (double) dur));
        int pick = (int) (frac * count);
        int seen = 0;
        for (int i = 0; i < l.lines().size(); i++) {
            if (!l.lines().get(i).gap()) {
                if (seen == pick) {
                    return i;
                }
                seen++;
            }
        }
        return l.lines().size() - 1;
    }

    public boolean coverShown() {
        return cover.enabled();
    }

    public boolean progressShown() {
        return progress.enabled();
    }

    /** Whether the texture holds this track's cover. */
    public boolean hasArt() {
        return !sample && MediaArtwork.has(trackKey);
    }

    // ------------------------------------------------------------------ state

    private boolean hiddenByPause() {
        double hide = hidePaused.get();
        return !shown.playing() && hide > 0 && pausedSince >= 0L && (System.nanoTime() - pausedSince) / 1.0e9 >= hide;
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        if (frame.editing) {
            return true;
        }
        return !inIslandMode() && live && !hiddenByPause();
    }

    private void track(HudFrame frame) {
        if (visible() && HudManager.isActive()) {
            MediaSession.want();
        }
        boolean sep = lyricsOn.enabled() && !inIslandMode() && lyricStyle.is(STYLE_SEPARATE);
        if (sep && !wasSeparate) {
            HudManager.LYRICS.setVisible(true);
        }
        wasSeparate = sep;
        boolean lyricsWanted = lyricsOn.enabled() && (visible() || (inIslandMode() && HudManager.ISLAND.visible()));
        boolean standaloneWanted = HudManager.LYRICS.wantsLyrics();
        LyricsService.configure(lyricsWanted || standaloneWanted,
                (lyricsWanted && plainLyrics.enabled()) || (standaloneWanted && HudManager.LYRICS.wantsPlainLyrics()));
        MediaState now = MediaSession.state();
        sample = false;
        live = now.present();
        if (live) {
            shown = now;
            if (now.playing()) {
                pausedSince = -1L;
            } else if (pausedSince < 0L) {
                pausedSince = System.nanoTime();
            }
        } else if (frame.editing && !inIslandMode()) {
            long t = System.currentTimeMillis() % 19000L;
            shown = new MediaState("", "Название трека", "Исполнитель", "Альбом", 19000L, t, System.nanoTime(), true, 1.0);
            sample = true;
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
            inlineStream.reset();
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
            lyrics = next != null && (next.synced() || plainLyrics.enabled()) ? next : null;
        } else {
            lyrics = null;
        }
        playIcon.update(frame.dt, shown.playing() ? 1f : 0f);
        levels.update(frame.dt, shown.playing() && live);
    }

    // ------------------------------------------------------------------ layout

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        track(frame);
        chat = frame.chatOpen && !sample && live;
        if (inIslandMode()) {
            // only a small placeholder in the editor, so the block can still be found and set up
            width = 150f;
            height = 26f;
            updateLyrics(frame.dt);
            return;
        }
        float ctl = controlsIn.update(frame.dt, chat ? 1f : 0f);
        cardW = underIsland() && HudManager.ISLAND.visible()
                ? Math.max(138f, Math.min(228f, HudManager.ISLAND.bounds()[2] / Math.max(0.01f, scale())))
                : W;
        art = cover.enabled() ? ART : 0f;
        textX = art > 0f ? PAD + art + 9f : PAD + 3f;
        rowCy = PAD + Math.max(art, 24f) * 0.5f;
        float buttonsW = btnR[0] * 2f + btnR[1] * 2f + btnR[2] * 2f + 6f;
        float levelsW = MediaDraw.Levels.width();
        rightW = levelsW + (buttonsW - levelsW) * Easing.inOutCubic(ctl);
        btnX[2] = cardW - PAD - btnR[2];
        btnX[1] = btnX[2] - btnR[2] - 3f - btnR[1];
        btnX[0] = btnX[1] - btnR[1] - 3f - btnR[0];
        textRight = cardW - PAD - rightW - 6f;

        float y = PAD + Math.max(art, 24f);
        boolean bar = progress.enabled() && shown.durationMs() > 0L;
        if (bar) {
            float tw = times.enabled() ? Fonts.TEXT.width(clock(Math.max(shown.durationMs(), 60_000L)), TIME) + 6f : 0f;
            barX = PAD + 2f + tw;
            barW = cardW - PAD * 2f - 4f - tw * 2f;
            barY = y + 4.5f;
            y = barY + BAR;
        }
        float ch = y + PAD - 0.5f;
        paneW = cardW - PAD * 2f;
        lyricsTop = y + (bar ? 10f : 7.5f);
        float lyricTarget = lyricsTarget();
        lyricsH.update(frame.dt, lyricTarget);
        if (cardH.get() < 0f) {
            cardH.snap(ch);
        }
        float base = cardH.update(frame.dt, ch);
        width = cardW;
        float lh = lyricsH.get();
        height = lh > 0.5f ? Math.max(base, lyricsTop + lh + PAD + 0.5f) : base;
        updateLyrics(frame.dt);
    }

    private float lyricSizeNow() {
        return lyricSize.get().floatValue();
    }

    private float rowH() {
        return laidSize * 1.3f;
    }

    /** Height of the lyric window: the configured number of lines from the current one, or 0 to keep it closed. */
    private float lyricsTarget() {
        if (lyrics == null || lyrics.empty() || lyricStyle.is(STYLE_SEPARATE)) {
            return 0f;
        }
        float s = lyricSizeNow();
        layoutLyrics(paneW, s);
        if (lyricStyle.is(STYLE_INLINE)) {
            return Math.max(s * 1.75f, 13.5f);
        }
        float rowH = s * 1.3f;
        float gap = s * 0.42f;
        int n = lyricLines.get().intValue();
        int cur = activeLine(lyrics);
        int first = Math.max(0, cur);
        float h = 0f;
        int counted = 0;
        for (int i = first; i < layouts.length && counted < n; i++) {
            if (lyrics.lines().get(i).gap() && i != cur) {
                continue;
            }
            int rows = lyrics.lines().get(i).gap() ? 1 : Math.min(2, layouts[i].rows);
            h += rows * rowH + (counted > 0 ? gap : 0f);
            counted++;
        }
        // near the end there are not enough lines ahead: show the last ones instead of shrinking,
        // the window stops and the highlight walks down through them
        windowFirst = first;
        for (int i = first - 1; i >= 0 && counted < n && cur >= 0; i--) {
            if (lyrics.lines().get(i).gap()) {
                continue;
            }
            h += Math.min(2, layouts[i].rows) * rowH + gap;
            counted++;
            windowFirst = i;
        }
        if (cur < 0 && introGap()) {
            h = Math.max(h, rowH);
        }
        return Math.max(rowH, h);
    }

    private boolean introGap() {
        return lyrics != null && lyrics.synced() && !lyrics.empty() && lyrics.lines().get(0).start() > 2500L && lyricTime() < lyrics.lines().get(0).start();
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
            List<Lyrics.Word> words = lines.get(i).words();
            int n = words.size();
            float[] x = new float[n];
            int[] row = new int[n];
            float px = 0f;
            int r = 0;
            for (int k = 0; k < n; k++) {
                String t = words.get(k).text();
                float full = font.width(t, s);
                float ink = font.width(t.stripTrailing(), s);
                // syllables of one word (no space before) stay together on a row
                boolean joined = k > 0 && !words.get(k - 1).text().endsWith(" ");
                if (px > 0f && px + ink > maxW && !joined) {
                    r++;
                    px = 0f;
                }
                x[k] = px;
                row[k] = r;
                px += full;
            }
            layouts[i] = new LineLayout(x, row, n == 0 ? 1 : r + 1);
        }
        if (!sameLyrics) {
            emphasis = new float[lines.size()];
            openness = new float[lines.size()];
            lineTop = new float[lines.size()];
            currentLine = -1;
            int now = activeLine(lyrics);
            if (now >= 0) {
                emphasis[now] = 1f;
                openness[now] = 1f;
            }
        }
    }

    private void updateLyrics(float dt) {
        if (lyrics == null || lyrics.empty()) {
            currentLine = -1;
            return;
        }
        if (layouts.length != lyrics.lines().size()) {
            layoutLyrics(paneW > 0f ? paneW : W - PAD * 2f, lyricSizeNow());
        }
        // long silences are break lines of their own (see LrcParser.withBreaks), so the playing line is simply the last one started
        int cur = activeLine(lyrics);
        currentLine = cur;
        float k = 1f - (float) Math.exp(-dt * 10f);
        for (int i = 0; i < emphasis.length; i++) {
            emphasis[i] += ((i == cur ? 1f : 0f) - emphasis[i]) * k;
            openness[i] += ((lyrics.lines().get(i).gap() && i == cur ? 1f : 0f) - openness[i]) * k;
        }
    }

    // ------------------------------------------------------------------ input

    private int buttonAt(float lx, float ly) {
        if (!chat || controlsIn.get() < 0.5f) {
            return -1;
        }
        for (int i = 0; i < 3; i++) {
            float r = btnR[i] + 2.5f;
            if ((lx - btnX[i]) * (lx - btnX[i]) + (ly - rowCy) * (ly - rowCy) <= r * r) {
                return i;
            }
        }
        return -1;
    }

    private boolean overBar(float lx, float ly) {
        return chat && MediaSession.canSeek() && progress.enabled() && shown.durationMs() > 0L
                && lx >= barX - 3f && lx <= barX + barW + 3f && ly >= barY - 5f && ly <= barY + BAR + 5f;
    }

    private boolean overArt(float lx, float ly) {
        return chat && art > 0f && lx >= PAD && lx <= PAD + art && ly >= PAD && ly <= PAD + art;
    }

    /** Index of the lyric line under a point, or -1. */
    private int lyricAt(float lx, float ly) {
        if (!chat || lyrics == null || !MediaSession.canSeek() || lyricsH.get() < 4f
                || lx < PAD || lx > cardW - PAD || ly < lyricsTop || ly > lyricsTop + lyricsH.get()) {
            return -1;
        }
        if (!lyricStyle.is(STYLE_LINES)) {
            return -1;
        }
        float rowH = rowH();
        for (int i = 0; i < lineTop.length && i < layouts.length; i++) {
            if (lyrics.lines().get(i).gap()) {
                continue;
            }
            float top = lyricsTop + lineTop[i] - scroll.get();
            float h = Math.min(2, layouts[i].rows) * rowH;
            if (ly >= top - 2f && ly <= top + h + 2f) {
                return i;
            }
        }
        return -1;
    }

    @Override
    protected boolean overControl(float lx, float ly) {
        if (sample || !live || inIslandMode()) {
            return false;
        }
        return buttonAt(lx, ly) >= 0 || overBar(lx, ly) || overArt(lx, ly) || lyricAt(lx, ly) >= 0;
    }

    @Override
    protected boolean click(float lx, float ly) {
        if (sample || !live || inIslandMode()) {
            return false;
        }
        int b = buttonAt(lx, ly);
        if (b >= 0) {
            buttonPress[b].snap(0.8f);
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
            MediaSession.togglePlay();
            return true;
        }
        int line = lyricAt(lx, ly);
        if (line >= 0 && lyrics != null && lyrics.synced()) {
            MediaSession.seek(Math.max(0L, lyrics.lines().get(line).start() - offset.get().longValue()));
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

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (inIslandMode()) {
            drawIslandPlaceholder(c, frame, x, y);
            return;
        }
        if (!shown.present()) {
            return;
        }
        float lx = Float.NaN;
        float ly = Float.NaN;
        if (chat) {
            lx = localX(frame.mouseX);
            ly = localY(frame.mouseY);
        }
        int hoverBtn = buttonAt(lx, ly);
        for (int i = 0; i < 3; i++) {
            buttonHover[i].update(dt, hoverBtn == i ? 1f : 0f);
            buttonPress[i].update(dt);
        }
        barHover.update(dt, overBar(lx, ly) || seeking ? 1f : 0f);
        lyricHover = lyricAt(lx, ly);
        change.update(dt, 1f);
        marqueeTime += dt;

        boolean has = hasArt();
        int accent = MediaDraw.coverAccent(has);
        float lh = lyricsH.get();
        // Single unified Apple Music / Linear style card with a subtle hairline before lyrics
        HudChrome.frame(c, x, y, width, height, 0, false);
        drawArt(c, x, y, has, overArt(lx, ly));
        drawTitles(c, x, y);
        drawRight(c, x, y, accent);
        if (progress.enabled() && shown.durationMs() > 0L) {
            drawBar(c, x, y, accent);
        }
        if (lh > 1f && lyrics != null) {
            HudChrome.softLine(c, x + PAD, y + lyricsTop - 3.5f, width - PAD * 2f, 0.7f);
            c.pushClip(x + PAD - 1f, y + lyricsTop - 1f, paneW + 2f, lh + 2f);
            drawLyrics(c, x + PAD, y + lyricsTop, lh);
            c.popClip();
        }
    }

    private void drawIslandPlaceholder(Canvas c, HudFrame frame, float x, float y) {
        HudChrome.frame(c, x, y, width, height, Theme.accent, false);
        c.icon(Icons.MUSIC, x + 13f, y + height * 0.5f, 9f, Theme.accent);
        c.text(Fonts.TEXT_BOLD, "Плеер в островке", x + 24f, y + height * 0.5f, 8f, Theme.TEXT_DIM);
    }

    private void drawArt(Canvas c, float x, float y, boolean has, boolean hover) {
        if (art <= 0f) {
            return;
        }
        float ax = x + PAD + 2f;
        float ay = y + rowCy - art * 0.5f;
        float cx = ax + art * 0.5f;
        float cy = ay + art * 0.5f;
        boolean round = artStyle.is("Круг");
        Shape artShape = round ? Shape.circle(cx, cy, art * 0.5f)
                : Shape.rect(ax, ay, art, art, Math.max(4f, HudChrome.cellRadius()));
        int ring = MediaDraw.coverAccent(has);
        c.fill(artShape, Theme.WELL);
        float a = artIn.update(dt, has ? 1f : 0f);
        if (a < 0.999f) {
            c.icon(Icons.ALBUM, cx, cy, art * 0.46f, Colors.alpha(Theme.TEXT_DIM, 1f - a));
        }
        if (has && a > 0.002f) {
            float k = 0.95f + 0.05f * Easing.outCubic(a);
            c.pushScale(cx, cy, k);
            c.artwork(artShape, Colors.alpha(0xFFFFFFFF, a));
            c.popTransform();
        }
        if (round) {
            c.circle(cx, cy, 1.8f, Colors.alpha(0xFF000000, 0.55f));
            c.circle(cx, cy, 0.8f, Colors.alpha(ring, 0.85f));
        }
        c.stroke(artShape, 0.7f, Theme.DARK ? 0x26FFFFFF : 0x1A000000);
        if (hover) {
            c.fill(artShape, Colors.alpha(0xFF000000, 0.45f));
            c.icon(shown.playing() ? Icons.PAUSE : Icons.PLAY, cx, cy, 9.5f, 0xFFFFFFFF);
        }
    }

    private void drawTitles(Canvas c, float x, float y) {
        float tx = x + textX;
        float maxW = Math.max(10f, textRight - textX);
        float e = Easing.outCubic(change.get());
        String title = shown.title();
        String artist = shown.artist();
        // without an artist the title alone sits in the middle of the row
        boolean alone = artist.isEmpty() && prevArtist.isEmpty();
        float titleCy = y + rowCy + (alone ? 0f : -5.5f);
        float artistCy = y + rowCy + 6f;
        if (e < 0.999f) {
            c.pushAlpha(1f - e);
            marquee(c, Fonts.TEXT_BOLD, prevTitle, tx, titleCy - 5f * e, TITLE, maxW, Theme.TEXT, 0f);
            marquee(c, Fonts.TEXT, prevArtist, tx, artistCy - 5f * e, ARTIST, maxW, Theme.TEXT_DIM, 0f);
            c.popAlpha();
        }
        c.pushAlpha(e);
        float rise = 5f * (1f - e);
        marquee(c, Fonts.TEXT_BOLD, title, tx, titleCy + rise, TITLE, maxW, Theme.TEXT, marqueeTime);
        marquee(c, Fonts.TEXT, artist, tx, artistCy + rise, ARTIST, maxW, Theme.TEXT_DIM, marqueeTime);
        c.popAlpha();
    }

    /** Text that does not fit scrolls slowly to the left after a pause, then starts over. */
    private static void marquee(Canvas c, SdfFont font, String text, float x, float cy, float size, float maxW, int color, float time) {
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

    /** The right end of the row: level bars while listening, the transport buttons in the open chat. */
    private void drawRight(Canvas c, float x, float y, int accent) {
        float ctl = Easing.inOutCubic(controlsIn.get());
        float cy = y + rowCy;
        if (ctl < 0.999f) {
            c.pushAlpha(1f - ctl);
            levels.draw(c, x + cardW - PAD - MediaDraw.Levels.width(), cy, 12f, Colors.alpha(accent, 0.9f));
            c.popAlpha();
        }
        if (ctl <= 0.001f) {
            return;
        }
        c.pushAlpha(ctl);
        int[] icons = {Icons.PREV, 0, Icons.NEXT};
        for (int i = 0; i < 3; i++) {
            float bx = x + btnX[i];
            float k = buttonPress[i].get();
            float hv = buttonHover[i].get();
            float r = btnR[i];
            if (i == 1) {
                c.circle(bx, cy, r * k, Colors.lerp(Colors.alpha(Theme.TEXT, 0.12f), Colors.alpha(Theme.TEXT, 0.22f), hv));
                float p = playIcon.get();
                float size = 8f * k;
                if (p > 0.01f) {
                    c.icon(Icons.PAUSE, bx, cy, size * (0.7f + 0.3f * p), (1f - p) * 0.6f, Colors.alpha(Theme.TEXT, p));
                }
                if (p < 0.99f) {
                    c.icon(Icons.PLAY, bx + 0.5f, cy, size * (0.7f + 0.3f * (1f - p)), -p * 0.6f, Colors.alpha(Theme.TEXT, 1f - p));
                }
            } else {
                if (hv > 0.01f) {
                    c.circle(bx, cy, r * k, Colors.alpha(Theme.SURFACE_HOVER, hv));
                }
                c.icon(icons[i], bx, cy, 7.2f * k, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv));
            }
        }
        c.popAlpha();
    }

    private void drawBar(Canvas c, float x, float y, int accent) {
        long dur = shown.durationMs();
        long at = positionMs();
        float frac = Easing.clamp01(at / (float) dur);
        float hv = barHover.get();
        float h = BAR + hv * 1.4f;
        float bx = x + barX;
        float by = y + barY + BAR * 0.5f - h * 0.5f;
        c.rect(bx, by, barW, h, h * 0.5f, Theme.DARK ? 0x22FFFFFF : 0x18000000);
        if (frac > 0f) {
            Shape prog = Shape.rect(bx, by, Math.max(h, barW * frac), h, h * 0.5f);
            c.fill(prog, Theme.DARK ? 0xDCE6F2FF : accent);
        }
        float knobR = 1.9f + 1.1f * hv;
        c.circle(bx + barW * frac, by + h * 0.5f, knobR, 0xFFFFFFFF);
        if (times.enabled()) {
            float cy = y + barY + BAR * 0.5f;
            c.textRight(Fonts.TEXT, clock(at), bx - 6f, cy, TIME, Theme.TEXT_DIM);
            c.text(Fonts.TEXT, clock(dur), bx + barW + 6f, cy, TIME, Theme.TEXT_DIM);
        }
    }

    static String clock(long ms) {
        long s = Math.max(0L, ms) / 1000L;
        if (s >= 3600L) {
            return String.format(Locale.ROOT, "%d:%02d:%02d", s / 3600L, s / 60L % 60L, s % 60L);
        }
        return String.format(Locale.ROOT, "%d:%02d", s / 60L, s % 60L);
    }

    // ------------------------------------------------------------------ lyrics

    /**
     * The lyric window: lines stacked, the current one on top; when a line ends the stack slides up
     * and the old line fades out over the top edge. Breaks open as three dots while they last.
     */
    private void drawLyrics(Canvas c, float ox, float oy, float paneH) {
        if (lyricStyle.is(STYLE_INLINE)) {
            int faint = Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, 0.42f);
            inlineStream.draw(c, lyrics, ox, oy + paneH * 0.5f - 1.0f, paneW, laidSize, dt,
                    lyricTime(), positionMs(), shown.durationMs(), byWord(),
                    Theme.TEXT, faint, MediaDraw.coverAccent(hasArt()), true);
            return;
        }
        float s = laidSize;
        float rowH = s * 1.3f;
        float lineGap = s * 0.42f;
        List<Lyrics.Line> lines = lyrics.lines();
        if (lineTop.length != lines.size() || layouts.length != lines.size()) {
            return;
        }
        float introH = introGap() ? rowH : 0f;
        float cursor = introH > 0f ? introH + lineGap : 0f;
        for (int i = 0; i < lines.size(); i++) {
            lineTop[i] = cursor;
            float h = lines.get(i).gap() ? rowH * openness[i] : Math.min(2, layouts[i].rows) * rowH;
            cursor += h + (lines.get(i).gap() ? lineGap * openness[i] : lineGap);
        }
        int cur = currentLine;
        int top0 = cur < 0 ? -1 : Math.max(0, Math.min(cur, windowFirst));
        float target = top0 < 0 ? 0f : lineTop[top0];
        scroll.target(target);
        scroll.update(dt);
        float sc = scroll.get();
        long t = lyricTime();
        boolean byWord = byWord();

        if (introH > 0f) {
            drawGapDots(c, ox, oy + rowH * 0.5f - sc, s, Easing.clamp01(t / (float) Math.max(1L, lines.get(0).start())), edge(rowH * 0.5f - sc, paneH, rowH));
        }
        for (int i = 0; i < lines.size(); i++) {
            Lyrics.Line line = lines.get(i);
            float top = lineTop[i];
            float h = line.gap() ? rowH * openness[i] : Math.min(2, layouts[i].rows) * rowH;
            float local = top - sc;
            if (local + h < -rowH || local > paneH + rowH) {
                continue;
            }
            float edgeA = edge(local + h * 0.5f, paneH, rowH);
            if (edgeA <= 0.01f) {
                continue;
            }
            if (line.gap()) {
                if (openness[i] > 0.02f) {
                    long gapEnd = i + 1 < lines.size() ? lines.get(i + 1).start() : line.end();
                    float p = Easing.clamp01((t - line.start()) / (float) Math.max(1L, gapEnd - line.start()));
                    drawGapDots(c, ox, oy + local + h * 0.5f, s * openness[i], p, edgeA * openness[i]);
                }
                continue;
            }
            float e = emphasis[i];
            boolean active = i == currentLine;
            float rest = i < cur ? 0.35f : 0.5f;
            float alpha = edgeA * (rest + (1f - rest) * e);
            if (lyricHover == i && !active) {
                alpha = Math.max(alpha, edgeA * 0.85f);
            }
            c.pushAlpha(alpha);
            drawLine(c, i, ox, oy + local, rowH, s, active, e, t, byWord);
            c.popAlpha();
        }
    }

    private void drawGapDots(Canvas c, float x, float cy, float s, float p, float alpha) {
        MediaDraw.dots(c, x, cy, s, p, alpha);
    }

    /** Lines fade out over the top and bottom edges of the window instead of being cut off. */
    private static float edge(float centerInPane, float paneH, float rowH) {
        float fade = rowH * 0.9f;
        float top = Easing.clamp01((centerInPane + fade * 0.35f) / fade);
        float bottom = Easing.clamp01((paneH - centerInPane + fade * 0.35f) / fade);
        return top * bottom;
    }

    /** One lyric line, wrapped to at most two rows; while it plays the sung part fills word by word. */
    private void drawLine(Canvas c, int index, float ox, float oy, float rowH, float s, boolean active, float e, long t, boolean byWord) {
        LineLayout layout = layouts[index];
        Lyrics.Line line = lyrics.lines().get(index);
        List<Lyrics.Word> words = line.words();
        int bright = Theme.TEXT;
        int faint = Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, 0.4f);
        int lineColor = Colors.lerp(faint, bright, e);
        boolean sweep = byWord && active && words.size() == layout.x().length;
        SdfFont font = Fonts.TEXT_BOLD;
        for (int k = 0; k < words.size() && k < layout.x().length; k++) {
            if (layout.row()[k] > 1) {
                break;
            }
            String text = words.get(k).text().stripTrailing();
            if (text.isEmpty()) {
                continue;
            }
            if (layout.row()[k] == 1 && layout.rows() > 2 && isLastOnSecondRow(layout, k)) {
                text = font.trim(text + "…", s, paneW - layout.x()[k]);
            }
            float wx = ox + layout.x()[k];
            float cy = oy + layout.row()[k] * rowH + rowH * 0.5f;
            if (!sweep) {
                c.text(font, text, wx, cy, s, active ? bright : lineColor);
                continue;
            }
            Lyrics.Word w = words.get(k);
            float p = MediaDraw.wordProgress(w, t);
            float lift = -0.8f * Easing.outCubic(Easing.clamp01((t - w.start()) / 240f));
            if (p >= 1f) {
                c.text(font, text, wx, cy + lift, s, bright);
            } else if (p <= 0f) {
                c.text(font, text, wx, cy, s, faint);
            } else {
                float ww = font.width(text, s);
                float feather = Math.max(3f, s * 0.6f);
                float sw = wx - feather + (ww + feather * 2f) * p;
                c.beginGradient(sw - feather, cy, sw + feather, cy, faint);
                c.text(font, text, wx, cy + lift, s, bright);
                c.endGradient();
            }
        }
    }

    private static boolean isLastOnSecondRow(LineLayout layout, int k) {
        return k + 1 >= layout.row().length || layout.row()[k + 1] > 1;
    }
}
