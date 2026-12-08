package aquamarine.aquamarine2.client.hud.element;

import aquamarine.aquamarine2.client.hud.HudElement;
import aquamarine.aquamarine2.client.hud.HudFrame;
import aquamarine.aquamarine2.client.hud.HudManager;
import aquamarine.aquamarine2.client.hud.Readouts;
import aquamarine.aquamarine2.client.media.MediaSession;
import aquamarine.aquamarine2.client.media.MediaState;
import aquamarine.aquamarine2.client.media.lyrics.Lyrics;
import aquamarine.aquamarine2.client.module.Category;
import aquamarine.aquamarine2.client.module.Module;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.module.setting.MultiSetting;
import aquamarine.aquamarine2.client.module.setting.NumberSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Odometer;
import aquamarine.aquamarine2.client.ui.Switch;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import aquamarine.aquamarine2.client.ui.anim.Spring;
import aquamarine.aquamarine2.mixin.client.BossBarHudAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.BossBar;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Pill at the top of the screen made of cards: the logo with the wordmark and live readouts (FPS,
 * ping, the clock...), in a slim first row and an optional second row that hangs under it on rounded
 * fillets. In the open chat a card can be pressed and held, then dragged to another place in its row,
 * into the other row, or out of the island to remove it.
 * <p>
 * Module toggles, warnings, the combat target (when the target block lives here) and boss bars take
 * the first row over for a while; the pill resizes on a spring and the contents cross-fade. With the
 * player in island mode the playing track takes it over too: the cover, the line being sung (or the
 * title) and level bars, with a hairline of progress along the bottom; a click on the cover in the
 * open chat pauses.
 */
public final class IslandElement extends HudElement implements HudManager.Ticking {
    private static final String LOGO_CARD = "Логотип";
    private static final List<String> CARDS;
    static {
        List<String> cards = new ArrayList<>();
        cards.add(LOGO_CARD);
        cards.addAll(Readouts.OPTIONS);
        CARDS = List.copyOf(cards);
    }

    private static final String WORDMARK = "Aquamarine";
    private static final float LOGO_SIZE = 14f;
    private static final float WORDMARK_SIZE = 9.5f;
    private static final float LOGO_GAP = 6f;
    private static final float IDLE_H = 26f;
    private static final float ROW_H = 21f;
    private static final float SIDE_PAD = 13f;
    private static final float ROW_PAD = 11f;
    private static final float DIVIDER = 7f;
    private static final float FILLET = 8f;
    private static final float FILLET_ROOM = FILLET * 2f + 14f;
    private static final float SPLIT_GAP = 5f;
    /** Split view: room around a card inside its own pill, and the gap between card pills. */
    private static final float CARD_PAD = 9f;
    private static final float CARD_GAP = 5f;
    /** Media transport in the open chat: radii of the previous, play and next buttons. */
    private static final float[] MEDIA_BTN = {7.5f, 9.5f, 7.5f};
    private static final float MEDIA_BTN_GAP = 3f;
    private static final float TOGGLE_TIME = 2.2f;
    private static final float WARNING_TIME = 3.4f;
    private static final float HOLD_SCALE = 1.06f;
    private static final int CRIMSON = 0xFFE5486A;

    private enum Kind { IDLE, TOGGLE, WARNING, EVENT, TARGET, MEDIA, BOSS }
    private static final float EVENT_TIME = 2.8f;

    private static final float MEDIA_H = 32f;
    private static final float MEDIA_ART = 22f;
    private static final float MEDIA_INSET = 5f;
    private static final float MEDIA_TEXT_MIN = 84f;
    private static final float MEDIA_TEXT_MAX = 188f;

    /** A card placed in a row this frame, local units. */
    private record Slot(String key, int row, float x, float w) {
    }

    private final Spring w = new Spring(Float.NaN, 320f, 25f);
    private final Spring h = new Spring(Float.NaN, 320f, 25f);
    private final Anim switchKnob = new Anim(0f, 12f);
    private final Anim healthBar = new Anim(1f, 12f);
    private final Anim healthTrail = new Anim(1f, 2.6f);
    private final Anim bossBar = new Anim(1f, 5f);
    private final Anim bossTrail = new Anim(1f, 1.6f);
    private final Odometer health = new Odometer();
    private final Readouts readouts = new Readouts();
    private final Anim rowW = new Anim(-1f, 12f);
    private final Anim rowPresence = new Anim(0f, 9f);
    private final Anim split = new Anim(0f, 12f);
    private final Anim lean = new Anim(0.5f, 10f);
    private final Anim dragLift = new Anim(0f, 14f);
    private final Map<String, Anim> cardX = new HashMap<>();
    private final Anim mediaArt = new Anim(0f, 7f);
    private final Anim mediaLine = new Anim(1f, 8f);
    /** Transport buttons instead of the level bars while the chat is open. */
    private final Anim mediaCtl = new Anim(0f, 10f);
    private final Anim[] mediaHover = {new Anim(0f, 16f), new Anim(0f, 16f), new Anim(0f, 16f)};
    private final Anim mediaBarHover = new Anim(0f, 16f);
    private boolean mediaChat;
    private boolean mediaSeeking;
    private float mediaSeekFrac;
    /** Split view: 1 while every card of the top row is its own pill (idle), 0 while the pill shows something else. */
    private final Anim cardsApart = new Anim(0f, 11f);
    private final MediaDraw.Levels mediaLevels = new MediaDraw.Levels();
    private int mediaShownLine = -1;
    private int mediaPrevLine = -1;
    private String mediaTrack = "";
    private Lyrics mediaLyrics;

    private final MultiSetting top = add(new MultiSetting("Верхняя строка", CARDS, LOGO_CARD, "FPS", "Часы"));
    private final MultiSetting bottom = add(new MultiSetting("Нижняя строка", CARDS));
    private final BoolSetting wordmark = add(new BoolSetting("Надпись Aquamarine", true));
    private final BoolSetting bosses = add(new BoolSetting("Боссбары в острове", true));
    private final NumberSetting flow = add(new NumberSetting("Скорость перелива", 1, 0, 3, 0.25, "x"));
    private final MultiSetting selection = new MultiSetting("", Readouts.OPTIONS);

    private final Map<String, Readouts.Item> items = new HashMap<>();
    private final List<String> row1 = new ArrayList<>();
    private final List<String> row2 = new ArrayList<>();
    private final List<Slot> slots = new ArrayList<>();
    private float row1W;
    private float row2W;
    private float pillW;

    private float time;
    private float phase;
    private Kind kind = Kind.IDLE;
    private Kind previous;
    private float switchTime = 1f;

    private Module toggleModule;
    private boolean toggleOn;
    private float toggleUntil = -1f;

