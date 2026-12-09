package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.module.impl.Sounds;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Anim;
import aquamarine.aquamarine2.client.ui.anim.Easing;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * What the phone in the main menu shows, and the phone's keys: the boot, the home screen with our mark, the status bar
 * and now and then a notification; the left soft key opens the menu (everything the title screen offers), the right one
 * the contacts (the accounts: picking one plays as it). The keys work as on any candybar phone: the soft keys under
 * the labels, the middle key selects, the wheel moves. Drawn by the interface renderer into the texture the display
 * of the phone samples.
 */
final class PhoneUi {
    static final float W = 160f;
    static final float H = 200f;

    private record Note(String title, String body, int icon, int iconColor, String link) {
    }

    /** A line of a list on the phone. */
    record Entry(String label, int icon, boolean checked, Runnable action) {
    }

    /** Where the lists come from. */
    interface Host {
        List<Entry> menu();

        List<Entry> contacts();
    }

    private enum Page { HOME, MENU, CONTACTS }

    private Host host;
    private Page page = Page.HOME;
    private float pageAge = 10f;
    private Page lastPage = Page.HOME;
    private int selected;
    private int hoverRow = -1;
    private final Anim selY = new Anim(0f, 18f);
    private float listScroll;
    private List<Entry> rows = List.of();

    private static final int YELLOW = 0xFFF2C55C;
    private static final int RED = 0xFFF0605A;
    private static final int GREEN = 0xFF5FD38D;
    private static final int BLUE = 0xFF589DF6;

    private static final Note FIRST = new Note("Aquamarine", "by granatov", Icons.LOGO, 0, null);
    private static final Note SECOND = new Note("Welcome to Aquamarine", "Make yourself at home", Icons.HEART, RED, null);
    private static final List<Note> POOL = List.of(
            new Note("Mom", "Dinner is ready! Come eat already", Icons.CHAT, GREEN, null),
            new Note("Creeper", "Can I come over? Just for a second...", Icons.CHAT, GREEN, null),
            new Note("Battery 3%", "Just like your will to grind", Icons.WARNING, YELLOW, null),
            new Note("Steve", "Have you seen my diamonds? Asking for a friend", Icons.DIAMOND, BLUE, null),
            new Note("Enderman", "Do not look at me like that.", Icons.EYE, 0, null),
            new Note("Weather", "Phantoms tonight. Go to bed.", Icons.MOON, BLUE, null),
            new Note("Alex", "Meet at spawn in 5?", Icons.CHAT, GREEN, null),
            new Note("Villager", "Hmm. Hrmm! Hmmm.", Icons.CHAT, GREEN, null),
            new Note("Calendar", "Reminder: touch grass (the real one)", Icons.CLOCK, RED, null),
            new Note("Bank", "Card charged: 64 emeralds", Icons.DIAMOND, GREEN, "View details..."),
            new Note("Update", "Aquamarine is up to date", Icons.CHECK_CIRCLE, GREEN, null),
            new Note("Sheep", "Baa.", Icons.CHAT, GREEN, null),
            new Note("Untracked Diamonds Prevent Merge", "Move or mine them before merge", Icons.CLOSE_CIRCLE, RED,
                    "View Files..."),
            new Note("Herobrine", "Removed. Again.", Icons.WARNING, YELLOW, null),
            new Note("Skeleton", "I have a bone to pick with you", Icons.TARGET, 0, null),
            new Note("Pig", "Oink. Saddles are back in stock", Icons.CHAT, GREEN, null),
            new Note("Chicken Jockey", "Is coming. Run.", Icons.WARNING, YELLOW, null),
            new Note("Fitness", "You have walked 0 blocks today", Icons.FOOT, RED, null));

    /** Seconds since the phone was switched on, negative while off. */
    private float boot = -1f;
    private float clock;
    private float nextNote = -1f;
    // per game session, not per screen: returning to the title must not greet again
    private static int shown;
    private Note note;
    private float noteAge;
    private float vibrate;
    private static int lastPool = -1;
    private float lookX;
    private float lookY;
    private float bounce;
    private static final List<Integer> recent = new ArrayList<>();

    void switchOn() {
        if (boot < 0f) {
            boot = 0f;
            nextNote = 1.9f;
        }
    }

