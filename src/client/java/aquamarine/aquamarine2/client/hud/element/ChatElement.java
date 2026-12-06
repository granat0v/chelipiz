package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.ModeSetting;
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
import aquamarine.aquamarine2.mixin.client.ChatHudAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/**
 * The chat in the interface font. Messages are wrapped at word boundaries to the block width, slide
 * in from below, fade out after a while and come back when the chat is opened; repeated messages fold
 * into one with a counter. Whole view puts the lines on one panel, split view gives every message its
 * own bubble. Links and other click actions of the lines work as in the vanilla chat.
 * <p>
 * The block keeps a fixed size (the most lines it can show) and fills it from the bottom, so new
 * lines never move the block itself; the part that is actually filled is what other blocks avoid.
 */
public final class ChatElement extends HudElement {
    private static final String BG_ALWAYS = "Всегда";
    private static final String BG_OPEN = "В открытом чате";
    private static final String BG_NONE = "Нет";
    private static final Style STAMP = Style.EMPTY;
    private static final DateTimeFormatter CLOCK = DateTimeFormatter.ofPattern("HH:mm");
    private static final float PAD = 6f;
    private static final float BUBBLE_X = 6f;
    private static final float BUBBLE_Y = 3f;
    private static final float BUBBLE_GAP = 3f;

    private final NumberSetting widthSetting = add(new NumberSetting("Ширина", 300, 160, 460, 10));
    private final NumberSetting textSize = add(new NumberSetting("Размер текста", 8.5, 7, 11, 0.5));
    private final NumberSetting closedLines = add(new NumberSetting("Строк", 10, 3, 20, 1));
    private final NumberSetting openLines = add(new NumberSetting("Строк в открытом чате", 20, 8, 40, 1));
    private final NumberSetting hideAfter = add(new NumberSetting("Скрывать через", 10, 3, 30, 1, " с"));
    private final ModeSetting background = add(new ModeSetting("Фон", BG_OPEN, BG_ALWAYS, BG_OPEN, BG_NONE));
    private final BoolSetting stamps = add(new BoolSetting("Время сообщений", false));
    private final BoolSetting fold = add(new BoolSetting("Сворачивать повторы", true));
    private final BoolSetting slide = add(new BoolSetting("Анимация новых", true));

    /** One clickable or hoverable piece of text, in local units, collected while drawing. */
    public record Hit(float x, float y, float w, float h, Style style) {
    }

    private record Seg(String text, int color, boolean bold, Style style, float x, float w) {
    }

    private record Line(List<Seg> segs, float w) {
    }

    private static final class Entry {
        final ChatHudLine line;
        final String plain;
        final String stamp;
        List<Line> lines = List.of();
        float key = -1f;
        float w;
        final Anim appear = new Anim(0f, 9f);
        final Anim bump = new Anim(0f, 10f);
        int count = 1;
        int lastCount = 1;
        float alpha;

        Entry(ChatHudLine line, String plain, String stamp) {
            this.line = line;
            this.plain = plain;
            this.stamp = stamp;
        }
    }

    private final Map<ChatHudLine, Entry> cache = new IdentityHashMap<>();
    private final Map<Long, Float> advances = new HashMap<>();
    private float advanceKey = -1f;
    private final List<Entry> items = new ArrayList<>();
    private final List<Hit> hits = new ArrayList<>();
    private final Anim open = new Anim(0f, 8f);
    private final Anim bg = new Anim(0f, 8f);
    private final Anim scrollAnim = new Anim(0f, 14f);
    private final Anim split = new Anim(0f, 12f);
    private int scroll;
    private int totalLines;
    private float contentH;
    private boolean focused;
    private boolean primed;

    public ChatElement() {
        super("chat", "Chat", Icons.CHAT, 0f, 1f);
        views(false, VIEW_FULL);
    }

    /** The chat can be dragged around from the open chat; a plain click is left to the messages. */
    @Override
    protected boolean cycleOnClick() {
        return false;
    }

    /** Only the messages take the mouse, the empty room above them stays the world's. */
    @Override
    protected boolean hit(float lx, float ly) {
        return ly >= height - contentH - 8f;
    }

    /** Links keep the pointing hand and the outline away. */
    @Override
    protected boolean overControl(float lx, float ly) {
        Style style = styleAt(screenX(lx), screenY(ly));
        return style != null && style.getClickEvent() != null;
    }

    private float size() {
        return textSize.get().floatValue();
    }

    private float lineH() {
        return Math.round(size() * 1.45f * 2f) / 2f;
    }