    private int warnIcon = Icons.WARNING;
    private String warnTitle = "";
    private String warnDetail = "";
    private float warnUntil = -1f;

    private int eventIcon = Icons.BELL;
    private String eventTitle = "";
    private String eventDetail = "";
    private int eventColor;
    private float eventStart = -10f;
    private float eventUntil = -1f;

    private LivingEntity target;
    private String targetName = "";
    private float targetUntil = -1f;

    private String bossName = "";
    private int bossColor;
    private int bossExtra;
    private Object bossId;

    // card dragging (open chat only)
    private String dragKey;
    private float dragX;
    private float dragY;
    private float grabDX;
    private float grabDY;
    private int dropRow = -1;
    private int dropIndex;

    public IslandElement() {
        super("island", "Island", Icons.SPARKLES, 0.5f, 0f);
        views(false, VIEW_FULL);
    }

    @Override
    public void tick(MinecraftClient client) {
        readouts.tick(client);
    }

    /** Whether the island draws the boss bars, so the vanilla ones stay hidden. */
    public boolean showsBossBars() {
        return bosses.enabled();
    }

    // ------------------------------------------------------------------ events

    public void showToggle(Module module, boolean on) {
        if (toggleModule != module || time > toggleUntil) {
            switchKnob.snap(on ? 0f : 1f);
        }
        toggleModule = module;
        toggleOn = on;
        toggleUntil = time + TOGGLE_TIME;
    }

    public void showWarning(int icon, String title, String detail) {
        // warnings are re-posted every tick while they hold: only a new one makes a sound
        boolean fresh = time >= warnUntil || !title.equals(warnTitle);
        warnIcon = icon;
        warnTitle = title;
        warnDetail = detail;
        warnUntil = time + WARNING_TIME;
        if (fresh) {
            aquamarine.aquamarine2.client.module.impl.Sounds.notification();
        }
    }

    /** A short event (a friend joined, the target popped a totem): coloured icon with a ping ring. */
    public void showEvent(int icon, String title, String detail, int color) {
        boolean same = time < eventUntil && title.equals(eventTitle);
        eventIcon = icon;
        eventTitle = title;
        eventDetail = detail;
        eventColor = color;
        if (!same) {
            eventStart = time;
        }
        eventUntil = time + EVENT_TIME;
        if (!same) {
            aquamarine.aquamarine2.client.module.impl.Sounds.notification();
        }
    }

    public void showTarget(LivingEntity entity) {
        if (entity != target) {
            target = entity;
            targetName = entity.getName().getString();
            float ratio = ratio(entity);
            healthBar.snap(ratio);
            healthTrail.snap(ratio);
        }
        targetUntil = time + HudManager.TARGET.holdSeconds();
    }

    private static float ratio(LivingEntity entity) {
        return Easing.clamp01(entity.getHealth() / Math.max(1f, entity.getMaxHealth()));
    }

    // ------------------------------------------------------------------ boss bars

    private ClientBossBar firstBoss(MinecraftClient client) {
        if (!bosses.enabled() || client.inGameHud == null) {
            bossExtra = 0;
            return null;
        }
        Map<java.util.UUID, ClientBossBar> bars = ((BossBarHudAccessor) client.inGameHud.getBossBarHud()).aquamarine$bossBars();
        if (bars.isEmpty()) {
            bossExtra = 0;
            return null;
        }
        bossExtra = bars.size() - 1;
        return bars.values().iterator().next();
    }

    private static int bossColor(BossBar.Color color) {
        return switch (color) {
            case PINK -> 0xFFF07FB8;
            case BLUE -> 0xFF5AA9F5;
            case RED -> CRIMSON;
            case GREEN -> 0xFF63D98A;
            case YELLOW -> 0xFFF2C94C;
            case PURPLE -> 0xFFA77BF3;
            case WHITE -> 0xFFE8EAED;
        };
    }

    // ------------------------------------------------------------------ layout

    private Kind resolve(boolean boss) {
        if (time < warnUntil) {
            return Kind.WARNING;
        }
        if (time < eventUntil) {
            return Kind.EVENT;
        }
        if (time < toggleUntil && toggleModule != null) {
            return Kind.TOGGLE;
        }
        if (target != null && time < targetUntil && target.isAlive() && !target.isRemoved()) {
            return Kind.TARGET;
        }
        // a playing track wins over boss bars (servers keep some up all the time); a paused one gives way
        if (HudManager.MEDIA.islandActive() && (HudManager.MEDIA.playing() || !boss)) {
            return Kind.MEDIA;
        }
        return boss ? Kind.BOSS : Kind.IDLE;
    }

    @Override
    protected boolean hasContent(HudFrame frame) {
        return true;
    }

    /** -1 left, 0 centered, 1 right: rows lean to the screen side the island is on. */
    private int side(HudFrame frame) {
        float[] b = bounds();
        float cx = b[0] + b[2] * 0.5f;
        return cx < frame.screenW * 0.4f ? -1 : cx > frame.screenW * 0.6f ? 1 : 0;
    }

    private void collectCards(HudFrame frame) {
        Set<String> wanted = new LinkedHashSet<>();
        for (String option : top.get()) {
            if (!option.equals(LOGO_CARD)) {
                wanted.add(option);
            }
        }
        for (String option : bottom.get()) {
            if (!option.equals(LOGO_CARD)) {
                wanted.add(option);
            }
        }
        selection.set(wanted);
        List<Readouts.Item> list = readouts.collect(frame, selection);
        readouts.update(list, frame.dt);
        items.clear();
        for (Readouts.Item item : list) {
            items.put(item.key(), item);
        }
        row1.clear();
        row2.clear();
        for (String option : top.get()) {
            if (available(option)) {
                row1.add(option);
            }
        }
        for (String option : bottom.get()) {
            if (available(option) && !row1.contains(option)) {
                row2.add(option);
            }
        }
    }

    private boolean available(String option) {
        return option.equals(LOGO_CARD) || items.containsKey(Readouts.keyOf(option));
    }

    private float cardWidth(String option) {
        if (option.equals(LOGO_CARD)) {
            return wordmarkWidth();
        }
        Readouts.Item item = items.get(Readouts.keyOf(option));
        return item == null ? 0f : readouts.itemWidth(item);
    }

    /** Cards of a row as they are laid out now: the dragged card is lifted out, a gap opens where it would land. */
    private List<String> shownRow(int row) {
        List<String> list = new ArrayList<>(row == 0 ? row1 : row2);
        if (dragKey != null) {
            list.remove(dragKey);
        }
        return list;
    }

    private float rowWidth(List<String> cards, boolean gap) {
        float total = 0f;
        int n = 0;
        for (String card : cards) {
            total += cardWidth(card);
            n++;
        }
        if (gap) {
            total += cardWidth(dragKey);
            n++;
        }
        return total + Math.max(0, n - 1) * step();
    }