    void skipBoot() {
        if (boot < 1.6f) {
            boot = 1.6f;
            nextNote = Math.max(nextNote, 2.2f);
        }
    }

    void host(Host host) {
        this.host = host;
    }

    /** The phone was clicked somewhere off the keys: the mark hops. */
    void poke() {
        if (boot > 0.9f && page == Page.HOME) {
            bounce = 1f;
        }
    }

    private boolean ready() {
        return boot > 1.0f && host != null;
    }

    private void open(Page next) {
        if (page == next) {
            return;
        }
        lastPage = page;
        page = next;
        pageAge = 0f;
        hoverRow = -1;
        rows = next == Page.MENU ? host.menu() : next == Page.CONTACTS ? host.contacts() : List.of();
        selected = 0;
        if (next == Page.CONTACTS) {
            for (int i = 0; i < rows.size(); i++) {
                if (rows.get(i).checked()) {
                    selected = i;
                }
            }
        }
        listScroll = Math.max(0f, selected - VISIBLE + 1f);
        selY.snap(selected);
        note = null;
    }

    /** Left soft key. */
    boolean left() {
        if (!ready()) {
            return false;
        }
        if (page == Page.HOME) {
            open(Page.MENU);
        } else {
            activate();
        }
        return true;
    }

    /** Right soft key. */
    boolean right() {
        if (!ready()) {
            return false;
        }
        open(page == Page.HOME ? Page.CONTACTS : Page.HOME);
        return true;
    }

    /** Middle key. */
    boolean ok() {
        if (!ready()) {
            return false;
        }
        if (page == Page.HOME) {
            open(Page.MENU);
        } else {
            activate();
        }
        return true;
    }

    /** Back to the home screen (Esc). */
    boolean back() {
        if (page == Page.HOME) {
            return false;
        }
        open(Page.HOME);
        return true;
    }

    boolean onList() {
        return page != Page.HOME;
    }

    void move(int dir) {
        if (page == Page.HOME || rows.isEmpty()) {
            return;
        }
        selected = Math.floorMod(selected + dir, rows.size());
        hoverRow = -1;
        keepVisible();
    }

    private void keepVisible() {
        if (selected < listScroll) {
            listScroll = selected;
        } else if (selected > listScroll + VISIBLE - 1) {
            listScroll = selected - VISIBLE + 1;
        }
    }

    private void activate() {
        if (rows.isEmpty()) {
            return;
        }
        Entry e = rows.get(Math.max(0, Math.min(rows.size() - 1, selected)));
        Page from = page;
        if (e.action() != null) {
            e.action().run();
        }
        if (from == Page.CONTACTS && page == Page.CONTACTS) {
            rows = host.contacts();
        }
    }

    // display layout of the lists (logical units)
    private static final float LIST_TOP = 38f;
    private static final float ROW = 22f;
    private static final int VISIBLE = 6;

    /** The pointer over the display (logical units, or a negative x when it is elsewhere). */
    void pointer(float x, float y) {
        hoverRow = -1;
        if (page == Page.HOME || x < 0f || x > W || y < LIST_TOP || y > LIST_TOP + VISIBLE * ROW) {
            return;
        }
        int i = (int) Math.floor((y - LIST_TOP) / ROW + listScroll);
        if (i >= 0 && i < rows.size()) {
            hoverRow = i;
            selected = i;
        }
    }

    /** A click on the display (logical units); true when it did something. */
    boolean click(float x, float y) {
        if (!ready()) {
            return false;
        }
        if (y > H - 22f) {
            if (x < W * 0.4f) {
                return left();
            }
            if (x > W * 0.6f) {
                return right();
            }
            return ok();
        }
        if (page != Page.HOME) {
            pointer(x, y);
            if (hoverRow >= 0) {
                activate();
                return true;
            }
            return false;
        }
        poke();
        return true;
    }

    boolean on() {
        return boot >= 0f;
    }

    /** Backlight of the display for the 3D pass (with the flicker of the boot). */
    float backlight() {
        if (boot < 0f) {
            return 0f;
        }
        if (boot < 0.16f) {
            return 0.35f + 0.65f * (float) Math.abs(Math.sin(boot * 70f)) * (boot / 0.16f);
        }
        return 1f + 0.12f * Math.max(0f, 1f - noteAge * 2.5f) * (note != null ? 1f : 0f);
    }