    private float textW() {
        return widthSetting.get().floatValue() - PAD * 2f;
    }

    // ------------------------------------------------------------------ data

    @Override
    protected boolean hasContent(HudFrame frame) {
        return frame.editing || !items.isEmpty() && items.stream().anyMatch(e -> e.alpha > 0.01f);
    }

    @Override
    protected void layout(HudFrame frame) {
        MinecraftClient client = frame.client;
        focused = client.currentScreen instanceof ChatScreen;
        open.update(frame.dt, focused ? 1f : 0f);
        if (!focused) {
            scroll = 0;
        }
        split.update(frame.dt, view() == View.SPLIT ? 1f : 0f);
        boolean showBg = background.is(BG_ALWAYS) || background.is(BG_OPEN) && focused;
        bg.update(frame.dt, showBg && view() == View.FULL ? 1f : 0f);

        float key = textW() * 31f + size() + (stamps.enabled() ? 0.5f : 0f);
        if (key != advanceKey) {
            advances.clear();
            advanceKey = key;
        }

        items.clear();
        List<ChatHudLine> messages = List.of();
        boolean hidden = false;
        if (client.inGameHud != null && client.inGameHud.getChatHud() instanceof ChatHudAccessor access) {
            messages = access.aquamarine$messages();
            hidden = access.aquamarine$hidden();
        }
        int ticks = client.inGameHud == null ? 0 : client.inGameHud.getTicks();
        float hide = hideAfter.get().floatValue();
        float o = open.get();
        int budget = Math.max(closedLines.get().intValue(), openLines.get().intValue()) + scroll + 2;
        int lines = 0;
        Entry previous = null;
        for (int i = 0; i < messages.size() && i < 200 && !hidden; i++) {
            ChatHudLine message = messages.get(i);
            float age = (ticks - message.creationTick()) / 20f;
            float closedAlpha = Easing.clamp01(hide - age);
            if (closedAlpha <= 0f && o <= 0.01f) {
                break;
            }
            Entry e = cache.computeIfAbsent(message, m -> create(m, (ticks - m.creationTick()) / 20f));
            if (fold.enabled() && previous != null && previous.plain.equals(e.plain)) {
                previous.count++;
                continue;
            }
            if (e.key != key) {
                wrap(e, key);
            }
            e.count = 1;
            e.alpha = Math.max(closedAlpha, o);
            items.add(e);
            previous = e;
            lines += e.lines.size();
            if (lines > budget) {
                break;
            }
        }
        if (!primed) {
            // messages that were there before the block first showed do not slide in
            primed = true;
            for (Entry e : items) {
                e.appear.snap(1f);
            }
        }
        totalLines = 0;
        for (Entry e : items) {
            e.appear.update(frame.dt, 1f);
            if (!slide.enabled()) {
                e.appear.snap(1f);
            }
            if (e.count != e.lastCount) {
                e.bump.snap(1f);
                e.lastCount = e.count;
            }
            e.bump.update(frame.dt, 0f);
            totalLines += e.lines.size();
        }
        int maxScroll = Math.max(0, totalLines - openLines.get().intValue());
        scroll = Math.max(0, Math.min(scroll, maxScroll));
        scrollAnim.update(frame.dt, scroll);
        if (cache.size() > 400) {
            cache.keySet().retainAll(new java.util.HashSet<>(messages));
        }

        width = widthSetting.get().floatValue();
        int capacity = Math.max(closedLines.get().intValue(), openLines.get().intValue());
        height = PAD * 2f + capacity * lineH();
    }

    private Entry create(ChatHudLine message, float ago) {
        StringBuilder plain = new StringBuilder();
        message.content().asOrderedText().accept((index, style, cp) -> {
            plain.appendCodePoint(cp);
            return true;
        });
        String stamp = LocalTime.now().minusSeconds((long) Math.max(0f, ago)).format(CLOCK);
        return new Entry(message, plain.toString(), stamp);
    }

    private float advance(int cp, boolean bold) {
        long k = ((long) cp << 1) | (bold ? 1L : 0L);
        Float cached = advances.get(k);
        if (cached != null) {
            return cached;
        }
        float w = (bold ? Fonts.TEXT_BOLD : Fonts.TEXT).width(new String(Character.toChars(cp)), size());
        advances.put(k, w);
        return w;
    }