    /** Distance between neighbouring cards: a divider in one pill, or a gap between pills in the split view. */
    private float step() {
        return view() == View.SPLIT ? CARD_PAD * 2f + CARD_GAP : DIVIDER * 2f + 1f;
    }

    /** Room at the ends of a row of cards. */
    private float rowPad(boolean top) {
        return view() == View.SPLIT ? CARD_PAD : top ? SIDE_PAD : ROW_PAD;
    }

    @Override
    protected void layout(HudFrame frame) {
        float dt = frame.dt;
        time += dt;
        phase += dt * 0.11f * flow.get().floatValue();
        ClientBossBar boss = firstBoss(frame.client);
        if (boss != null) {
            if (boss.getUuid() != bossId) {
                bossId = boss.getUuid();
                bossBar.snap(boss.getPercent());
                bossTrail.snap(boss.getPercent());
            }
            bossName = boss.getName().getString();
            bossColor = bossColor(boss.getColor());
            float p = Easing.clamp01(boss.getPercent());
            bossBar.update(dt, p);
            if (p > bossTrail.get()) {
                bossTrail.snap(p);
            }
            bossTrail.update(dt, p);
        } else {
            bossId = null;
        }
        Kind next = resolve(boss != null);
        if (next != kind) {
            previous = kind;
            kind = next;
            switchTime = 0f;
        }
        switchTime += dt;
        if (target != null && (!target.isAlive() || target.isRemoved()) && kind != Kind.TARGET) {
            target = null;
        }

        collectCards(frame);
        if (dragKey != null && !row1.contains(dragKey) && !row2.contains(dragKey)) {
            dragKey = null;
        }
        dragLift.update(dt, dragKey != null ? 1f : 0f);
        row1W = rowWidth(shownRow(0), dragKey != null && dropRow == 0);
        boolean second = !shownRow(1).isEmpty() || dragKey != null;
        row2W = second ? rowWidth(shownRow(1), dragKey != null && dropRow == 1) : 0f;

        float bar = second ? Math.max(row2W, dragKey != null ? 40f : 0f) + rowPad(false) * 2f : 0f;
        float content = contentWidth(kind);
        boolean apart = view() == View.SPLIT;
        float tw = content;
        float bw = bar;
        if (!apart && bar > 0f) {
            // the narrower of the two rows gets a little room so the fillets between them fit
            if (content >= bar) {
                tw = Math.max(content, bar + FILLET_ROOM);
            } else {
                bw = Math.max(bar, content + FILLET_ROOM);
            }
        }
        if (rowW.get() < 0f) {
            rowW.snap(bw);
        }
        rowW.update(dt, bw > 0f ? bw : rowW.get());
        rowPresence.update(dt, second ? 1f : 0f);
        lean.update(dt, side(frame) * 0.5f + 0.5f);

        float th = contentHeight(kind);
        if (Float.isNaN(w.get())) {
            w.snap(tw);
            h.snap(th);
        }
        w.target(tw);
        h.target(th);
        pillW = Math.max(22f, w.update(dt));
        width = Math.max(pillW, rowPresence.get() > 0.01f ? rowW.get() : 0f);
        float gap = SPLIT_GAP * split.update(dt, apart ? 1f : 0f);
        height = Math.max(16f, h.update(dt)) + (ROW_H + gap) * rowPresence.get();

        cardsApart.update(dt, apart && kind == Kind.IDLE ? 1f : 0f);
        mediaChat = frame.chatOpen && kind == Kind.MEDIA && HudManager.MEDIA.state().present();
        mediaCtl.update(dt, mediaChat ? 1f : 0f);
        if (!mediaChat) {
            mediaSeeking = false;
        }
        updateMedia(dt);
        switchKnob.update(dt, toggleOn ? 1f : 0f);
        if (target != null) {
            float r = ratio(target);
            healthBar.update(dt, r);
            if (r > healthTrail.get()) {
                healthTrail.snap(r);
            }
            healthTrail.update(dt, r);
        }
    }

    private float contentHeight(Kind k) {
        return switch (k) {
            case IDLE -> IDLE_H;
            case BOSS -> 32f;
            case TOGGLE, WARNING, EVENT -> 36f;
            case TARGET -> 40f;
            case MEDIA -> MEDIA_H;
        };
    }

    private float contentWidth(Kind k) {
        return switch (k) {
            case IDLE -> Math.max(row1W, dragKey != null ? 30f : 0f) + rowPad(true) * 2f;
            case TOGGLE -> {
                String name = toggleModule == null ? "" : toggleModule.name();
                float text = Math.max(Fonts.TEXT_BOLD.width(name, 10f), Fonts.TEXT.width("Выключен", 8.5f));
                yield 6f + 24f + 9f + text + 16f + 26f + 13f;
            }
            case WARNING -> {
                float text = Math.max(Fonts.TEXT_BOLD.width(warnTitle, 10f), Fonts.TEXT.width(warnDetail, 8.5f));
                yield 6f + 24f + 9f + text + 18f;
            }
            case EVENT -> {
                float text = Math.max(Fonts.TEXT_BOLD.width(eventTitle, 10f), Fonts.TEXT.width(eventDetail, 8.5f));
                yield 6f + 24f + 9f + text + 18f;
            }
            case TARGET -> {
                float text = Math.max(Fonts.TEXT_BOLD.width(targetName, 10f), 92f);
                yield 6f + 30f + 9f + text + 14f + healthWidth() + 14f;
            }
            case BOSS -> Math.max(130f, Math.min(220f, Fonts.TEXT_BOLD.width(bossName, 9f))) + 36f
                    + (bossExtra > 0 ? Fonts.TEXT_BOLD.width("+" + bossExtra, 8f) + 10f : 0f);
            case MEDIA -> mediaLeft() + mediaTextWidth() + 10f + mediaRightW() + 13f;
        };
    }

    private float healthWidth() {
        return Fonts.TEXT_BOLD.digitAdvance() * 10f / Fonts.TEXT_BOLD.base() * 3f
                + Fonts.TEXT_BOLD.width(".", 10f) + 4f + 9f;
    }

    private float wordmarkWidth() {
        if (!wordmark.enabled()) {
            return LOGO_SIZE;
        }
        return LOGO_SIZE + LOGO_GAP + Fonts.BRAND.width(WORDMARK, WORDMARK_SIZE);
    }

    // ------------------------------------------------------------------ geometry

    private float pillX(float x) {
        return x + (width - pillW) * 0.5f;
    }