    /** 0..1 strength of the vibration of a fresh notification. */
    float vibration() {
        return vibrate;
    }

    void update(float dt, float targetLookX, float targetLookY) {
        clock += dt;
        vibrate = Math.max(0f, vibrate - dt * 2.6f);
        if (boot < 0f) {
            return;
        }
        boot += dt;
        if (note != null) {
            noteAge += dt;
            if (noteAge > 4.6f) {
                note = null;
            }
        }
        MainMenu module = MainMenu.get();
        boolean allowed = module != null && module.notifications.isEnabled();
        pageAge += dt;
        if (page != Page.HOME) {
            // no notifications over a list; the next one waits until we are home again
            nextNote = Math.max(nextNote, boot + 6f);
        }
        if (allowed && page == Page.HOME && note == null && nextNote >= 0f && boot >= nextNote) {
            post();
        }
        float k = 1f - (float) Math.exp(-dt * 4f);
        lookX += (targetLookX - lookX) * k;
        lookY += (targetLookY - lookY) * k;
        bounce = Math.max(0f, bounce - dt * 1.8f);
        selY.update(dt, selected);
    }

    private void post() {
        Note n;
        if (shown == 0) {
            n = FIRST;
        } else if (shown == 1) {
            n = SECOND;
        } else {
            int i;
            int guard = 0;
            do {
                i = ThreadLocalRandom.current().nextInt(POOL.size());
            } while ((recent.contains(i) || i == lastPool) && guard++ < 40);
            lastPool = i;
            recent.add(i);
            if (recent.size() > Math.min(8, POOL.size() - 1)) {
                recent.remove(0);
            }
            n = POOL.get(i);
        }
        shown++;
        note = n;
        noteAge = 0f;
        vibrate = 1f;
        bounce = 1f;
        float gap = shown == 1 ? 7.5f : 11f + ThreadLocalRandom.current().nextFloat() * 13f;
        nextNote = boot + 4.6f + gap;
        MainMenu module = MainMenu.get();
        if (module != null && module.notificationSound.isEnabled()) {
            Sounds.notification();
        }
    }

    // ------------------------------------------------------------------ drawing (logical 160 x 200)

    void paint(Canvas c) {
        if (boot < 0f) {
            c.rect(0f, 0f, W, H, 0f, 0xFF000000);
            return;
        }
        int accent = Theme.accent;
        int accent2 = Theme.ACCENT_2;
        // wallpaper: a deep grey with a breath of the accent, lighter behind the mark
        c.gradientV(Shape.rect(0f, 0f, W, H), 0xFF1A1C21, 0xFF0C0D10);
        float pulse = 0.5f + 0.5f * (float) Math.sin(clock * 1.2f);

        float statusIn = Easing.clamp01((boot - 1.0f) / 0.45f);
        float swap = Easing.outCubic(Easing.clamp01(pageAge / 0.28f));
        if (page == Page.HOME) {
            float noteDim = note != null ? smoothBump(noteAge, 0.3f, 4.2f, 0.5f) : 0f;
            c.pushAlpha(lastPage == Page.HOME ? 1f : swap);
            c.shadow(Shape.circle(W * 0.5f, 84f, 30f), 50f, Colors.withAlpha(Colors.lerp(0xFFFFFFFF, accent, 0.5f),
                    (int) (34 + 16 * pulse)), false);
            home(c, noteDim, lastPage == Page.HOME ? 0f : (1f - swap));
            c.popAlpha();
        } else {
            c.pushAlpha(swap);
            c.pushTranslate((1f - swap) * 10f, 0f);
            list(c);
            c.popTransform();
            c.popAlpha();
        }

        // status bar and soft keys
        if (statusIn > 0f) {
            c.pushAlpha(statusIn);
            LocalTime now = LocalTime.now();
            String time = String.format("%02d:%02d", now.getHour(), now.getMinute());
            c.text(Fonts.TEXT_BOLD, time, 9f, 11f, 8.5f, 0xFFF4F6FA);
            float sx = W - 44f;
            for (int i = 0; i < 4; i++) {
                float bh = 2.5f + i * 1.6f;
                c.rect(sx + i * 3.4f, 14f - bh, 2.2f, bh, 0.7f, 0xFFF4F6FA);
            }
            float bx = W - 25f;
            c.stroke(Shape.rect(bx, 7f, 14f, 7f, 2f), 1f, 0xCCF4F6FA);
            c.rect(bx + 14.6f, 9.1f, 1.4f, 2.8f, 0.6f, 0xCCF4F6FA);
            c.rect(bx + 1.6f, 8.6f, 10.8f * 0.68f, 3.8f, 1f, 0xFFF4F6FA);
            boolean home = page == Page.HOME;
            String l = home ? Lang.t("Menu") : Lang.t("Select");
            String r = home ? Lang.t("Contacts") : Lang.t("Back");
            c.text(Fonts.TEXT_BOLD, l, 9f, H - 10f, 7.5f, 0xDDF4F6FA);
            c.textRight(Fonts.TEXT_BOLD, r, W - 9f, H - 10f, 7.5f, 0xDDF4F6FA);
            c.circle(W * 0.5f, H - 10f, 1.7f, 0x99F4F6FA);
            c.popAlpha();
        }

        if (note != null && page == Page.HOME) {
            paintNote(c);
        }

        // the backlight coming on: a white flash that settles
        if (boot < 0.4f) {
            float f = 1f - boot / 0.4f;
            c.rect(0f, 0f, W, H, 0f, Colors.alpha(0xFFFFFFFF, f * f * 0.85f));
        }
    }