    /** Greedy word wrap of the message (with its time stamp) into lines of colored segments. */
    private void wrap(Entry e, float key) {
        List<Integer> cps = new ArrayList<>();
        List<Style> styles = new ArrayList<>();
        if (stamps.enabled()) {
            for (char ch : (e.stamp + " ").toCharArray()) {
                cps.add((int) ch);
                styles.add(STAMP);
            }
        }
        e.line.content().asOrderedText().accept((index, style, cp) -> {
            cps.add(cp);
            styles.add(style);
            return true;
        });
        int n = cps.size();
        float[] adv = new float[n];
        for (int i = 0; i < n; i++) {
            adv[i] = advance(cps.get(i), styles.get(i).isBold());
        }
        float max = textW() - (fold.enabled() ? 0f : 0f);
        List<Line> lines = new ArrayList<>();
        int start = 0;
        float x = 0f;
        int lastBreak = -1;
        for (int i = 0; i < n; i++) {
            int cp = cps.get(i);
            if (cp == '\n') {
                lines.add(line(cps, styles, adv, start, i));
                start = i + 1;
                x = 0f;
                lastBreak = -1;
                continue;
            }
            if (x + adv[i] > max && i > start) {
                int end = lastBreak > start ? lastBreak : i;
                lines.add(line(cps, styles, adv, start, end));
                start = end;
                while (start < i && cps.get(start) == ' ') {
                    start++;
                }
                x = 0f;
                for (int j = start; j < i; j++) {
                    x += adv[j];
                }
                lastBreak = -1;
            }
            x += adv[i];
            if (cp == ' ') {
                lastBreak = i + 1;
            }
        }
        if (start < n || lines.isEmpty()) {
            lines.add(line(cps, styles, adv, start, n));
        }
        e.lines = lines;
        float w = 0f;
        for (Line l : lines) {
            w = Math.max(w, l.w);
        }
        e.w = w;
        e.key = key;
    }

    private Line line(List<Integer> cps, List<Style> styles, float[] adv, int start, int end) {
        while (end > start && cps.get(end - 1) == ' ') {
            end--;
        }
        List<Seg> segs = new ArrayList<>();
        float x = 0f;
        int i = start;
        while (i < end) {
            Style style = styles.get(i);
            StringBuilder text = new StringBuilder();
            float w = 0f;
            int j = i;
            while (j < end && same(styles.get(j), style)) {
                text.appendCodePoint(cps.get(j));
                w += adv[j];
                j++;
            }
            boolean active = style.getClickEvent() != null || style.getHoverEvent() != null || style.getInsertion() != null;
            int color = style == STAMP ? 1 : colorOf(style);
            segs.add(new Seg(text.toString(), color, style.isBold(), active ? style : null, x, w));
            x += w;
            i = j;
        }
        return new Line(segs, x);
    }

    private static boolean same(Style a, Style b) {
        return a == b || a != STAMP && b != STAMP && a.equals(b);
    }

    private static int colorOf(Style style) {
        TextColor color = style.getColor();
        return color == null ? 0 : 0xFF000000 | color.getRgb();
    }

    // ------------------------------------------------------------------ input

    /** Scrolls the open chat by whole lines (Shift: by pages); the wheel works anywhere outside other blocks. */
    public boolean scroll(float sx, float sy, double amount) {
        if (!focused || amount == 0) {
            return false;
        }
        scroll += amount > 0 ? 1 : -1;
        if (MinecraftClient.getInstance().isShiftPressed()) {
            scroll += amount > 0 ? 6 : -6;
        }
        return true;
    }

    public boolean contains(float sx, float sy) {
        float lx = localX(sx);
        float ly = localY(sy);
        return lx >= 0f && lx <= width && ly >= height - contentH - 2f && ly <= height;
    }

    /** Style of the clickable or hoverable text under a screen point, or null. */
    public Style styleAt(float sx, float sy) {
        float lx = localX(sx);
        float ly = localY(sy);
        for (Hit hit : hits) {
            if (lx >= hit.x && lx <= hit.x + hit.w && ly >= hit.y && ly <= hit.y + hit.h) {
                return hit.style;
            }
        }
        return null;
    }

    /** The filled part of the block on screen {x, y, w, h}, for blocks that move out of its way. */
    public float[] filledBounds() {
        float k = scale();
        float top = height - contentH;
        float w = view() == View.SPLIT ? splitWidth() : width;
        return new float[]{screenX(0f), screenY(top), w * k, contentH * k};
    }

    private float splitWidth() {
        float w = 0f;
        for (Entry e : items) {
            w = Math.max(w, e.w + BUBBLE_X * 2f + (e.count > 1 ? 22f : 0f));
        }
        return Math.min(width, w);
    }