    private float barX(float x, float bw) {
        float l = lean.get();
        float px = pillX(x);
        if (bw <= pillW) {
            return px + (pillW - bw) * l;
        }
        return x + (width - bw) * 0.5f;
    }

    private float row2Y() {
        return h.get() + SPLIT_GAP * split.get() * rowPresence.get();
    }

    /** Places the cards of both rows; the gap for a dragged card opens at its drop index. */
    private void placeCards(float x) {
        slots.clear();
        float step = step();
        for (int row = 0; row < 2; row++) {
            List<String> cards = shownRow(row);
            boolean gap = dragKey != null && dropRow == row;
            float total = row == 0 ? row1W : row2W;
            float start;
            if (row == 0) {
                start = pillX(x) + (pillW - total) * 0.5f;
            } else {
                float bw = rowW.get();
                start = barX(x, bw) + (bw - total) * 0.5f;
            }
            float px = start;
            int n = cards.size() + (gap ? 1 : 0);
            int ci = 0;
            for (int i = 0; i < n; i++) {
                if (gap && i == dropIndex) {
                    px += cardWidth(dragKey) + step;
                    continue;
                }
                String card = cards.get(ci++);
                float cw = cardWidth(card);
                Anim ax = cardX.computeIfAbsent(card + row, k -> new Anim(Float.NaN, 16f));
                if (Float.isNaN(ax.get())) {
                    ax.snap(px - x);
                }
                slots.add(new Slot(card, row, px - x, cw));
                px += cw + step;
            }
        }
    }

    // ------------------------------------------------------------------ dragging cards

    private Slot slotAt(float lx, float ly) {
        for (Slot slot : slots) {
            boolean firstRow = slot.row == 0;
            if (firstRow && kind != Kind.IDLE) {
                continue;
            }
            float top = firstRow ? 0f : row2Y();
            float hh = firstRow ? h.get() : ROW_H;
            float sx = cardX.get(slot.key + slot.row).get();
            if (lx >= sx - DIVIDER && lx <= sx + slot.w + DIVIDER && ly >= top && ly <= top + hh) {
                return slot;
            }
        }
        return null;
    }

    @Override
    protected boolean hold(float lx, float ly) {
        Slot slot = slotAt(lx, ly);
        if (slot == null) {
            return false;
        }
        dragKey = slot.key;
        float sx = cardX.get(slot.key + slot.row).get();
        float cy = slot.row == 0 ? h.get() * 0.5f : row2Y() + ROW_H * 0.5f;
        grabDX = lx - sx;
        grabDY = ly - cy;
        dragX = lx;
        dragY = ly;
        dropRow = slot.row;
        dropIndex = (slot.row == 0 ? row1 : row2).indexOf(slot.key);
        return true;
    }

    @Override
    protected void clickDrag(float lx, float ly) {
        if (mediaSeeking) {
            mediaSeekFrac = seekFrac(lx);
            return;
        }
        if (dragKey == null) {
            return;
        }
        dragX = lx;
        dragY = ly;
        updateDrop();
    }

    /** Which row and index the dragged card would land in; -1 when it is pulled out of the island. */
    private void updateDrop() {
        float topH = h.get();
        float r2 = row2Y();
        boolean inside = dragX >= -24f && dragX <= width + 24f && dragY >= -24f && dragY <= r2 + ROW_H + 26f;
        if (!inside) {
            dropRow = -1;
            return;
        }
        int row = dragY < (topH + r2) * 0.5f + 2f ? 0 : 1;
        float cx = dragX - grabDX + cardWidth(dragKey) * 0.5f;
        int index = 0;
        for (Slot slot : slots) {
            if (slot.row == row && cardX.get(slot.key + slot.row).get() + slot.w * 0.5f < cx) {
                index++;
            }
        }
        dropRow = row;
        dropIndex = index;
    }

    @Override
    protected void clickRelease(float lx, float ly) {
        if (mediaSeeking) {
            mediaSeeking = false;
            long dur = HudManager.MEDIA.state().durationMs();
            if (!Float.isNaN(lx) && dur > 0L) {
                MediaSession.seek((long) (seekFrac(lx) * dur));
            }
            return;
        }
        if (dragKey == null) {
            return;
        }
        String key = dragKey;
        if (!Float.isNaN(lx)) {
            List<String> first = new ArrayList<>(top.get());
            List<String> second = new ArrayList<>(bottom.get());
            first.remove(key);
            second.remove(key);
            if (dropRow >= 0) {
                List<String> into = dropRow == 0 ? first : second;
                List<String> shown = dropRow == 0 ? shownRow(0) : shownRow(1);
                // the drop index counts shown cards; map it onto the stored list, which may hold unavailable ones
                int at = into.size();
                if (dropIndex < shown.size()) {
                    at = Math.max(0, into.indexOf(shown.get(dropIndex)));
                }
                into.add(at, key);
                Anim ax = cardX.computeIfAbsent(key + dropRow, k -> new Anim(Float.NaN, 16f));
                ax.snap(dragX - grabDX);
            }
            top.set(new LinkedHashSet<>(first));
            bottom.set(new LinkedHashSet<>(second));
            HudManager.save();
        }
        dragKey = null;
        dropRow = -1;
    }

    @Override
    protected boolean overControl(float lx, float ly) {
        return dragKey != null || mediaSeeking || overMediaArt(lx, ly) || mediaButtonAt(lx, ly) >= 0 || overMediaBar(lx, ly);
    }

    @Override
    protected boolean click(float lx, float ly) {
        int b = mediaButtonAt(lx, ly);
        if (b >= 0) {
            switch (b) {
                case 0 -> MediaSession.previous();
                case 1 -> MediaSession.togglePlay();
                default -> MediaSession.next();
            }
            return true;
        }
        if (overMediaBar(lx, ly)) {
            mediaSeeking = true;
            mediaSeekFrac = seekFrac(lx);
            return true;
        }
        if (overMediaArt(lx, ly)) {
            MediaSession.togglePlay();
            return true;
        }
        return false;
    }

    /** Left edge of the media content in local units. */
    private float mediaContentLeft() {
        return (width - pillW) * 0.5f + (pillW - contentWidth(Kind.MEDIA)) * 0.5f;
    }

    /** Center x of media button {@code i} for content starting at {@code left} with width {@code cw}. */
    private static float mediaButtonX(float left, float cw, int i) {
        float next = left + cw - 13f - MEDIA_BTN[2];
        float play = next - MEDIA_BTN[2] - MEDIA_BTN_GAP - MEDIA_BTN[1];
        float prev = play - MEDIA_BTN[1] - MEDIA_BTN_GAP - MEDIA_BTN[0];
        return i == 0 ? prev : i == 1 ? play : next;
    }