    /** Home: our mark, the wordmark and the version, as on the box. */
    private void home(Canvas c, float noteDim, float leaving) {
        float logoIn = Easing.clamp01((boot - 0.12f) / 0.75f);
        if (logoIn > 0f) {
            float pop = Easing.outBack(logoIn);
            float breathe = 1f + 0.015f * (float) Math.sin(clock * 1.6f);
            float hop = (float) Math.sin(Math.min(1f, 1f - bounce) * Math.PI) * bounce * 6f;
            float cx = W * 0.5f + lookX * 1.2f;
            float cy = 84f - hop + lookY * 0.8f;
            float size = 70f * pop * breathe;
            c.pushAlpha(Math.min(1f, logoIn * 2f) * (1f - noteDim * 0.35f));
            c.icon(Icons.LOGO, cx, cy + 2.4f, size, 0x66000000);
            c.icon(Icons.LOGO, cx, cy, size, 0xFFF4F6FA);
            c.popAlpha();
        }
        float wordIn = Easing.clamp01((boot - 0.5f) / 0.7f);
        if (wordIn > 0f) {
            String word = "aquamarine";
            float size = 13f;
            float w = Fonts.BRAND.width(word, size);
            float x = (W - w) * 0.5f;
            for (int i = 0; i < word.length(); i++) {
                String ch = word.substring(i, i + 1);
                float t = Easing.clamp01(wordIn * 1.6f - i * 0.06f);
                if (t > 0f) {
                    float y = 140f + (1f - Easing.outCubic(t)) * 5f;
                    c.text(Fonts.BRAND, ch, x, y, size, Colors.alpha(0xFFF4F6FA, t * (1f - noteDim * 0.4f)));
                }
                x += Fonts.BRAND.width(ch, size);
            }
            c.textCentered(Fonts.TEXT, "1.21.11", W * 0.5f, 154f, 7.5f, Colors.alpha(0xFF9AA0AA, wordIn * 0.85f));
        }
    }