    // ------------------------------------------------------------------ drawing

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        hits.clear();
        float lh = lineH();
        float sp = split.get();
        float size = size();
        int visible = (int) Math.round(closedLines.get() + (openLines.get() - closedLines.get()) * open.get());
        float limit = visible * lh;

        // measure the filled height first: entries from the bottom up to the line limit
        float scrolled = scrollAnim.get() * lh;
        float filled = 0f;
        for (Entry e : items) {
            float h = e.lines.size() * lh + sp * (BUBBLE_Y * 2f + BUBBLE_GAP);
            filled += h * Easing.outCubic(e.appear.get());
            if (filled - scrolled >= limit) {
                break;
            }
        }
        float shown = Math.min(limit, Math.max(0f, filled - scrolled));
        contentH = shown <= 0.5f ? 0f : shown + PAD * 2f * (1f - sp);

        float bottom = y + height;
        if (contentH > 0f && bg.get() > 0.01f) {
            c.pushAlpha(bg.get());
            frame.panel(c, Shape.rect(x, bottom - contentH, width, contentH, 9f));
            c.popAlpha();
        }
        if (frame.editing && items.isEmpty()) {
            c.text(Fonts.TEXT, "Здесь будут сообщения чата", x + PAD, bottom - PAD - lh * 0.5f, size, Theme.TEXT_FAINT);
            return;
        }
        if (contentH <= 0f) {
            return;
        }

        float clipTop = bottom - contentH;
        c.pushClip(x - 2f, clipTop, width + 4f, contentH + 2f);
        float cursor = bottom - PAD * (1f - sp) + scrolled;
        for (Entry e : items) {
            float ap = Easing.outCubic(e.appear.get());
            float bubble = sp * BUBBLE_Y;
            float h = e.lines.size() * lh + bubble * 2f;
            float top = cursor - h * ap;
            if (cursor < clipTop) {
                break;
            }
            float alpha = e.alpha * Easing.clamp01(ap * 1.5f);
            if (alpha > 0.01f && top < bottom) {
                c.pushAlpha(alpha);
                float slideX = (1f - ap) * -8f;
                float bx = x + slideX;
                float badge = e.count > 1 ? 22f : 0f;
                if (sp > 0.01f) {
                    float bw = Math.min(width, e.w + BUBBLE_X * 2f + badge);
                    Shape card = Shape.rect(bx, cursor - h, bw, h, 7f);
                    c.pushAlpha(Easing.clamp01(sp * 1.6f));
                    c.shadow(card, 12f, Colors.alpha(Theme.SHADOW, 0.5f), true);
                    frame.surface(c, card);
                    c.stroke(card, 1f, Theme.HAIRLINE);
                    c.popAlpha();
                }
                float tx = bx + PAD * (1f - sp) + BUBBLE_X * sp;
                for (int li = 0; li < e.lines.size(); li++) {
                    Line line = e.lines.get(li);
                    float cy = cursor - h + bubble + li * lh + lh * 0.5f;
                    for (Seg seg : line.segs) {
                        int color = seg.color == 1 ? Theme.TEXT_FAINT : seg.color == 0 || (seg.color & 0xFFFFFF) == 0xFFFFFF
                                ? Theme.TEXT : seg.color;
                        SdfFont font = seg.bold ? Fonts.TEXT_BOLD : Fonts.TEXT;
                        c.text(font, seg.text, tx + seg.x, cy, size, color);
                        if (seg.style != null) {
                            if (seg.style.getClickEvent() != null) {
                                c.rect(tx + seg.x, cy + size * 0.55f, seg.w, 0.75f, 0f, Colors.alpha(color, 0.5f));
                            }
                            hits.add(new Hit(tx + seg.x - x, cy - lh * 0.5f - y, seg.w, lh, seg.style));
                        }
                    }
                    if (li == e.lines.size() - 1 && e.count > 1) {
                        float k = 1f + 0.25f * e.bump.get();
                        float pw = 18f * k;
                        float ph = lh * 0.8f * k;
                        float px = tx + line.w + 4f;
                        c.rect(px, cy - ph * 0.5f, pw, ph, ph * 0.5f, Colors.alpha(Theme.accent, 0.2f));
                        c.textCentered(Fonts.TEXT_BOLD, "\u00d7" + e.count, px + pw * 0.5f, cy, size * 0.85f, Theme.accent);
                    }
                }
                c.popAlpha();
            }
            cursor -= (h + sp * BUBBLE_GAP) * ap;
        }
        c.popClip();
    }
}