    /** Width of the right end of the media pill: level bars, or the buttons in the open chat. */
    private float mediaRightW() {
        float buttons = MEDIA_BTN[0] * 2f + MEDIA_BTN[1] * 2f + MEDIA_BTN[2] * 2f + MEDIA_BTN_GAP * 2f;
        float levels = MediaDraw.Levels.width();
        return levels + (buttons - levels) * Easing.inOutCubic(mediaCtl.get());
    }

    private int mediaButtonAt(float lx, float ly) {
        if (!mediaChat || mediaCtl.get() < 0.5f || switchTime < 0.2f) {
            return -1;
        }
        float left = mediaContentLeft();
        float cw = contentWidth(Kind.MEDIA);
        float cy = h.get() * 0.5f;
        for (int i = 0; i < 3; i++) {
            float bx = mediaButtonX(left, cw, i);
            float r = MEDIA_BTN[i] + 2f;
            if ((lx - bx) * (lx - bx) + (ly - cy) * (ly - cy) <= r * r) {
                return i;
            }
        }
        return -1;
    }

    /** The progress line along the bottom of the pill, which seeks while the chat is open. */
    private boolean overMediaBar(float lx, float ly) {
        if (!mediaChat || !MediaSession.canSeek() || !HudManager.MEDIA.progressShown()
                || HudManager.MEDIA.state().durationMs() <= 0L) {
            return false;
        }
        float inset = h.get() * 0.5f;
        float left = (width - pillW) * 0.5f + inset;
        float right = (width + pillW) * 0.5f - inset;
        float by = h.get() - 3f;
        return lx >= left - 3f && lx <= right + 3f && ly >= by - 4.5f && ly <= h.get() + 2f;
    }

    private float seekFrac(float lx) {
        float inset = h.get() * 0.5f;
        float left = (width - pillW) * 0.5f + inset;
        float w = Math.max(1f, pillW - inset * 2f);
        return Easing.clamp01((lx - left) / w);
    }

    /** The cover of the track in the pill, which pauses and resumes from the open chat. */
    private boolean overMediaArt(float lx, float ly) {
        if (kind != Kind.MEDIA || switchTime < 0.2f || !HudManager.MEDIA.state().present()) {
            return false;
        }
        float left = (width - pillW) * 0.5f + (pillW - contentWidth(Kind.MEDIA)) * 0.5f;
        float cy = h.get() * 0.5f;
        return lx >= left - 2f && lx <= left + mediaLeft() && ly >= cy - MEDIA_ART * 0.5f - 3f && ly <= cy + MEDIA_ART * 0.5f + 3f;
    }

    // ------------------------------------------------------------------ render

    @Override
    protected void render(Canvas c, HudFrame frame, float x, float y) {
        float mlx = mediaChat ? localX(frame.mouseX) : Float.NaN;
        float mly = mediaChat ? localY(frame.mouseY) : Float.NaN;
        int hb = mediaButtonAt(mlx, mly);
        for (int i = 0; i < 3; i++) {
            mediaHover[i].update(frame.dt, hb == i ? 1f : 0f);
        }
        mediaBarHover.update(frame.dt, mediaSeeking || overMediaBar(mlx, mly) ? 1f : 0f);
        placeCards(x);
        for (Slot slot : slots) {
            cardX.get(slot.key + slot.row).update(frame.dt, slot.x);
        }
        float topH = h.get();
        float r = topH * 0.5f;
        float vis = rowPresence.get();
        float px = pillX(x);
        Shape shape = Shape.rect(px, y, pillW, topH, r);
        float rowH = ROW_H * vis;
        boolean apart = view() == View.SPLIT;
        float gap = SPLIT_GAP * split.get() * vis;
        float bw = rowW.get();
        float bx = barX(x, bw);
        float rr = rowH * 0.5f;
        if (apart) {
            // split view: every card is a pill of its own, in both rows; the top row merges back into
            // one pill while the island shows a track, a toggle or a warning
            drawSplit(c, frame, x, y, shape, topH, gap, vis);
        } else if (vis > 0.01f && bw > 4f) {
            float fillet = FILLET * Math.min(1f, vis * 1.5f);
            if (bw <= pillW) {
                // the second row hangs under the pill and grows out of it with rounded fillets
                float rad = Math.min(ROW_H * 0.5f, rr + r * 0.5f);
                shape = Shape.rect(bx, y + r, bw, topH - r + rowH).radii(0f, 0f, rad, rad)
                        .fillet(px, y, pillW, topH, r, fillet);
            } else {
                // the second row is the wider one: the pill sits on it
                shape = Shape.rect(px, y, pillW, topH + rr).radii(r, r, 0f, 0f)
                        .fillet(bx, y + topH, bw, rowH, rr, fillet);
            }
        }
        if (!apart) {
            frame.panel(c, shape);
        }

        float in = Easing.outCubic(Easing.clamp01((switchTime - 0.06f) * 5f));
        float out = 1f - Easing.clamp01(switchTime * 6f);
        c.pushClip(px, y, pillW, topH);
        if (previous != null && out > 0.001f) {
            c.pushAlpha(out);
            drawContent(c, frame, previous, x, y, -4f * (1f - out));
            c.popAlpha();
        }
        c.pushAlpha(previous == null ? 1f : in);
        drawContent(c, frame, kind, x, y, previous == null ? 0f : 5f * (1f - in));
        c.popAlpha();
        c.popClip();

        if (vis > 0.01f) {
            float rowTop = y + topH + gap;
            c.pushClip(Math.min(bx, px), rowTop, Math.max(bw, pillW), rowH + 1f);
            c.pushAlpha(Easing.clamp01(vis * 1.4f - 0.3f));
            float rowCy = rowTop + ROW_H * 0.5f - 1f * (1f - split.get());
            if (dragKey != null && shownRow(1).isEmpty()) {
                // an empty second row while dragging: a quiet drop zone
                c.dashed(Shape.rect(bx + 4f, rowTop + 3f, bw - 8f, ROW_H - 6f, (ROW_H - 6f) * 0.5f), 1f, 6f, time * 10f,
                        Colors.alpha(Theme.accent, dropRow == 1 ? 0.8f : 0.35f));
            }
            drawCards(c, frame, 1, y, rowCy);
            c.popAlpha();
            c.popClip();
        }

        if (dragKey != null) {
            drawDragged(c, frame, x, y);
        }
    }

