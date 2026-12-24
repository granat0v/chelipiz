package zombie.client.hud.element;

import zombie.client.hud.HudChrome;
import zombie.client.hud.HudElement;
import zombie.client.hud.HudFrame;
import zombie.client.hud.HudManager;
import zombie.client.media.MediaArtwork;
import zombie.client.media.MediaSession;
import zombie.client.media.MediaState;
import zombie.client.media.lyrics.Lyrics;
import zombie.client.media.lyrics.LyricsService;
import zombie.client.module.setting.BoolSetting;
import zombie.client.module.setting.ModeSetting;
import zombie.client.module.setting.NumberSetting;
import zombie.client.render.Canvas;
import zombie.client.render.font.Icons;
import zombie.client.ui.Colors;
import zombie.client.ui.Theme;
import zombie.client.ui.anim.Anim;
import zombie.client.ui.anim.Easing;

/**
 * Standalone draggable lyrics strip that works independently of the media card (even when the card is
 * hidden or docked in the island). Supports both continuous smooth inline scrolling ("В строчку")
 * advancing steadily through the whole song and classic single-line view ("По строкам").
 */
public final class LyricsElement extends HudElement {
    public static final String MODE_INLINE = "В строчку";
    public static final String MODE_LINE = "По строкам";
    private static final String BY_WORD = "По словам";

    private static final float PAD_X = 10f;
    private static final float PAD_Y = 5.5f;

    private final ModeSetting lyricMode = add(new ModeSetting("Режим", MODE_INLINE, MODE_INLINE, MODE_LINE)
            .describe("В строчку — плавная непрерывная лента по всей песне; По строкам — текущая строка"));
    private final NumberSetting boxWidth = add(new NumberSetting("Ширина", 260, 120, 520, 10, " px"));
    private final NumberSetting fontSize = add(new NumberSetting("Размер шрифта", 9.5, 7, 16, 0.5));
    private final ModeSetting highlight = add(new ModeSetting("Подсветка", BY_WORD, BY_WORD, "По строкам"));
    private final BoolSetting plainLyrics = add(new BoolSetting("Текст без тайминга", true));
    private final BoolSetting background = add(new BoolSetting("Фон", true));
    private final BoolSetting useCoverAccent = add(new BoolSetting("Цвет обложки", true));
    private final BoolSetting showMarker = add(new BoolSetting("Индикатор позиции", true))
            .visibleWhen(() -> lyricMode.is(MODE_INLINE));
    private final NumberSetting offset = add(new NumberSetting("Сдвиг текста", 0, -2000, 2000, 50, " мс"));

    private final MediaDraw.Stream stream = new MediaDraw.Stream();
    private final Anim lineFade = new Anim(1f, 9f);

    private MediaState shown = MediaState.NONE;
    private Lyrics lyrics;
    private Lyrics prevLyrics;
    private int shownLine = -1;
    private int prevLine = -1;
    private String trackKey = "";
    private long position;
    private boolean live;
    private boolean sample;
    private float dt;

    public LyricsElement() {
        super("lyrics", "Lyrics", Icons.MUSIC, 0.5f, 0.80f);
        setVisible(false);
        plainLyrics.describe("Показывать полный текст, если синхронный не найден");
    }

    /** Used by MediaPlayerElement when configuring LyricsService so lyrics fetch even with Media card off. */
    public boolean wantsLyrics() {
        return visible() && HudManager.isActive();
    }

    public boolean wantsPlainLyrics() {
        return plainLyrics.enabled();
    }

    private long lyricTime() {
        return position + offset.get().longValue();
    }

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