    /** A list page: a title, the rows, the selection bar gliding between them. */
    private void list(Canvas c) {
        String title = page == Page.MENU ? Lang.t("Menu") : Lang.t("Contacts");
        c.textCentered(Fonts.TEXT_BOLD, title, W * 0.5f, 27f, 9f, 0xFFF4F6FA);
        c.rect(10f, 33.5f, W - 20f, 0.8f, 0.4f, 0x22FFFFFF);
        c.pushClip(0f, LIST_TOP, W, VISIBLE * ROW);
        float sel = selY.get();
        float barY = LIST_TOP + (sel - listScroll) * ROW;
        Shape bar = Shape.rect(6f, barY + 1.5f, W - 12f, ROW - 3f, 5f);
        c.gradientH(bar, Colors.withAlpha(Theme.accent, 210), Colors.withAlpha(Theme.ACCENT_2, 190));
        for (int i = 0; i < rows.size(); i++) {
            float y = LIST_TOP + (i - listScroll) * ROW;
            if (y + ROW < LIST_TOP || y > LIST_TOP + VISIBLE * ROW) {
                continue;
            }
            Entry e = rows.get(i);
            float on = Math.max(0f, 1f - Math.abs(sel - i));
            int ink = Colors.lerp(0xFFD9DCE2, 0xFFFFFFFF, on);
            float cy = y + ROW * 0.5f;
            c.icon(e.icon(), 18f, cy, 9.5f, Colors.lerp(0xFF8F95A0, 0xFFFFFFFF, on));
            c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(e.label(), 8.6f, W - 52f), 30f, cy + 0.5f, 8.6f, ink);
            if (e.checked()) {
                c.icon(Icons.CHECK, W - 17f, cy, 9f, Colors.lerp(Theme.accent, 0xFFFFFFFF, on));
            }
        }
        c.popClip();
        if (rows.size() > VISIBLE) {
            float track = VISIBLE * ROW - 6f;
            float thumb = track * VISIBLE / rows.size();
            float ty = LIST_TOP + 3f + (track - thumb) * (listScroll / (rows.size() - VISIBLE));
            c.rect(W - 3.5f, ty, 1.6f, thumb, 0.8f, 0x55FFFFFF);
        }
    }

    private void paintNote(Canvas c) {
        float inT = Easing.clamp01(noteAge / 0.45f);
        float outT = Easing.clamp01((noteAge - 4.15f) / 0.4f);
        float slide = Easing.outBack(inT) * (1f - Easing.inOutCubic(outT));
        float x = 7f;
        float w = W - 14f;
        String title = Lang.t(note.title());
        String body = Lang.t(note.body());
        String link = note.link() == null ? null : Lang.t(note.link());
        float textX = x + 25f;
        float textW = w - 33f;
        List<String> lines = wrap(body, 7.6f, textW, 2);
        float h = 11f + 11f + lines.size() * 9.5f + (link != null ? 10.5f : 0f) + 4f;
        float y = 19f - (h + 24f) * (1f - slide);
        Shape card = Shape.rect(x, y, w, h, 8f);
        c.pushAlpha(Math.min(1f, slide * 1.4f));
        c.shadow(card, 12f, 0x99000000, true);
        c.fill(card, 0xF22B2D30);
        c.stroke(card, 0.8f, 0x2EFFFFFF);
        int ic = note.iconColor() == 0 ? Theme.accent : note.iconColor();
        c.icon(note.icon(), x + 13f, y + 13.5f, 10.5f, ic);
        float ty = y + 13.5f;
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(title, 8.6f, textW), textX, ty, 8.6f, 0xFFF1F3F5);
        float ly = ty + 11f;
        for (String line : lines) {
            c.text(Fonts.TEXT, line, textX, ly, 7.6f, 0xFFC3C7CE);
            ly += 9.5f;
        }
        if (link != null) {
            c.text(Fonts.TEXT, link, textX, ly + 1f, 7.6f, BLUE);
        }
        c.popAlpha();
    }

    private static List<String> wrap(String text, float size, float width, int maxLines) {
        List<String> out = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        for (String word : text.split(" ")) {
            String candidate = line.length() == 0 ? word : line + " " + word;
            if (Fonts.TEXT.width(candidate, size) <= width || line.length() == 0) {
                line.setLength(0);
                line.append(candidate);
            } else {
                out.add(line.toString());
                line.setLength(0);
                line.append(word);
                if (out.size() == maxLines) {
                    break;
                }
            }
        }
        if (out.size() < maxLines && line.length() > 0) {
            out.add(line.toString());
        }
        if (out.size() == maxLines) {
            String last = out.get(maxLines - 1);
            out.set(maxLines - 1, Fonts.TEXT.trim(last, size, width));
        }
        return out;
    }

    private static float smoothBump(float t, float in, float hold, float out) {
        if (t < in) {
            return Easing.clamp01(t / in);
        }
        if (t < hold) {
            return 1f;
        }
        return 1f - Easing.clamp01((t - hold) / out);
    }

    /** Rough average colour of what the display shows, for the light it throws on the hand. */
    int tint() {
        return Colors.lerp(0xFFDDE6F2, Theme.accent, 0.45f);
    }
}