    /** Surfaces of the split view: one pill per card, the top row merging into the island pill when busy. */
    private void drawSplit(Canvas c, HudFrame frame, float x, float y, Shape pill, float topH, float gap, float vis) {
        int shadow = Colors.alpha(Theme.SHADOW, 0.6f);
        float t = Easing.inOutCubic(cardsApart.get());
        if (t < 0.99f) {
            c.pushAlpha(1f - t);
            c.shadow(pill, 18f, shadow, true);
            frame.surface(c, pill);
            c.stroke(pill, 1f, Theme.HAIRLINE);
            c.popAlpha();
        }
        float px = pill.x();
        float pw = pill.width();
        for (Slot slot : slots) {
            float sx = x + cardX.get(slot.key + slot.row).get() - CARD_PAD;
            float sw = slot.w + CARD_PAD * 2f;
            Shape card;
            if (slot.row == 0) {
                if (t <= 0.01f) {
                    continue;
                }
                float cx = px + (sx - px) * t;
                float cw = pw + (sw - pw) * t;
                card = Shape.rect(cx, y, cw, topH, topH * 0.5f);
                c.pushAlpha(t);
            } else {
                if (vis <= 0.01f) {
                    continue;
                }
                float rh = ROW_H * vis;
                card = Shape.rect(sx, y + topH + gap, sw, rh, rh * 0.5f);
                c.pushAlpha(Easing.clamp01(vis * 1.5f));
            }
            c.shadow(card, 16f, shadow, true);
            frame.surface(c, card);
            c.stroke(card, 1f, Theme.HAIRLINE);
            c.popAlpha();
        }
    }

    private void drawCards(Canvas c, HudFrame frame, int row, float y, float cy) {
        Slot last = null;
        for (Slot slot : slots) {
            if (slot.row != row) {
                continue;
            }
            float sx = cardX.get(slot.key + slot.row).get();
            if (last != null) {
                float lx = cardX.get(last.key + last.row).get() + last.w;
                float mid = (lx + sx) * 0.5f;
                if (sx - lx < DIVIDER * 4f && view() != View.SPLIT) {
                    c.rect(mid - 0.5f, cy - 4.5f, 1f, 9f, 0.5f, Theme.HAIRLINE);
                }
            }
            drawCard(c, frame, slot.key, sx, cy);
            last = slot;
        }
    }

    private void drawCard(Canvas c, HudFrame frame, String option, float left, float cy) {
        if (option.equals(LOGO_CARD)) {
            float ww = wordmarkWidth();
            // the only gradient of the client: logo and wordmark share one slowly flowing wave
            c.beginGradientLoop(left, cy - 8f, left + Math.max(ww, 60f) * 1.25f, cy + 8f, Theme.ACCENT_2, phase);
            c.icon(Icons.LOGO, left + LOGO_SIZE * 0.5f, cy, LOGO_SIZE, Theme.accent);
            if (wordmark.enabled()) {
                c.text(Fonts.BRAND, WORDMARK, left + LOGO_SIZE + LOGO_GAP, cy + 0.5f, WORDMARK_SIZE, Theme.accent);
            }
            c.endGradient();
            return;
        }
        Readouts.Item item = items.get(Readouts.keyOf(option));
        if (item == null) {
            return;
        }
        readouts.drawIcon(c, item, left + Readouts.ICON * 0.5f, cy);
        readouts.drawValues(c, item, left + Readouts.ICON + Readouts.ICON_GAP, cy, frame.dt);
    }

    /** The card in the hand: a small raised pill under the cursor, faded when it would be removed. */
    private void drawDragged(Canvas c, HudFrame frame, float x, float y) {
        float lift = dragLift.get();
        float cw = cardWidth(dragKey);
        float k = 1f + (HOLD_SCALE - 1f) * lift;
        float left = x + dragX - grabDX;
        float cy = y + dragY - grabDY;
        float pw = cw + 16f;
        float ph = 20f;
        boolean out = dropRow < 0;
        c.pushTransform(left + cw * 0.5f, cy, k);
        c.pushAlpha(out ? 0.55f : 1f);
        Shape pill = Shape.rect(-pw * 0.5f, -ph * 0.5f, pw, ph, ph * 0.5f);
        c.shadow(pill, 14f, Colors.alpha(Theme.SHADOW, 0.8f), false);
        frame.surface(c, pill);
        c.stroke(pill, 1f, out ? Colors.alpha(CRIMSON, 0.7f) : Colors.alpha(Theme.accent, 0.6f));
        drawCard(c, frame, dragKey, -cw * 0.5f, 0f);
        c.popAlpha();
        c.popTransform();
        if (out) {
            c.icon(Icons.CLOSE, left + cw + 14f, cy - 10f, 9f, CRIMSON);
        }
    }

    private void drawContent(Canvas c, HudFrame frame, Kind k, float x, float y, float lift) {
        float cy = y + h.get() * 0.5f + lift;
        float cw = contentWidth(k);
        float left = pillX(x) + (pillW - cw) * 0.5f;
        switch (k) {
            case IDLE -> drawCards(c, frame, 0, y, cy + 0.5f);
            case TOGGLE -> drawToggle(c, left, cy);
            case WARNING -> drawWarning(c, left, cy);
            case EVENT -> drawEvent(c, left, cy);
            case TARGET -> drawTarget(c, frame, left, cy);
            case BOSS -> drawBoss(c, left, cy, cw);
            case MEDIA -> drawMedia(c, left, y, cy, cw);
        }
    }

    private void drawToggle(Canvas c, float left, float cy) {
        if (toggleModule == null) {
            return;
        }
        float k = switchKnob.get();
        float cx = left + 6f + 12f;
        Category category = toggleModule.category();
        c.circle(cx, cy, 12f, Colors.lerp(Theme.CONTROL, Theme.accent, k));
        c.icon(category.icon(), cx, cy, 11f, Colors.lerp(Theme.TEXT_DIM, Theme.ON_ACCENT, k));

        float tx = left + 6f + 24f + 9f;
        c.text(Fonts.TEXT_BOLD, toggleModule.name(), tx, cy - 5.5f, 10f, Theme.TEXT);
        c.text(Fonts.TEXT, toggleOn ? "Включён" : "Выключен", tx, cy + 6.5f, 8.5f, toggleOn ? Theme.accent : Theme.TEXT_DIM);

        float sw = 28f;
        float sh = 14f;
        float sx = left + contentWidth(Kind.TOGGLE) - 13f - sw;
        Switch.draw(c, sx, cy - sh * 0.5f, sw, sh, k, 0f);
    }

    private void drawWarning(Canvas c, float left, float cy) {
        float cx = left + 6f + 12f;
        c.circle(cx, cy, 12f, Colors.alpha(Theme.WARN, 0.18f));
        c.icon(warnIcon, cx, cy, 11f, Theme.WARN);
        float tx = left + 6f + 24f + 9f;
        c.text(Fonts.TEXT_BOLD, warnTitle, tx, cy - 5.5f, 10f, Theme.TEXT);
        c.text(Fonts.TEXT, warnDetail, tx, cy + 6.5f, 8.5f, Theme.TEXT_DIM);
    }