    private void updateTrack(HudFrame frame) {
        if (visible() && HudManager.isActive()) {
            MediaSession.want();
        }
        boolean mediaWants = HudManager.MEDIA.lyricsEnabled()
                && (HudManager.MEDIA.visible() || (HudManager.MEDIA.inIslandMode() && HudManager.ISLAND.visible()));
        boolean mediaPlain = HudManager.MEDIA.plainLyricsEnabled();
        LyricsService.configure(visible() || mediaWants, (visible() && plainLyrics.enabled()) || (mediaWants && mediaPlain));

        MediaState now = MediaSession.state();
        live = now.present();
        sample = false;
        if (live) {
            shown = now;
            position = now.positionNow();
        } else if (frame.editing) {
            long t = System.currentTimeMillis() % 19000L;
            shown = new MediaState("", "Название трека", "Исполнитель", "Альбом", 19000L, t, System.nanoTime(), true, 1.0);
            position = t;
            sample = true;
        } else {
            shown = MediaState.NONE;
            position = 0L;
        }

        String key = shown.trackKey();
        if (!key.equals(trackKey)) {
            trackKey = key;
            stream.reset();
            prevLyrics = null;
            shownLine = -1;
            prevLine = -1;
            lineFade.snap(1f);
        }

        if (sample) {
            lyrics = MediaPlayerElement.SAMPLE_LYRICS;
        } else if (live) {
            LyricsService.Result r = LyricsService.current(shown);
            Lyrics next = r.status() == LyricsService.Status.FOUND ? r.lyrics() : null;
            lyrics = next != null && (next.synced() || plainLyrics.enabled()) ? next : null;
        } else {
            lyrics = null;
        }

        int line = activeLine(lyrics);
        if (line != shownLine || lyrics != prevLyrics) {
            prevLine = lyrics == prevLyrics ? shownLine : -1;
            shownLine = line;
            prevLyrics = lyrics;
            lineFade.snap(0f);
        }
        lineFade.update(dt, 1f);
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        if (frame.editing) {
            return true;
        }
        return live && lyrics != null && !lyrics.empty();
    }

    @Override
    protected void layout(HudFrame frame) {
        dt = frame.dt;
        updateTrack(frame);
        float s = fontSize.get().floatValue();
        width = boxWidth.get().floatValue();
        height = Math.max(s * 1.9f + PAD_Y * 2f, 22f);
    }

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        if (lyrics == null || lyrics.empty()) {
            return;
        }
        float s = fontSize.get().floatValue();
        float innerX = x + PAD_X;
        float innerW = Math.max(24f, width - PAD_X * 2f);
        float cy = y + height * 0.5f;
        boolean hasArt = !sample && MediaArtwork.has(trackKey);
        int accent = useCoverAccent.enabled() ? MediaDraw.coverAccent(hasArt) : Theme.accent;
        int bright = Theme.TEXT;
        int faint = Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, 0.42f);
        boolean byWord = highlight.is(BY_WORD) && lyrics.synced();
        long t = lyricTime();

        if (background.enabled()) {
            HudChrome.frame(c, x, y, width, height, 0, false);
        }

        if (lyricMode.is(MODE_INLINE)) {
            stream.draw(c, lyrics, innerX, cy - (showMarker.enabled() ? 1.2f : 0f), innerW, s, dt,
                    t, position, shown.durationMs(), byWord, bright, faint, accent, showMarker.enabled());
            return;
        }

        // Single-line mode with soft vertical transition between lyric lines
        float e = Easing.outCubic(lineFade.get());
        if (e < 0.999f && prevLine >= 0 && prevLine < lyrics.lines().size()) {
            Lyrics.Line oldLine = lyrics.lines().get(prevLine);
            c.pushAlpha(1f - e);
            drawSingleLine(c, oldLine, innerX, cy - 3.5f * e, innerW, s, t, byWord, bright, faint);
            c.popAlpha();
        }
        if (shownLine >= 0 && shownLine < lyrics.lines().size()) {
            Lyrics.Line cur = lyrics.lines().get(shownLine);
            c.pushAlpha(e);
            drawSingleLine(c, cur, innerX, cy + 3.5f * (1f - e), innerW, s, t, byWord, bright, faint);
            c.popAlpha();
        }
    }

    private void drawSingleLine(Canvas c, Lyrics.Line line, float x, float cy, float maxW, float size,
                                long t, boolean byWord, int bright, int faint) {
        if (line.gap()) {
            float p = line.end() > line.start()
                    ? Easing.clamp01((t - line.start()) / (float) (line.end() - line.start()))
                    : 0.5f;
            MediaDraw.dots(c, x + maxW * 0.5f - size * 1.1f, cy, size, p, 1f);
            return;
        }
        float lw = MediaDraw.rowWidth(line, size);
        float ox = lw < maxW ? x + (maxW - lw) * 0.5f : x;
        MediaDraw.row(c, line, ox, cy, size, maxW, t, byWord, bright, faint);
    }
}