    private void drawEvent(Canvas c, float left, float cy) {
        float cx = left + 6f + 12f;
        float age = time - eventStart;
        // the icon pops in, a ring pings out twice
        float pop = Easing.clamp01(age / 0.35f);
        float scale = 0.6f + 0.4f * (1f - (float) Math.pow(1f - pop, 3)) + 0.08f * (float) Math.sin(Math.min(1f, pop) * Math.PI);
        for (int i = 0; i < 2; i++) {
            float t = (age - i * 0.28f) / 0.9f;
            if (t > 0f && t < 1f) {
                float r = 12f + 9f * Easing.outCubic(t);
                c.stroke(Shape.rect(cx - r, cy - r, r * 2f, r * 2f, r), 1.3f, Colors.alpha(eventColor, (1f - t) * 0.55f));
            }
        }
        c.circle(cx, cy, 12f * scale, Colors.alpha(eventColor, 0.2f));
        c.icon(eventIcon, cx, cy, 11f * scale, eventColor);
        float tx = left + 6f + 24f + 9f;
        float slide = (1f - Easing.outCubic(Easing.clamp01((age - 0.05f) / 0.3f))) * 6f;
        c.text(Fonts.TEXT_BOLD, eventTitle, tx + slide, cy - 5.5f, 10f, Theme.TEXT);
        c.text(Fonts.TEXT, eventDetail, tx + slide * 1.6f, cy + 6.5f, 8.5f, Theme.TEXT_DIM);
    }

    private void drawTarget(Canvas c, HudFrame frame, float left, float cy) {
        float ps = 30f;
        float wx = left + 6f;
        // the portrait (live model or face) is drawn by the game into this well, see drawVanilla
        c.rect(wx, cy - ps * 0.5f, ps, ps, ps * 0.5f, Theme.WELL);

        float tx = left + 6f + 30f + 9f;
        c.text(Fonts.TEXT_BOLD, targetName, tx, cy - 6f, 10f, Theme.TEXT);
        float barW = Math.max(Fonts.TEXT_BOLD.width(targetName, 10f), 92f);
        float barY = cy + 5.5f;
        float ratio = healthBar.get();
        int color = ratio < 0.3f ? Theme.WARN : Theme.accent;
        c.rect(tx, barY, barW, 4f, 2f, Theme.CONTROL);
        c.rect(tx, barY, Math.max(4f, barW * healthTrail.get()), 4f, 2f, Colors.alpha(Theme.TEXT, 0.35f));
        c.rect(tx, barY, Math.max(4f, barW * ratio), 4f, 2f, color);

        float value = target == null ? 0f : target.getHealth();
        String text = String.format(Locale.ROOT, "%.1f", value);
        float right = tx + barW + 14f + healthWidth() - 13f;
        health.draw(c, Fonts.TEXT_BOLD, text, right, cy, 10f, Theme.TEXT, frame.dt);
        c.icon(Icons.HEART, right + 8f, cy, 9.5f, color);
    }

    /** Boss bar: the name and a smooth bar in the boss color with a trail where health was lost; no numbers. */
    private void drawBoss(Canvas c, float left, float cy, float cw) {
        float inner = left + 18f;
        float right = left + cw - 18f;
        float extraW = bossExtra > 0 ? Fonts.TEXT_BOLD.width("+" + bossExtra, 8f) + 10f : 0f;
        float barRight = right - extraW;
        String name = Fonts.TEXT_BOLD.trim(bossName, 9f, barRight - inner);
        c.textCentered(Fonts.TEXT_BOLD, name, (inner + barRight) * 0.5f, cy - 5f, 9f, Theme.TEXT);
        float by = cy + 5f;
        float bw = barRight - inner;
        float bh = 4f;
        c.rect(inner, by - bh * 0.5f, bw, bh, bh * 0.5f, Theme.CONTROL);
        c.rect(inner, by - bh * 0.5f, Math.max(bh, bw * bossTrail.get()), bh, bh * 0.5f, Colors.alpha(bossColor, 0.35f));
        float fill = Math.max(bh, bw * bossBar.get());
        c.shadow(Shape.rect(inner, by - bh * 0.5f, fill, bh, bh * 0.5f), 6f, Colors.alpha(bossColor, 0.45f), false);
        c.rect(inner, by - bh * 0.5f, fill, bh, bh * 0.5f, bossColor);
        if (bossExtra > 0) {
            String more = "+" + bossExtra;
            c.textRight(Fonts.TEXT_BOLD, more, right, cy, 8f, Theme.TEXT_DIM);
        }
    }

    // ------------------------------------------------------------------ media

    /** Width before the text: the inset and the cover. */
    private float mediaLeft() {
        return HudManager.MEDIA.coverShown() ? MEDIA_INSET + MEDIA_ART + 8f : 14f;
    }

    /** Index of the lyric line to show in the pill, or -1 for the title. */
    private int mediaLyricLine() {
        MediaPlayerElement m = HudManager.MEDIA;
        Lyrics l = m.lyrics();
        int i = m.currentLine();
        if (l == null || i < 0 || i >= l.lines().size() || l.lines().get(i).gap()) {
            return -1;
        }
        return i;
    }

    private float mediaTextWidth() {
        MediaPlayerElement m = HudManager.MEDIA;
        MediaState s = m.state();
        int line = mediaLyricLine();
        float first;
        float second;
        if (line >= 0) {
            first = MediaDraw.rowWidth(m.lyrics().lines().get(line), 9.5f);
            second = Fonts.TEXT.width(mediaSubtitle(s), 7.5f);
        } else {
            first = Fonts.TEXT_BOLD.width(s.title(), 9.5f);
            second = Fonts.TEXT.width(mediaArtist(s), 7.5f);
        }
        return Math.max(MEDIA_TEXT_MIN, Math.min(MEDIA_TEXT_MAX, Math.max(first, second)));
    }

    private static String mediaArtist(MediaState s) {
        return s.artist();
    }

    private static String mediaSubtitle(MediaState s) {
        return s.artist().isEmpty() ? s.title() : s.title() + " · " + s.artist();
    }

    private void updateMedia(float dt) {
        MediaPlayerElement m = HudManager.MEDIA;
        MediaState s = m.state();
        mediaLevels.update(dt, s.playing() && kind == Kind.MEDIA);
        if (!s.trackKey().equals(mediaTrack)) {
            mediaTrack = s.trackKey();
            mediaArt.snap(0f);
        }
        mediaArt.update(dt, m.hasArt() ? 1f : 0f);
        int line = mediaLyricLine();
        if (line != mediaShownLine || m.lyrics() != mediaLyrics) {
            mediaPrevLine = m.lyrics() == mediaLyrics ? mediaShownLine : -1;
            mediaShownLine = line;
            mediaLyrics = m.lyrics();
            mediaLine.snap(0f);
        }
        mediaLine.update(dt, 1f);
    }

    private void drawMedia(Canvas c, float left, float y, float cy, float cw) {
        MediaPlayerElement m = HudManager.MEDIA;
        MediaState s = m.state();
        if (!s.present()) {
            return;
        }
        boolean has = m.hasArt();
        int accent = MediaDraw.coverAccent(has);
        if (m.coverShown()) {
            float ax = left + MEDIA_INSET;
            float ay = cy - MEDIA_ART * 0.5f;
            float r = 7f;
            c.rect(ax, ay, MEDIA_ART, MEDIA_ART, r, Theme.WELL);
            float a = mediaArt.get();
            if (a < 0.999f) {
                c.icon(Icons.MUSIC, ax + MEDIA_ART * 0.5f, cy, 10f, Colors.alpha(Theme.TEXT_FAINT, 1f - a));
            }
            if (has && a > 0.002f) {
                c.artwork(Shape.rect(ax, ay, MEDIA_ART, MEDIA_ART, r), Colors.alpha(0xFFFFFFFF, a));
            }
            if (!s.playing()) {
                c.rect(ax, ay, MEDIA_ART, MEDIA_ART, r, Colors.alpha(0xFF000000, 0.35f));
                c.icon(Icons.PLAY, ax + MEDIA_ART * 0.5f + 0.6f, cy, 9f, 0xFFFFFFFF); // the click resumes
            }
        }
        float tx = left + mediaLeft();
        float maxW = mediaTextWidth();
        long t = m.lyricTime();
        float e = Easing.outCubic(mediaLine.get());
        Lyrics lyrics = m.lyrics();
        if (e < 0.999f) {
            c.pushAlpha(1f - e);
            drawMediaText(c, s, lyrics, mediaPrevLine, tx, cy - 3f * e, maxW, t, m.byWord());
            c.popAlpha();
        }
        c.pushAlpha(e);
        drawMediaText(c, s, lyrics, mediaShownLine, tx, cy + 3f * (1f - e), maxW, t, m.byWord());
        c.popAlpha();

        float ctl = Easing.inOutCubic(mediaCtl.get());
        if (ctl < 0.999f) {
            c.pushAlpha(1f - ctl);
            float lx = left + cw - 13f - MediaDraw.Levels.width();
            mediaLevels.draw(c, lx, cy, 11f, Colors.alpha(accent, 0.9f));
            c.popAlpha();
        }
        if (ctl > 0.001f) {
            drawMediaButtons(c, left, cy, cw, ctl);
        }

        if (m.progressShown() && s.durationMs() > 0L) {
            float inset = h.get() * 0.5f;
            float px = left - (pillW - cw) * 0.5f + inset; // the pill's left edge plus its corner
            float pw = pillW - inset * 2f;
            float hv = mediaBarHover.get();
            float bh = 1.5f + 1.5f * ctl + 0.8f * hv;
            float py = y + h.get() - 3f - (bh - 1.5f) * 0.5f;
            float frac = mediaSeeking ? mediaSeekFrac : Easing.clamp01(m.positionMs() / (float) s.durationMs());
            c.rect(px, py, pw, bh, bh * 0.5f, Colors.alpha(Theme.TEXT, 0.1f + 0.04f * ctl));
            c.rect(px, py, Math.max(bh, pw * frac), bh, bh * 0.5f, Colors.alpha(accent, 0.85f + 0.15f * hv));
            if (hv > 0.01f) {
                c.circle(px + pw * frac, py + bh * 0.5f, 3.2f * hv + 0.4f, Colors.alpha(Theme.KNOB, hv));
            }
        }
    }

    /** Previous, play / pause and next, faded in over the level bars while the chat is open. */
    private void drawMediaButtons(Canvas c, float left, float cy, float cw, float ctl) {
        boolean playing = HudManager.MEDIA.state().playing();
        c.pushAlpha(ctl);
        int[] icons = {Icons.PREV, playing ? Icons.PAUSE : Icons.PLAY, Icons.NEXT};
        for (int i = 0; i < 3; i++) {
            float bx = mediaButtonX(left, cw, i);
            float hv = mediaHover[i].get();
            float r = MEDIA_BTN[i];
            if (i == 1) {
                c.circle(bx, cy, r, Colors.lerp(Colors.alpha(Theme.TEXT, 0.1f), Colors.alpha(Theme.TEXT, 0.18f), hv));
                c.icon(icons[i], bx + (playing ? 0f : 0.6f), cy, 8.5f, Theme.TEXT);
            } else {
                if (hv > 0.01f) {
                    c.circle(bx, cy, r, Colors.alpha(Theme.SURFACE_HOVER, hv));
                }
                c.icon(icons[i], bx, cy, 7.5f, Colors.lerp(Theme.TEXT_DIM, Theme.TEXT, hv));
            }
        }
        c.popAlpha();
    }

    /** Two rows: the sung line over title and artist, or title over artist when nothing is sung. */
    private void drawMediaText(Canvas c, MediaState s, Lyrics lyrics, int line, float tx, float cy, float maxW, long t, boolean byWord) {
        if (line >= 0 && lyrics != null && line < lyrics.lines().size()) {
            int faint = Colors.lerp(Theme.TEXT_FAINT, Theme.TEXT_DIM, 0.4f);
            MediaDraw.row(c, lyrics.lines().get(line), tx, cy - 5f, 9.5f, maxW, t, byWord, Theme.TEXT, faint);
            c.text(Fonts.TEXT, Fonts.TEXT.trim(mediaSubtitle(s), 7.5f, maxW), tx, cy + 6.5f, 7.5f, Theme.TEXT_DIM);
        } else {
            boolean alone = mediaArtist(s).isEmpty();
            c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(s.title(), 9.5f, maxW), tx, alone ? cy : cy - 5f, 9.5f, Theme.TEXT);
            if (!alone) {
                c.text(Fonts.TEXT, Fonts.TEXT.trim(mediaArtist(s), 7.5f, maxW), tx, cy + 6.5f, 7.5f, Theme.TEXT_DIM);
            }
        }
    }

    @Override
    protected void drawVanilla(DrawContext context, HudFrame frame) {
        if (kind != Kind.TARGET || switchTime < 0.2f || target == null) {
            return;
        }
        float left = (width - pillW) * 0.5f + (pillW - contentWidth(Kind.TARGET)) * 0.5f;
        float ps = 30f;
        float cy = h.get() * 0.5f;
        HudManager.TARGET.drawPortrait(context, frame, target, left + 6f, cy - ps * 0.5f, ps);
    }
}
