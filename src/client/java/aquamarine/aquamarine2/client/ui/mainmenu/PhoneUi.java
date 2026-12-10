package aquamarine.aquamarine2.client.ui.mainmenu;

import aquamarine.aquamarine2.client.i18n.Lang;
import aquamarine.aquamarine2.client.media.MediaSession;
import aquamarine.aquamarine2.client.media.MediaState;
import aquamarine.aquamarine2.client.media.lyrics.Lyrics;
import aquamarine.aquamarine2.client.media.lyrics.LyricsService;
import aquamarine.aquamarine2.client.module.ModuleManager;
import aquamarine.aquamarine2.client.module.impl.MainMenu;
import aquamarine.aquamarine2.client.module.impl.Sounds;
import aquamarine.aquamarine2.client.module.setting.BoolSetting;
import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.Shape;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.Icons;
import aquamarine.aquamarine2.client.sound.UiSounds.Sfx;
import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import aquamarine.aquamarine2.client.ui.anim.Easing;
import org.lwjgl.glfw.GLFW;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * The touch phone in the main menu: a lock screen with the clock and the notifications, a home screen with a widget,
 * an icon grid and a dock, and small apps that are there for fun: the music that is playing on the computer (with its
 * lyrics line), a one-tap flying game, a clock with a stopwatch, a chat with the locals of the Overworld, a magic
 * 8-ball, the accounts and a few switches of the menu. The home button goes home. Monochrome like the drawn phone it
 * lives in; the theme's accent shows only where something is on.
 * <p>
 * Drawn by the interface renderer into the texture the display of the phone samples, in logical units of
 * {@link #W} x {@link #H}.
 */
final class PhoneUi {
    static final float W = 180f;
    static final float H = 320f;

    private static final int INK = 0xFF0D0E10;
    private static final int PAPER = 0xFFF3F3F0;
    private static final int GREY = 0xFF8C9097;
    private static final int DIM = 0xFF5D6168;
    private static final int CARD = 0xFF1B1C1F;
    private static final int LINE = 0x1FFFFFFF;

    /** A line of the contacts list. */
    record Entry(String label, int icon, boolean checked, Runnable action) {
    }

    /** What the phone needs from the menu. */
    interface Host {
        List<Entry> contacts();

        void openClickGui();
    }

    private enum App {
        LOCK, HOME, MUSIC, FLAP, CLOCK, CHAT, BALL, CONTACTS, SETTINGS
    }

    private record Icon(App app, String label, int glyph) {
    }

    private static final List<Icon> GRID = List.of(
            new Icon(App.CLOCK, "Clock", Icons.CLOCK),
            new Icon(App.BALL, "8 Ball", Icons.SPARKLES),
            new Icon(App.CONTACTS, "Contacts", Icons.USER),
            new Icon(null, "Aquamarine", Icons.LOGO));
    private static final List<Icon> DOCK = List.of(
            new Icon(App.MUSIC, "Music", Icons.MUSIC),
            new Icon(App.CHAT, "Messages", Icons.CHAT),
            new Icon(App.FLAP, "Flap", Icons.GAME),
            new Icon(App.SETTINGS, "Settings", Icons.SETTINGS));

    private Host host;
    private App app = App.LOCK;
    private App from = App.LOCK;
    /** 0..1 how far the current app has opened (zooming out of its icon). */
    private float open = 1f;
    private float openX = W * 0.5f;
    private float openY = H * 0.5f;
    private float unlock;
    private boolean unlocking;
    private float px = -1f;
    private float py = -1f;
    private float press;
    private float pressX;
    private float pressY;

    // ------------------------------------------------------------------ boot, notifications
    private record Note(String title, String body, int icon) {
    }

    private static final Note FIRST = new Note("Aquamarine", "by granatov", Icons.LOGO);
    private static final Note SECOND = new Note("Welcome to Aquamarine", "Make yourself at home", Icons.HEART);
    private static final List<Note> POOL = List.of(
            new Note("Mom", "Dinner is ready! Come eat already", Icons.CHAT),
            new Note("Creeper", "Can I come over? Just for a second...", Icons.CHAT),
            new Note("Battery 3%", "Just like your will to grind", Icons.WARNING),
            new Note("Steve", "Have you seen my diamonds? Asking for a friend", Icons.DIAMOND),
            new Note("Enderman", "Do not look at me like that.", Icons.EYE),
            new Note("Weather", "Phantoms tonight. Go to bed.", Icons.MOON),
            new Note("Alex", "Meet at spawn in 5?", Icons.CHAT),
            new Note("Villager", "Hmm. Hrmm! Hmmm.", Icons.CHAT),
            new Note("Calendar", "Reminder: touch grass (the real one)", Icons.CLOCK),
            new Note("Bank", "Card charged: 64 emeralds", Icons.DIAMOND),
            new Note("Update", "Aquamarine is up to date", Icons.CHECK_CIRCLE),
            new Note("Sheep", "Baa.", Icons.CHAT),
            new Note("Herobrine", "Removed. Again.", Icons.WARNING),
            new Note("Skeleton", "I have a bone to pick with you", Icons.TARGET),
            new Note("Pig", "Oink. Saddles are back in stock", Icons.CHAT),
            new Note("Chicken Jockey", "Is coming. Run.", Icons.WARNING),
            new Note("Fitness", "You have walked 0 blocks today", Icons.FOOT));

    /** Seconds since the phone was switched on, negative while off. */
    private float boot = -1f;
    private float clock;
    private float nextNote = -1f;
    // per game session, not per screen: returning to the title must not greet again
    private static int shown;
    private static int lastPool = -1;
    private static final List<Integer> recent = new ArrayList<>();
    private Note note;
    private float noteAge;
    private final List<Note> lockNotes = new ArrayList<>();
    private float vibrate;

    void switchOn() {
        if (boot < 0f) {
            boot = 0f;
            nextNote = 2.6f;
        }
    }

    void skipBoot() {
        if (boot < 1.9f) {
            boot = 1.9f;
            nextNote = Math.max(nextNote, 2.6f);
        }
    }

    void host(Host host) {
        this.host = host;
    }

    boolean on() {
        return boot >= 0f;
    }

    private boolean ready() {
        return boot > 1.7f && host != null;
    }

    /** Backlight of the display for the 3D pass (with the flicker of the boot). */
    float backlight() {
        if (boot < 0f) {
            return 0f;
        }
        if (boot < 0.16f) {
            return 0.35f + 0.65f * (float) Math.abs(Math.sin(boot * 70f)) * (boot / 0.16f);
        }
        return 1f + 0.1f * Math.max(0f, 1f - noteAge * 2.5f) * (note != null ? 1f : 0f);
    }

    /** 0..1 strength of the vibration of a fresh notification. */
    float vibration() {
        return vibrate;
    }

    /** Rough colour of what the display shows, for the light it throws on the hand. */
    int tint() {
        return app == App.FLAP && open > 0.5f ? 0xFFF2F2EE : Colors.lerp(0xFFDDE3EC, Theme.accent, 0.25f);
    }

    // ------------------------------------------------------------------ navigation

    private void go(App next, float ox, float oy) {
        if (next == app) {
            return;
        }
        from = app;
        app = next;
        open = 0f;
        openX = ox;
        openY = oy;
        scroll = 0f;
        if (next == App.CHAT) {
            chatOpened();
        }
        if (next == App.FLAP) {
            flapReset();
        }
    }

    /** The home button. */
    boolean home() {
        if (!ready()) {
            return false;
        }
        if (app == App.LOCK) {
            startUnlock();
        } else if (app != App.HOME) {
            go(App.HOME, openX, openY);
            Sounds.menu(Sfx.CLOSE);
        }
        return true;
    }

    /** Esc: out of an app; false when there is nothing to leave. */
    boolean back() {
        if (!ready() || app == App.HOME || app == App.LOCK) {
            return false;
        }
        go(App.HOME, openX, openY);
        return true;
    }

    private void startUnlock() {
        if (!unlocking) {
            unlocking = true;
            unlock = 0f;
            Sounds.menu(Sfx.SWITCH_ON);
        }
    }

    /** The pointer over the display (logical units, or a negative x when it is elsewhere). */
    void pointer(float x, float y) {
        px = x;
        py = y;
    }

    /** Mouse wheel over the phone; true when a list moved. */
    boolean scroll(int dir) {
        if (app == App.CONTACTS || app == App.SETTINGS || app == App.CHAT) {
            scroll = Math.max(0f, scroll + dir * 26f);
            return true;
        }
        if (app == App.MUSIC && lyricsPage && wrappedFor != null && !wrappedFor.synced()) {
            lyricsScroll = Math.max(0, lyricsScroll + dir * 2);
            return true;
        }
        return false;
    }

    /** A key while the pointer is over the phone (Space flaps). */
    boolean key(int key) {
        if (app == App.FLAP && open > 0.6f && (key == GLFW.GLFW_KEY_SPACE || key == GLFW.GLFW_KEY_UP || key == GLFW.GLFW_KEY_W)) {
            flapTap();
            return true;
        }
        return false;
    }

    /** A click on the display (logical units); true when it did something. */
    boolean click(float x, float y) {
        if (!ready()) {
            return false;
        }
        press = 1f;
        pressX = x;
        pressY = y;
        if (note != null && app != App.LOCK && y < 64f && noteAge < 4.2f) {
            noteAge = Math.max(noteAge, 4.2f);
            return true;
        }
        switch (app) {
            case LOCK -> {
                startUnlock();
                return true;
            }
            case HOME -> {
                return homeClick(x, y);
            }
            case MUSIC -> {
                return musicClick(x, y);
            }
            case FLAP -> {
                flapTap();
                return true;
            }
            case CLOCK -> {
                return clockClick(x, y);
            }
            case CHAT -> {
                return chatClick(x, y);
            }
            case BALL -> {
                return ballClick(x, y);
            }
            case CONTACTS -> {
                return contactsClick(x, y);
            }
            case SETTINGS -> {
                return settingsClick(x, y);
            }
        }
        return false;
    }

    // ------------------------------------------------------------------ update

    void update(float dt, float lookX, float lookY) {
        clock += dt;
        vibrate = Math.max(0f, vibrate - dt * 2.6f);
        press = Math.max(0f, press - dt * 4f);
        if (boot < 0f) {
            return;
        }
        boot += dt;
        open = Math.min(1f, open + dt / 0.32f);
        if (unlocking) {
            unlock += dt / 0.42f;
            if (unlock >= 1f) {
                unlocking = false;
                unlock = 0f;
                from = App.LOCK;
                app = App.HOME;
                open = 1f;
                lockNotes.clear();
            }
        }
        if (note != null) {
            noteAge += dt;
            if (noteAge > 4.6f) {
                note = null;
            }
        }
        MainMenu module = MainMenu.get();
        boolean allowed = module != null && module.notifications.isEnabled();
        boolean calm = app == App.LOCK || app == App.HOME || app == App.CLOCK || app == App.BALL;
        if (!calm) {
            nextNote = Math.max(nextNote, boot + 5f);
        }
        if (allowed && calm && note == null && nextNote >= 0f && boot >= nextNote) {
            post();
        }
        switch (app) {
            case MUSIC -> musicUpdate(dt);
            case FLAP -> flapUpdate(dt);
            case CHAT -> chatUpdate(dt);
            case BALL -> ballShake = Math.max(0f, ballShake - dt);
            default -> {
            }
        }
        if (watchRunning) {
            watchMs += (long) (dt * 1000f);
        }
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
        if (app == App.LOCK) {
            lockNotes.add(0, n);
            if (lockNotes.size() > 3) {
                lockNotes.remove(lockNotes.size() - 1);
            }
        }
        float gap = shown == 1 ? 7.5f : 12f + ThreadLocalRandom.current().nextFloat() * 14f;
        nextNote = boot + 4.6f + gap;
        MainMenu module = MainMenu.get();
        if (module != null && module.notificationSound.isEnabled()) {
            Sounds.notification();
        }
    }

    // ------------------------------------------------------------------ drawing

    void paint(Canvas c) {
        if (boot < 0f) {
            c.rect(0f, 0f, W, H, 0f, 0xFF000000);
            return;
        }
        if (boot < 1.7f) {
            bootScreen(c);
            return;
        }
        float lockIn = Easing.clamp01((boot - 1.7f) / 0.4f);
        c.pushAlpha(lockIn);
        if (app == App.LOCK) {
            float u = unlocking ? Easing.inOutCubic(unlock) : 0f;
            if (u > 0f) {
                home(c, 0.92f + 0.08f * u, u);
            }
            c.pushTranslate(0f, -H * 0.35f * u);
            c.pushAlpha(1f - u);
            lock(c);
            c.popAlpha();
            c.popTransform();
        } else {
            float k = Easing.outCubic(open);
            boolean closing = app == App.HOME;
            if (closing) {
                if (open < 1f && from != App.LOCK && from != App.HOME) {
                    home(c, 0.94f + 0.06f * k, 1f);
                    appZoom(c, from, 1f - k);
                } else {
                    home(c, 1f, 1f);
                }
            } else {
                if (k < 1f) {
                    home(c, 1f - 0.06f * k, 1f - 0.5f * k);
                }
                appZoom(c, app, k);
            }
        }
        boolean light = (app == App.FLAP && open > 0.5f) || (app == App.HOME && from == App.FLAP && open < 0.5f);
        statusBar(c, light ? INK : PAPER, app == App.LOCK ? 1f - (unlocking ? unlock : 0f) : 0f);
        if (note != null && app != App.LOCK) {
            banner(c);
        }
        c.popAlpha();
    }

    private void appZoom(Canvas c, App which, float k) {
        float x0 = openX - 17f;
        float y0 = openY - 17f;
        float rx = Easing.lerp(x0, 0f, k);
        float ry = Easing.lerp(y0, 0f, k);
        float rw = Easing.lerp(34f, W, k);
        float rh = Easing.lerp(34f, H, k);
        float s = rw / W;
        c.pushClip(rx, ry, rw, rh);
        c.pushAlpha(Easing.clamp01(k * 3f));
        // scaled uniformly by the width; the height grows separately through the clip
        c.pushTransform(rx, ry, s);
        appPage(c, which);
        c.popTransform();
        c.popAlpha();
        c.popClip();
    }

    private void appPage(Canvas c, App which) {
        switch (which) {
            case MUSIC -> music(c);
            case FLAP -> flap(c);
            case CLOCK -> clockApp(c);
            case CHAT -> chat(c);
            case BALL -> ball(c);
            case CONTACTS -> contacts(c);
            case SETTINGS -> settings(c);
            default -> {
            }
        }
    }

    private void bootScreen(Canvas c) {
        c.rect(0f, 0f, W, H, 0f, 0xFF000000);
        float in = Easing.clamp01((boot - 0.25f) / 0.5f);
        float out = Easing.clamp01((boot - 1.35f) / 0.3f);
        if (in > 0f) {
            c.pushAlpha(in * (1f - out));
            c.icon(Icons.LOGO, W * 0.5f, H * 0.45f, 54f, PAPER);
            float p = Easing.clamp01((boot - 0.5f) / 0.8f);
            c.rect(W * 0.5f - 30f, H * 0.62f, 60f, 2.4f, 1.2f, 0x33FFFFFF);
            c.rect(W * 0.5f - 30f, H * 0.62f, 60f * Easing.outCubic(p), 2.4f, 1.2f, PAPER);
            c.popAlpha();
        }
        if (boot < 0.4f) {
            float f = 1f - boot / 0.4f;
            c.rect(0f, 0f, W, H, 0f, Colors.alpha(0xFFFFFFFF, f * f * 0.85f));
        }
    }

    /** A soft monochrome wallpaper: two drifting light folds on graphite. */
    private void wallpaper(Canvas c, float dim) {
        c.gradientV(Shape.rect(0f, 0f, W, H), 0xFF26282C, 0xFF0B0C0E);
        float t = clock * 0.25f;
        float x1 = W * (0.3f + 0.12f * (float) Math.sin(t));
        float y1 = H * (0.32f + 0.05f * (float) Math.cos(t * 0.8f));
        c.shadow(Shape.circle(x1, y1, 46f), 80f, Colors.withAlpha(0xFFFFFFFF, (int) (34 * dim)), false);
        float x2 = W * (0.78f + 0.08f * (float) Math.cos(t * 0.7f));
        float y2 = H * (0.72f + 0.06f * (float) Math.sin(t * 0.9f));
        c.shadow(Shape.circle(x2, y2, 40f), 80f, Colors.withAlpha(Theme.accent, (int) (40 * dim)), false);
    }

    private void lock(Canvas c) {
        wallpaper(c, 1f);
        LocalTime now = LocalTime.now();
        String time = String.format("%d:%02d", now.getHour(), now.getMinute());
        c.icon(Icons.KEY, W * 0.5f, 34f, 9f, 0xAAF3F3F0);
        c.textCentered(Fonts.DISPLAY, time, W * 0.5f, 74f, 44f, PAPER);
        LocalDate d = LocalDate.now();
        String day = Lang.t(DAYS[d.getDayOfWeek().getValue() - 1]) + ", " + d.getDayOfMonth() + " " + Lang.t(MONTHS[d.getMonthValue() - 1]);
        c.textCentered(Fonts.TEXT_BOLD, day, W * 0.5f, 104f, 9f, 0xDDF3F3F0);

        float y = 128f;
        for (int i = 0; i < lockNotes.size(); i++) {
            Note n = lockNotes.get(i);
            float a = i == 0 && note == n ? Easing.clamp01(noteAge / 0.35f) : 1f;
            float slide = (1f - Easing.outCubic(a)) * -12f;
            c.pushAlpha(a);
            noteCard(c, n, 10f, y + slide, W - 20f, i == 0 ? "now" : "earlier");
            c.popAlpha();
            y += 48f;
        }
        float pulse = 0.55f + 0.45f * (float) Math.sin(clock * 2.4f);
        c.textCentered(Fonts.TEXT_BOLD, Lang.t("Press Home to open"), W * 0.5f, H - 22f, 8f, Colors.alpha(PAPER, 0.35f + 0.4f * pulse));
        c.rect(W * 0.5f - 22f, H - 9f, 44f, 2.6f, 1.3f, 0x88F3F3F0);
    }

    private void noteCard(Canvas c, Note n, float x, float y, float w, String when) {
        Shape card = Shape.rect(x, y, w, 42f, 11f);
        c.fill(card, 0xE6202124);
        c.stroke(card, 0.7f, 0x24FFFFFF);
        c.rect(x + 8f, y + 9f, 15f, 15f, 4f, PAPER);
        c.icon(n.icon(), x + 15.5f, y + 16.5f, 9f, n.icon() == Icons.LOGO ? Theme.accent : INK);
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(Lang.t(n.title()), 8.2f, w - 70f), x + 29f, y + 13f, 8.2f, PAPER);
        c.textRight(Fonts.TEXT, Lang.t(when), x + w - 8f, y + 13f, 6.8f, GREY);
        List<String> lines = wrap(Lang.t(n.body()), 7.4f, w - 38f, 2);
        float ly = y + 24f;
        for (String line : lines) {
            c.text(Fonts.TEXT, line, x + 29f, ly, 7.4f, 0xFFC9CCD2);
            ly += 9f;
        }
    }

    private void banner(Canvas c) {
        float inT = Easing.clamp01(noteAge / 0.4f);
        float outT = Easing.clamp01((noteAge - 4.15f) / 0.4f);
        float slide = Easing.outBack(inT) * (1f - Easing.inOutCubic(outT));
        float y = 22f - 70f * (1f - slide);
        c.pushAlpha(Math.min(1f, slide * 1.4f));
        c.shadow(Shape.rect(8f, y, W - 16f, 42f, 11f), 12f, 0x99000000, true);
        noteCard(c, note, 8f, y, W - 16f, "now");
        c.popAlpha();
    }

    private void statusBar(Canvas c, int ink, float lockHide) {
        LocalTime now = LocalTime.now();
        c.pushAlpha(1f - lockHide);
        c.text(Fonts.TEXT_BOLD, String.format("%d:%02d", now.getHour(), now.getMinute()), 12f, 10f, 8f, ink);
        c.popAlpha();
        float sx = W - 52f;
        for (int i = 0; i < 4; i++) {
            float bh = 2.4f + i * 1.5f;
            c.rect(sx + i * 3.3f, 13f - bh, 2.2f, bh, 0.7f, ink);
        }
        float bx = W - 27f;
        c.stroke(Shape.rect(bx, 6.5f, 15f, 7f, 2.2f), 0.9f, Colors.alpha(ink, 0.7f));
        c.rect(bx + 15.6f, 8.8f, 1.3f, 2.6f, 0.6f, Colors.alpha(ink, 0.7f));
        c.rect(bx + 1.6f, 8.1f, 11.8f * 0.72f, 3.8f, 1f, ink);
    }

    // ------------------------------------------------------------------ home

    private static final float GRID_Y = 132f;
    private static final float CELL = (W - 20f) / 4f;
    private static final float DOCK_Y = H - 52f;

    private void home(Canvas c, float zoom, float alpha) {
        c.pushAlpha(alpha);
        c.pushScale(W * 0.5f, H * 0.5f, zoom);
        wallpaper(c, 0.8f);
        widget(c);
        for (int i = 0; i < GRID.size(); i++) {
            float cx = 10f + CELL * (i + 0.5f);
            appIcon(c, GRID.get(i), cx, GRID_Y, true);
        }
        Shape dock = Shape.rect(8f, DOCK_Y - 22f, W - 16f, 46f, 15f);
        c.fill(dock, 0x30FFFFFF);
        c.stroke(dock, 0.7f, 0x1CFFFFFF);
        for (int i = 0; i < DOCK.size(); i++) {
            float cx = 10f + CELL * (i + 0.5f);
            appIcon(c, DOCK.get(i), cx, DOCK_Y, false);
        }
        c.popTransform();
        c.popAlpha();
    }

    private void appIcon(Canvas c, Icon icon, float cx, float cy, boolean label) {
        boolean hover = app == App.HOME && Math.abs(px - cx) < 17f && Math.abs(py - cy) < 17f;
        float s = hover ? 1.05f : 1f;
        float r = 15f * s;
        Shape sq = Shape.rect(cx - r, cy - r, r * 2f, r * 2f, 8f * s);
        c.shadow(sq, 6f, 0x66000000, true);
        if (icon.app() == null) {
            c.gradientV(sq, Colors.lerp(Theme.accent, 0xFFFFFFFF, 0.15f), Theme.ACCENT_2);
            c.icon(icon.glyph(), cx, cy, 17f * s, PAPER);
        } else {
            c.gradientV(sq, 0xFFFAFAF7, 0xFFDCDCD8);
            c.icon(icon.glyph(), cx, cy, 15f * s, INK);
        }
        c.stroke(sq, 0.8f, 0x40000000);
        if (label) {
            c.textCentered(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(Lang.t(icon.label()), 6.8f, CELL - 2f), cx, cy + r + 8f, 6.8f, 0xEEF3F3F0);
        }
    }

    private void widget(Canvas c) {
        Shape card = Shape.rect(10f, 28f, W - 20f, 76f, 16f);
        c.fill(card, 0x38FFFFFF);
        c.stroke(card, 0.7f, 0x22FFFFFF);
        int h = LocalTime.now().getHour();
        String greet = h < 5 ? "Good night" : h < 12 ? "Good morning" : h < 18 ? "Good afternoon" : "Good evening";
        c.text(Fonts.TEXT_BOLD, Lang.t(greet), 22f, 44f, 10f, PAPER);
        MediaState m = MediaSession.state();
        if (m.present()) {
            c.icon(m.playing() ? Icons.MUSIC : Icons.PAUSE, 26f, 66f, 9f, Theme.accent);
            c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(m.title(), 8f, W - 70f), 36f, 66f, 8f, PAPER);
            c.text(Fonts.TEXT, Fonts.TEXT.trim(m.artist(), 7f, W - 70f), 36f, 77f, 7f, GREY);
        } else {
            c.text(Fonts.TEXT, Fonts.TEXT.trim(Lang.t(TIPS[tipIndex()]), 7.4f, W - 44f), 22f, 64f, 7.4f, 0xFFC9CCD2);
        }
        LocalDate d = LocalDate.now();
        c.text(Fonts.TEXT, Lang.t(DAYS[d.getDayOfWeek().getValue() - 1]) + " " + d.getDayOfMonth(), 22f, 92f, 7f, GREY);
    }

    private static final String[] TIPS = {
            "Tap the 8 Ball when you cannot decide",
            "Flap: Space works too",
            "The phone plays your music app",
            "Messages: the villagers reply. Sort of",
            "Stopwatch in Clock. Speedrun something"};

    private int tipIndex() {
        return (int) ((boot / 9f) % TIPS.length);
    }

    private boolean homeClick(float x, float y) {
        for (int i = 0; i < GRID.size(); i++) {
            float cx = 10f + CELL * (i + 0.5f);
            if (Math.abs(x - cx) < 18f && Math.abs(y - GRID_Y) < 18f) {
                launch(GRID.get(i), cx, GRID_Y);
                return true;
            }
        }
        for (int i = 0; i < DOCK.size(); i++) {
            float cx = 10f + CELL * (i + 0.5f);
            if (Math.abs(x - cx) < 18f && Math.abs(y - DOCK_Y) < 18f) {
                launch(DOCK.get(i), cx, DOCK_Y);
                return true;
            }
        }
        if (y > 28f && y < 104f && MediaSession.state().present()) {
            launch(DOCK.get(0), 10f + CELL * 0.5f, DOCK_Y);
            return true;
        }
        return false;
    }

    private void launch(Icon icon, float cx, float cy) {
        if (icon.app() == null) {
            if (host != null) {
                host.openClickGui();
            }
            return;
        }
        Sounds.menu(Sfx.OPEN);
        go(icon.app(), cx, cy);
    }

    /** Title of an app page. */
    private void header(Canvas c, String title, int bg, int ink) {
        c.rect(0f, 0f, W, H, 0f, bg);
        c.text(Fonts.DISPLAY, Lang.t(title), 12f, 36f, 17f, ink);
    }

    // ------------------------------------------------------------------ Music

    private MediaState media = MediaState.NONE;
    /** Cover page (0) or lyrics page (1), animated. */
    private boolean lyricsPage;
    private float pageT;
    /** Horizontal swipe on the cover: finger offset, release fling, and the card coming in after a skip. */
    private boolean swiping;
    private boolean swipeMoved;
    private float swipeX0;
    private float swipeY0;
    private float swipeDx;
    private float fling;
    private float flingV;
    private int pendingSkip;
    private float enter;
    private String shownTrack = "";
    /** Smoothed index of the sung line, so the lyrics glide instead of jumping. */
    private float lyricPos = -1f;

    private static final float COVER = 118f;
    private static final float COVER_Y = 50f;
    private static final float CONTROLS_Y = 252f;

    private void musicUpdate(float dt) {
        MediaSession.want();
        aquamarine.aquamarine2.client.media.MediaArtwork.update();
        media = MediaSession.state();
        LyricsService.configure(true, false);
        pageT += ((lyricsPage ? 1f : 0f) - pageT) * Math.min(1f, dt * 11f);

        // fling: the released card flies off, the track changes, the next card slides in from the other side
        if (!swiping) {
            if (pendingSkip != 0) {
                flingV += Math.signum(fling == 0f ? -pendingSkip : fling) * 2400f * dt;
                fling += flingV * dt;
                if (Math.abs(fling) > W) {
                    if (pendingSkip > 0) {
                        MediaSession.next();
                    } else {
                        MediaSession.previous();
                    }
                    enter = pendingSkip > 0 ? 1f : -1f;
                    pendingSkip = 0;
                    fling = 0f;
                    flingV = 0f;
                    swipeDx = 0f;
                }
            } else {
                swipeDx += (0f - swipeDx) * Math.min(1f, dt * 14f);
            }
        }
        enter += (0f - enter) * Math.min(1f, dt * 9f);
        String key = media.present() ? media.trackKey() : "";
        if (!key.equals(shownTrack)) {
            if (!shownTrack.isEmpty() && Math.abs(enter) < 0.05f) {
                enter = 0.6f; // the player changed track on its own: a short slide in
            }
            shownTrack = key;
            lyricPos = -1f;
        }
    }

    /** The card offset (px) of the cover right now. */
    private float coverOffset() {
        return swipeDx + fling + enter * W * 0.9f;
    }

    private void music(Canvas c) {
        header(c, "Music", 0xFF0F1012, PAPER);
        MediaState m = media;
        float cx = W * 0.5f;
        if (!m.present()) {
            record(c, cx, 118f, 52f, false);
            c.textCentered(Fonts.TEXT_BOLD, Lang.t("Nothing is playing"), cx, 196f, 10f, PAPER);
            String hint = MediaSession.supported() ? Lang.t("Play something in your music app") : MediaSession.problem();
            List<String> lines = wrap(hint == null ? "" : hint, 7.6f, W - 36f, 3);
            float ly = 212f;
            for (String l : lines) {
                c.textCentered(Fonts.TEXT, l, cx, ly, 7.6f, GREY);
                ly += 10f;
            }
            return;
        }
        long pos = m.positionNow();
        LyricsService.Result r = LyricsService.current(m);
        Lyrics lyrics = r.status() == LyricsService.Status.FOUND ? r.lyrics() : null;
        if (lyrics != null && lyrics.empty()) {
            lyrics = null;
        }
        float page = Easing.inOutCubic(Easing.clamp01(pageT));
        float off = coverOffset();
        float slide = Easing.clamp01(Math.abs(off) / W);

        // ---- cover page
        if (page < 0.995f) {
            c.pushAlpha(1f - page);
            c.pushTranslate(0f, -18f * page);
            float x = cx - COVER * 0.5f + off;
            float tilt = 1f - 0.08f * slide;
            c.pushAlpha(1f - slide * 0.85f);
            coverCard(c, x + COVER * (1f - tilt) * 0.5f, COVER_Y + COVER * (1f - tilt) * 0.5f, COVER * tilt, m);
            c.popAlpha();
            // paging dots: previous / now / next, the swipe hint
            float dy = COVER_Y + COVER + 10f;
            for (int i = -1; i <= 1; i++) {
                boolean now = i == 0;
                c.rect(cx + i * 9f - (now ? 5f : 1.6f), dy - 1.6f, now ? 10f : 3.2f, 3.2f, 1.6f, now ? PAPER : 0x40FFFFFF);
            }
            c.textCentered(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(m.title(), 10.5f, W - 28f), cx, 192f, 10.5f, PAPER);
            c.textCentered(Fonts.TEXT, Fonts.TEXT.trim(m.artist(), 8f, W - 28f), cx, 205f, 8f, GREY);
            // one line of the lyrics under the title, the full text on the next page
            if (lyrics != null && lyrics.synced()) {
                int i = lyrics.lineAt(pos);
                String line = i >= 0 ? lyrics.lines().get(i).text() : "";
                if (!line.isBlank()) {
                    c.textCentered(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(line, 7.6f, W - 26f), cx, 220f, 7.6f,
                            Colors.lerp(PAPER, Theme.accent, 0.4f));
                }
            }
            c.popTransform();
            c.popAlpha();
        }

        // ---- lyrics page
        if (page > 0.005f) {
            c.pushAlpha(page);
            c.pushTranslate(0f, 18f * (1f - page));
            lyricsPage(c, m, lyrics, r.status(), pos);
            c.popTransform();
            c.popAlpha();
        }

        // ---- progress and controls, shared by both pages
        float f = m.durationMs() > 0 ? Easing.clamp01(pos / (float) m.durationMs()) : 0f;
        float by = CONTROLS_Y - 22f;
        c.rect(18f, by, W - 36f, 2.4f, 1.2f, 0x33FFFFFF);
        c.rect(18f, by, (W - 36f) * f, 2.4f, 1.2f, PAPER);
        c.circle(18f + (W - 36f) * f, by + 1.2f, 3.2f, PAPER);
        c.text(Fonts.TEXT, time(pos), 18f, by + 10f, 6.6f, GREY);
        c.textRight(Fonts.TEXT, time(m.durationMs()), W - 18f, by + 10f, 6.6f, GREY);
        float y = CONTROLS_Y + 14f;
        c.icon(Icons.PREV, cx - 46f, y, 15f, PAPER);
        c.circle(cx, y, 18f, PAPER);
        c.icon(m.playing() ? Icons.PAUSE : Icons.PLAY, cx, y, 15f, INK);
        c.icon(Icons.NEXT, cx + 46f, y, 15f, PAPER);
        // the page switch: cover / lyrics
        float ty = H - 22f;
        Shape seg = Shape.rect(cx - 34f, ty - 8f, 68f, 16f, 8f);
        c.fill(seg, 0x16FFFFFF);
        c.rect(cx - 34f + 2f + 32f * page, ty - 6f, 32f, 12f, 6f, 0x30FFFFFF);
        c.icon(Icons.ALBUM, cx - 17f, ty, 8f, Colors.lerp(PAPER, GREY, page));
        c.icon(Icons.MUSIC, cx + 17f, ty, 8f, Colors.lerp(GREY, PAPER, page));
    }

    /** The square cover, or a spinning record when the player gives none. */
    private void coverCard(Canvas c, float x, float y, float size, MediaState m) {
        Shape card = Shape.rect(x, y, size, size, 10f);
        c.shadow(card, 16f, 0x99000000, false);
        if (aquamarine.aquamarine2.client.media.MediaArtwork.has(m.trackKey())) {
            c.artwork(card, 0xFFFFFFFF);
            c.stroke(card, 1f, 0x1FFFFFFF);
        } else {
            c.fill(card, 0xFF17181B);
            c.stroke(card, 1f, 0x14FFFFFF);
            c.pushClip(x, y, size, size);
            record(c, x + size * 0.5f, y + size * 0.5f, size * 0.42f, m.playing());
            c.popClip();
        }
    }

    private void record(Canvas c, float cx, float cy, float r, boolean playing) {
        float spin = playing ? clock * 1.6f : 0f;
        c.shadow(Shape.circle(cx, cy, r), 18f, 0xAA000000, false);
        c.circle(cx, cy, r, 0xFF050506);
        for (int i = 0; i < 6; i++) {
            c.ring(cx, cy, r * (0.38f + i * 0.1f), 0.5f, 0x1AFFFFFF);
        }
        c.arc(cx, cy, r * 0.85f, spin, spin + 0.7f, 2f, 0x26FFFFFF);
        c.arc(cx, cy, r * 0.65f, spin + 3.1f, spin + 3.6f, 1.6f, 0x1AFFFFFF);
        c.circle(cx, cy, r * 0.29f, Theme.accent);
        c.circle(cx, cy, 2.4f, 0xFF050506);
    }

    /** The lyrics, the sung line in the middle and lit, the others fading towards the edges. */
    private void lyricsPage(Canvas c, MediaState m, Lyrics lyrics, LyricsService.Status status, long pos) {
        float cx = W * 0.5f;
        float top = 50f;
        float bottom = CONTROLS_Y - 36f;
        // small now-playing row
        float art = 26f;
        Shape mini = Shape.rect(14f, top, art, art, 5f);
        if (aquamarine.aquamarine2.client.media.MediaArtwork.has(m.trackKey())) {
            c.artwork(mini, 0xFFFFFFFF);
        } else {
            c.fill(mini, 0xFF1A1B1F);
            c.icon(Icons.MUSIC, 14f + art * 0.5f, top + art * 0.5f, 10f, GREY);
        }
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(m.title(), 8.6f, W - 60f), 48f, top + 8f, 8.6f, PAPER);
        c.text(Fonts.TEXT, Fonts.TEXT.trim(m.artist(), 7f, W - 60f), 48f, top + 19f, 7f, GREY);
        float y0 = top + art + 10f;
        if (lyrics == null) {
            String text = status == LyricsService.Status.LOADING ? Lang.t("Looking for the lyrics…")
                    : status == LyricsService.Status.INSTRUMENTAL ? Lang.t("Instrumental") : Lang.t("No lyrics for this track");
            c.textCentered(Fonts.TEXT, text, cx, (y0 + bottom) * 0.5f, 8f, GREY);
            return;
        }
        float size = 9f;
        float lh = 12.5f;
        List<List<String>> wrapped = wrapLyrics(lyrics, size, W - 28f);
        List<Lyrics.Line> lines = lyrics.lines();
        float mid = (y0 + bottom) * 0.5f;
        int cur = lyrics.synced() ? lyrics.lineAt(pos) : -1;
        float target;
        if (lyrics.synced()) {
            target = cur < 0 ? 0f : lyricRowStart[cur] + wrapped.get(cur).size() * 0.5f;
        } else {
            lyricsScroll = Math.max(0, Math.min(lyricsScroll, lyricRowStart[lines.size()] - 2));
            target = lyricsScroll + (mid - y0) / lh;
        }
        if (lyricPos < -0.5f) {
            lyricPos = target;
        }
        lyricPos += (target - lyricPos) * 0.14f;
        float half = (bottom - y0) * 0.5f;
        c.pushClip(0f, y0, W, bottom - y0);
        for (int i = 0; i < lines.size(); i++) {
            float y = mid + (lyricRowStart[i] - lyricPos) * lh;
            List<String> rs = wrapped.get(i);
            float h = rs.size() * lh;
            if (y + h < y0 - lh || y > bottom + lh) {
                continue;
            }
            float dist = Math.abs(y + h * 0.5f - mid) / half;
            float fade = 1f - Easing.clamp01((dist - 0.45f) / 0.55f);
            boolean now = i == cur;
            int color = now ? PAPER : Colors.alpha(GREY, 0.75f);
            float ry = y + lh * 0.5f;
            c.pushAlpha(fade);
            for (String row : rs) {
                c.text(now ? Fonts.TEXT_BOLD : Fonts.TEXT, row, 14f, ry, size, color);
                ry += lh;
            }
            c.popAlpha();
        }
        c.popClip();
    }

    private Lyrics wrappedFor;
    private List<List<String>> wrappedLines = List.of();
    private int[] lyricRowStart = new int[1];

    /** Rows of every lyric line (up to two each), and where each line starts, cached per lyrics. */
    private List<List<String>> wrapLyrics(Lyrics lyrics, float size, float width) {
        if (lyrics != wrappedFor) {
            wrappedFor = lyrics;
            List<List<String>> out = new ArrayList<>();
            int[] start = new int[lyrics.lines().size() + 1];
            int row = 0;
            for (int i = 0; i < lyrics.lines().size(); i++) {
                Lyrics.Line line = lyrics.lines().get(i);
                List<String> rs = line.gap() ? List.of("\u2022  \u2022  \u2022") : wrap(line.text(), size, width, 2);
                if (rs.isEmpty()) {
                    rs = List.of("");
                }
                out.add(rs);
                start[i] = row;
                row += rs.size();
            }
            start[lyrics.lines().size()] = row;
            wrappedLines = out;
            lyricRowStart = start;
            lyricPos = -1f;
        }
        return wrappedLines;
    }

    /** Scroll of unsynced lyrics, in lines (mouse wheel). */
    private int lyricsScroll;

    private static String time(long ms) {
        long s = Math.max(0L, ms / 1000L);
        return s / 60 + ":" + String.format("%02d", s % 60);
    }

    private boolean musicClick(float x, float y) {
        if (!media.present()) {
            return false;
        }
        float cx = W * 0.5f;
        float cyBtn = CONTROLS_Y + 14f;
        if (Math.abs(y - cyBtn) <= 20f) {
            if (Math.abs(x - (cx - 46f)) < 20f) {
                skip(-1);
            } else if (Math.abs(x - cx) < 22f) {
                MediaSession.togglePlay();
            } else if (Math.abs(x - (cx + 46f)) < 20f) {
                skip(1);
            } else {
                return false;
            }
            return true;
        }
        if (Math.abs(y - (H - 22f)) <= 11f && Math.abs(x - cx) <= 36f) {
            lyricsPage = x > cx;
            return true;
        }
        // anything else on the page starts a swipe (a tap flips cover / lyrics on release)
        if (y > 44f && y < CONTROLS_Y - 26f) {
            swiping = true;
            swipeMoved = false;
            swipeX0 = x;
            swipeY0 = y;
            return true;
        }
        return false;
    }

    /** Skips with the card animation, as a swipe would. */
    private void skip(int dir) {
        if (lyricsPage) {
            if (dir > 0) {
                MediaSession.next();
            } else {
                MediaSession.previous();
            }
            return;
        }
        pendingSkip = dir;
        flingV = -dir * 600f;
    }

    /** The pointer moved with the button held. */
    void drag(float x, float y) {
        if (app != App.MUSIC || !swiping) {
            return;
        }
        float dx = x - swipeX0;
        float dy = y - swipeY0;
        if (!swipeMoved && Math.hypot(dx, dy) > 4f) {
            swipeMoved = true;
        }
        if (!lyricsPage) {
            swipeDx = dx;
        } else if (Math.abs(dy) > Math.abs(dx)) {
            // on the lyrics page a vertical drag reads back through unsynced text
            lyricsScroll = Math.max(0, (int) (-dy / 13f));
        }
    }

    /** The button was let go. */
    void release(float x, float y) {
        if (app != App.MUSIC || !swiping) {
            return;
        }
        swiping = false;
        float dx = x - swipeX0;
        if (!swipeMoved) {
            lyricsPage = !lyricsPage;
            return;
        }
        if (Math.abs(dx) > 38f && Math.abs(dx) > Math.abs(y - swipeY0)) {
            // left: next, right: previous, as every player does it
            pendingSkip = dx < 0f ? 1 : -1;
            fling = swipeDx;
            swipeDx = 0f;
            flingV = Math.signum(dx) * 500f;
            Sounds.menu(Sfx.TICK);
        }
    }

    // ------------------------------------------------------------------ Flap

    private static final float GRAVITY = 520f;
    private static final float FLAP_V = -168f;
    private static final float GAP = 78f;
    private static final float PIPE_W = 26f;
    private float birdY;
    private float birdV;
    private boolean flapStarted;
    private boolean flapDead;
    private float flapDeadAge;
    private int flapScore;
    private static int flapBest;
    private final float[] pipeX = new float[3];
    private final float[] pipeGap = new float[3];
    private final boolean[] pipePassed = new boolean[3];
    private float ground;

    private void flapReset() {
        birdY = H * 0.45f;
        birdV = 0f;
        flapStarted = false;
        flapDead = false;
        flapScore = 0;
        for (int i = 0; i < 3; i++) {
            pipeX[i] = W + 40f + i * 96f;
            pipeGap[i] = randomGap();
            pipePassed[i] = false;
        }
    }

    private static float randomGap() {
        return 80f + ThreadLocalRandom.current().nextFloat() * (H - 190f);
    }

    private void flapTap() {
        if (flapDead) {
            if (flapDeadAge > 0.5f) {
                flapReset();
            }
            return;
        }
        flapStarted = true;
        birdV = FLAP_V;
        Sounds.menu(Sfx.TICK);
    }

    private void flapUpdate(float dt) {
        ground += dt * (flapDead ? 0f : 70f);
        if (flapDead) {
            flapDeadAge += dt;
            birdV += GRAVITY * dt;
            birdY = Math.min(H - 30f, birdY + birdV * dt);
            return;
        }
        if (!flapStarted) {
            birdY = H * 0.45f + (float) Math.sin(clock * 3f) * 4f;
            return;
        }
        float step = Math.min(dt, 1f / 30f);
        birdV += GRAVITY * step;
        birdY += birdV * step;
        float bx = 52f;
        for (int i = 0; i < 3; i++) {
            pipeX[i] -= 70f * step;
            if (pipeX[i] < -PIPE_W) {
                float max = Math.max(pipeX[0], Math.max(pipeX[1], pipeX[2]));
                pipeX[i] = max + 96f;
                pipeGap[i] = randomGap();
                pipePassed[i] = false;
            }
            if (!pipePassed[i] && pipeX[i] + PIPE_W < bx - 6f) {
                pipePassed[i] = true;
                flapScore++;
                flapBest = Math.max(flapBest, flapScore);
            }
            boolean inX = bx + 6f > pipeX[i] && bx - 6f < pipeX[i] + PIPE_W;
            boolean inGap = birdY - 6f > pipeGap[i] - GAP * 0.5f && birdY + 6f < pipeGap[i] + GAP * 0.5f;
            if (inX && !inGap) {
                die();
            }
        }
        if (birdY > H - 30f || birdY < 22f) {
            die();
        }
    }

    private void die() {
        if (!flapDead) {
            flapDead = true;
            flapDeadAge = 0f;
            vibrate = 0.6f;
            Sounds.menu(Sfx.SWITCH_OFF);
        }
    }

    private void flap(Canvas c) {
        c.rect(0f, 0f, W, H, 0f, PAPER);
        // sketchy clouds
        for (int i = 0; i < 3; i++) {
            float x = ((i * 77f - ground * 0.3f) % (W + 60f) + W + 60f) % (W + 60f) - 30f;
            float y = 60f + i * 38f;
            c.stroke(Shape.rect(x, y, 34f, 12f, 6f), 0.9f, 0x55000000);
        }
        for (int i = 0; i < 3; i++) {
            float x = pipeX[i];
            float top = pipeGap[i] - GAP * 0.5f;
            float bot = pipeGap[i] + GAP * 0.5f;
            pipe(c, x, -4f, top + 4f, true);
            pipe(c, x, bot, H - 26f - bot, false);
        }
        // ground: a hatched strip
        c.rect(0f, H - 26f, W, 26f, 0f, 0xFFE2E2DD);
        c.line(0f, H - 26f, W, H - 26f, 1.4f, INK);
        for (int i = 0; i < 16; i++) {
            float x = ((i * 14f - ground) % W + W) % W;
            c.line(x, H - 22f, x - 8f, H - 6f, 0.8f, 0x66000000);
        }
        // the bird, in ink: a round body, an eye, a beak and a wing that flaps
        float bx = 52f;
        float tilt = Math.max(-0.5f, Math.min(1.2f, birdV / 300f));
        c.circle(bx, birdY, 8f, 0xFFFFFFFF);
        c.ring(bx, birdY, 8f, 1.6f, INK);
        c.circle(bx + 3f, birdY - 2.5f, 1.6f, INK);
        float wing = (float) Math.sin(clock * 22f) * (flapDead ? 0f : 3f);
        c.line(bx - 6f, birdY + 1f, bx - 1f, birdY + 1f + wing, 1.6f, INK);
        c.triangle(bx + 7f, birdY - 1.5f + tilt, 6f, 4f, 0.5f, INK);
        c.textCentered(Fonts.DISPLAY, Integer.toString(flapScore), W * 0.5f, 52f, 26f, INK);
        if (!flapStarted && !flapDead) {
            c.textCentered(Fonts.TEXT_BOLD, Lang.t("Tap to fly"), W * 0.5f, H * 0.62f, 9f, INK);
            c.textCentered(Fonts.TEXT, Lang.t("Best") + ": " + flapBest, W * 0.5f, H * 0.62f + 13f, 7.5f, DIM);
        }
        if (flapDead) {
            float a = Easing.clamp01(flapDeadAge / 0.3f);
            c.pushAlpha(a);
            Shape card = Shape.rect(28f, H * 0.36f, W - 56f, 70f, 12f);
            c.fill(card, 0xFFFFFFFF);
            c.stroke(card, 1.4f, INK);
            c.textCentered(Fonts.DISPLAY, Lang.t("Game over"), W * 0.5f, H * 0.36f + 20f, 13f, INK);
            c.textCentered(Fonts.TEXT, Lang.t("Score") + " " + flapScore + "   " + Lang.t("Best") + " " + flapBest, W * 0.5f, H * 0.36f + 38f, 8f, DIM);
            c.textCentered(Fonts.TEXT_BOLD, Lang.t("Tap to retry"), W * 0.5f, H * 0.36f + 55f, 8f, INK);
            c.popAlpha();
        }
    }

    private static void pipe(Canvas c, float x, float y, float h, boolean top) {
        if (h <= 0f) {
            return;
        }
        c.rect(x, y, PIPE_W, h, 0f, 0xFFFFFFFF);
        c.stroke(Shape.rect(x, y, PIPE_W, h), 1.4f, INK);
        for (float k = 6f; k < PIPE_W - 3f; k += 6f) {
            c.line(x + k, y + 2f, x + k, y + h - 2f, 0.6f, 0x33000000);
        }
        float lipY = top ? y + h - 9f : y;
        c.rect(x - 3f, lipY, PIPE_W + 6f, 9f, 1.5f, 0xFFFFFFFF);
        c.stroke(Shape.rect(x - 3f, lipY, PIPE_W + 6f, 9f, 1.5f), 1.4f, INK);
    }

    // ------------------------------------------------------------------ Clock

    private boolean watchRunning;
    private long watchMs;

    private void clockApp(Canvas c) {
        header(c, "Clock", 0xFF0F1012, PAPER);
        float cx = W * 0.5f;
        float cy = 124f;
        float r = 62f;
        c.circle(cx, cy, r, PAPER);
        c.ring(cx, cy, r, 1.6f, INK);
        for (int i = 0; i < 60; i++) {
            double a = i / 60.0 * Math.PI * 2.0;
            float l = i % 5 == 0 ? 7f : 3f;
            float sx = (float) Math.sin(a);
            float sy = (float) -Math.cos(a);
            c.line(cx + sx * (r - 4f - l), cy + sy * (r - 4f - l), cx + sx * (r - 4f), cy + sy * (r - 4f), i % 5 == 0 ? 1.6f : 0.7f, INK);
        }
        LocalTime now = LocalTime.now();
        double sec = now.getSecond() + now.getNano() / 1.0e9;
        double min = now.getMinute() + sec / 60.0;
        double hour = now.getHour() % 12 + min / 60.0;
        hand(c, cx, cy, hour / 12.0, r * 0.5f, 3.2f, INK);
        hand(c, cx, cy, min / 60.0, r * 0.74f, 2.2f, INK);
        hand(c, cx, cy, sec / 60.0, r * 0.82f, 1f, Theme.accent);
        c.circle(cx, cy, 3.2f, INK);
        c.circle(cx, cy, 1.4f, Theme.accent);

        c.textCentered(Fonts.TEXT_BOLD, Lang.t("Stopwatch"), cx, 210f, 8f, GREY);
        long ms = watchMs;
        String t = String.format("%02d:%02d.%d", ms / 60000, (ms / 1000) % 60, (ms / 100) % 10);
        c.textCentered(Fonts.DISPLAY, t, cx, 234f, 24f, PAPER);
        button(c, cx - 38f, 272f, watchRunning ? Lang.t("Stop") : Lang.t("Start"), watchRunning);
        button(c, cx + 38f, 272f, Lang.t("Reset"), false);
    }

    private static void hand(Canvas c, float cx, float cy, double turn, float len, float w, int color) {
        double a = turn * Math.PI * 2.0;
        float sx = (float) Math.sin(a);
        float sy = (float) -Math.cos(a);
        c.line(cx - sx * 6f, cy - sy * 6f, cx + sx * len, cy + sy * len, w, color);
    }

    private static void button(Canvas c, float cx, float cy, String label, boolean on) {
        Shape s = Shape.rect(cx - 32f, cy - 13f, 64f, 26f, 13f);
        c.fill(s, on ? Theme.accent : CARD);
        c.stroke(s, 0.8f, on ? 0 : LINE);
        c.textCentered(Fonts.TEXT_BOLD, label, cx, cy, 8.4f, on ? INK : PAPER);
    }

    private boolean clockClick(float x, float y) {
        if (Math.abs(y - 272f) > 15f) {
            return false;
        }
        if (Math.abs(x - (W * 0.5f - 38f)) < 33f) {
            watchRunning = !watchRunning;
            return true;
        }
        if (Math.abs(x - (W * 0.5f + 38f)) < 33f) {
            watchRunning = false;
            watchMs = 0L;
            return true;
        }
        return false;
    }

    // ------------------------------------------------------------------ Messages

    private record Persona(String name, String[] lines) {
    }

    private record Bubble(boolean mine, String text) {
    }

    private static final List<Persona> PEOPLE = List.of(
            new Persona("Steve", new String[]{
                    "yo. you online?",
                    "found 3 diamonds. lost them in lava. 10/10 day",
                    "why does my house look like a box. it is a box",
                    "do you think chickens know they are chickens",
                    "brb, punching a tree",
                    "ok but have you tried sleeping. skips the night"}),
            new Persona("Creeper", new String[]{
                    "hiii",
                    "can i come closer",
                    "i just want a hug :(",
                    "sssss... sorry, hiccups",
                    "why does everyone run from me",
                    "nice house. would be a shame if..."}),
            new Persona("Villager", new String[]{
                    "Hmm.",
                    "Hrmm? Hmm!",
                    "Hmmmm... emerald?",
                    "Hm. Hm hm.",
                    "Huh.",
                    "Hrrm. (he means it)"}),
            new Persona("Enderman", new String[]{
                    "do not look at me",
                    "i took a block from your house. it was a nice block",
                    "is it raining. please say no",
                    "...",
                    "i am behind you. no, the other way",
                    "pumpkin hat? rude"}));
    private static final String[] REPLIES = {
            "lol", "same", "no way", "who is this", "ok", "on my way", "bruh", "send coords", "sounds fake", "haha what"};

    private static int personIndex = -1;
    private static final List<Bubble> thread = new ArrayList<>();
    private static int lineIndex;
    private float typing = -1f;
    private int replyA;
    private int replyB = 1;

    private void chatOpened() {
        if (personIndex < 0) {
            personIndex = ThreadLocalRandom.current().nextInt(PEOPLE.size());
        }
        if (thread.isEmpty()) {
            typing = 1.1f;
        }
        pickReplies();
    }

    private void pickReplies() {
        replyA = ThreadLocalRandom.current().nextInt(REPLIES.length);
        do {
            replyB = ThreadLocalRandom.current().nextInt(REPLIES.length);
        } while (replyB == replyA);
    }

    private void chatUpdate(float dt) {
        if (typing >= 0f) {
            typing -= dt;
            if (typing < 0f) {
                Persona p = PEOPLE.get(Math.max(0, personIndex));
                thread.add(new Bubble(false, p.lines()[lineIndex % p.lines().length]));
                lineIndex++;
                scroll = 0f;
                Sounds.menu(Sfx.NOTIFY);
                if (thread.size() > 30) {
                    thread.remove(0);
                }
            }
        }
    }

    private void chat(Canvas c) {
        c.rect(0f, 0f, W, H, 0f, 0xFF0F1012);
        Persona p = PEOPLE.get(Math.max(0, personIndex));
        c.rect(0f, 0f, W, 50f, 0f, 0xFF17181B);
        c.line(0f, 50f, W, 50f, 0.6f, LINE);
        c.circle(W * 0.5f, 31f, 9f, PAPER);
        c.textCentered(Fonts.TEXT_BOLD, p.name().substring(0, 1), W * 0.5f, 31f, 9f, INK);
        c.textCentered(Fonts.TEXT, Lang.t(p.name()), W * 0.5f, 45f, 6.6f, GREY);
        // bubbles from the bottom up
        float bottom = H - 50f + scroll;
        c.pushClip(0f, 52f, W, H - 102f);
        float y = bottom;
        if (typing >= 0f) {
            Shape b = Shape.rect(10f, y - 20f, 34f, 18f, 9f);
            c.fill(b, 0xFF26282C);
            for (int i = 0; i < 3; i++) {
                float a = 0.4f + 0.6f * (0.5f + 0.5f * (float) Math.sin(clock * 8f - i * 0.9f));
                c.circle(19f + i * 8f, y - 11f, 2f, Colors.alpha(PAPER, a));
            }
            y -= 26f;
        }
        for (int i = thread.size() - 1; i >= 0 && y > 40f; i--) {
            Bubble b = thread.get(i);
            List<String> lines = wrap(Lang.t(b.text()), 7.8f, W * 0.62f, 4);
            float tw = 0f;
            for (String l : lines) {
                tw = Math.max(tw, Fonts.TEXT.width(l, 7.8f));
            }
            float bh = 9f + lines.size() * 10f;
            float bw = tw + 16f;
            float bx = b.mine() ? W - 10f - bw : 10f;
            y -= bh;
            Shape s = Shape.rect(bx, y, bw, bh, 9f);
            c.fill(s, b.mine() ? PAPER : 0xFF26282C);
            float ly = y + 9.5f;
            for (String l : lines) {
                c.text(Fonts.TEXT, l, bx + 8f, ly, 7.8f, b.mine() ? INK : PAPER);
                ly += 10f;
            }
            y -= 6f;
        }
        c.popClip();
        // reply chips
        c.line(0f, H - 46f, W, H - 46f, 0.6f, LINE);
        chip(c, 10f, H - 36f, Lang.t(REPLIES[replyA]));
        chip(c, W * 0.5f + 2f, H - 36f, Lang.t(REPLIES[replyB]));
    }

    private static void chip(Canvas c, float x, float y, String text) {
        Shape s = Shape.rect(x, y, W * 0.5f - 12f, 24f, 12f);
        c.fill(s, CARD);
        c.stroke(s, 0.8f, 0x33FFFFFF);
        c.textCentered(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(text, 7.8f, W * 0.5f - 22f), x + (W * 0.5f - 12f) * 0.5f, y + 12f, 7.8f, PAPER);
    }

    private boolean chatClick(float x, float y) {
        if (y < H - 38f || y > H - 10f || typing >= 0f) {
            return false;
        }
        String text = x < W * 0.5f ? REPLIES[replyA] : REPLIES[replyB];
        thread.add(new Bubble(true, text));
        scroll = 0f;
        typing = 0.8f + ThreadLocalRandom.current().nextFloat() * 1.1f;
        pickReplies();
        return true;
    }

    // ------------------------------------------------------------------ 8 Ball

    private static final String[] ANSWERS = {
            "Yes", "No", "Ask again later", "Definitely", "Do not count on it", "Without a doubt",
            "Better not tell you now", "Most likely", "Very doubtful", "Mine first", "The creeper says yes",
            "Go to bed", "Only on Tuesday", "Signs point to diamonds"};
    private float ballShake;
    private int answer = -1;

    private void ball(Canvas c) {
        header(c, "8 Ball", 0xFF0F1012, PAPER);
        float shake = ballShake > 0f ? (float) Math.sin(clock * 60f) * 5f * ballShake : 0f;
        float cx = W * 0.5f + shake;
        float cy = 148f;
        c.shadow(Shape.circle(cx, cy + 6f, 56f), 20f, 0xCC000000, false);
        c.circle(cx, cy, 58f, 0xFF050506);
        c.ring(cx, cy, 58f, 1.4f, 0x33FFFFFF);
        c.shadow(Shape.circle(cx - 22f, cy - 26f, 12f), 22f, 0x40FFFFFF, false);
        c.circle(cx, cy, 26f, 0xFF111216);
        c.ring(cx, cy, 26f, 1.2f, 0x22FFFFFF);
        if (answer < 0 || ballShake > 0f) {
            c.textCentered(Fonts.DISPLAY, "8", cx, cy, 30f, PAPER);
        } else {
            float a = Easing.clamp01(1f - ballShake);
            c.pushAlpha(a);
            c.triangle(cx - 20f, cy - 15f, 40f, 30f, 3f, Colors.lerp(Theme.accent, 0xFF000000, 0.35f));
            List<String> lines = wrap(Lang.t(ANSWERS[answer]), 6.6f, 34f, 3);
            float ly = cy - 8f + (3 - lines.size()) * 3.5f;
            for (String l : lines) {
                c.textCentered(Fonts.TEXT_BOLD, l, cx, ly, 6.6f, PAPER);
                ly += 7.6f;
            }
            c.popAlpha();
        }
        c.textCentered(Fonts.TEXT, Lang.t("Ask a question, then tap the ball"), W * 0.5f, 240f, 7.6f, GREY);
    }

    private boolean ballClick(float x, float y) {
        if (Math.hypot(x - W * 0.5f, y - 148f) > 62f) {
            return false;
        }
        ballShake = 0.8f;
        int next;
        do {
            next = ThreadLocalRandom.current().nextInt(ANSWERS.length);
        } while (next == answer);
        answer = next;
        vibrate = 0.4f;
        return true;
    }

    // ------------------------------------------------------------------ lists: contacts, settings

    private float scroll;
    private static final float LIST_Y = 54f;
    private static final float ROW = 30f;

    private void listRow(Canvas c, int i, String label, int icon, String right, boolean on, boolean toggle) {
        float y = LIST_Y + i * ROW - scroll;
        if (y < 30f || y > H) {
            return;
        }
        boolean hover = py > y && py < y + ROW && px >= 0f;
        if (hover) {
            c.rect(6f, y + 1f, W - 12f, ROW - 2f, 8f, 0x14FFFFFF);
        }
        c.rect(12f, y + 7f, 16f, 16f, 4.5f, toggle ? CARD : PAPER);
        c.icon(icon, 20f, y + 15f, 10f, toggle ? PAPER : INK);
        c.text(Fonts.TEXT_BOLD, Fonts.TEXT_BOLD.trim(label, 8.2f, W - 90f), 36f, y + 15f, 8.2f, PAPER);
        if (toggle) {
            float tx = W - 38f;
            Shape track = Shape.rect(tx, y + 8f, 26f, 14f, 7f);
            c.fill(track, on ? Theme.accent : 0xFF2C2E33);
            c.circle(on ? tx + 19f : tx + 7f, y + 15f, 5.4f, PAPER);
        } else if (on) {
            c.icon(Icons.CHECK, W - 20f, y + 15f, 10f, Theme.accent);
        } else if (right != null) {
            c.textRight(Fonts.TEXT, right, W - 14f, y + 15f, 7f, GREY);
        }
        c.line(36f, y + ROW, W - 10f, y + ROW, 0.5f, LINE);
    }

    private int rowAt(float y) {
        int i = (int) Math.floor((y - LIST_Y + scroll) / ROW);
        return y < LIST_Y ? -1 : i;
    }

    private void contacts(Canvas c) {
        header(c, "Contacts", 0xFF0F1012, PAPER);
        List<Entry> rows = host == null ? List.of() : host.contacts();
        clampScroll(rows.size());
        c.pushClip(0f, 46f, W, H - 46f);
        for (int i = 0; i < rows.size(); i++) {
            Entry e = rows.get(i);
            listRow(c, i, e.label(), e.icon(), null, e.checked(), false);
        }
        c.popClip();
    }

    private boolean contactsClick(float x, float y) {
        List<Entry> rows = host == null ? List.of() : host.contacts();
        int i = rowAt(y);
        if (i >= 0 && i < rows.size() && rows.get(i).action() != null) {
            rows.get(i).action().run();
            return true;
        }
        return false;
    }

    private record Toggle(String label, int icon, BoolSetting setting) {
    }

    private List<Toggle> toggles() {
        MainMenu m = MainMenu.get();
        if (m == null) {
            return List.of();
        }
        return List.of(
                new Toggle("Phone notifications", Icons.BELL, m.notifications),
                new Toggle("Notification sound", Icons.MUSIC, m.notificationSound),
                new Toggle("Intro every time", Icons.PLAY, m.fullIntro),
                new Toggle("Loading screens", Icons.REFRESH, m.loaders),
                new Toggle("Custom menus", Icons.LAYOUT, m.skin));
    }

    private void settings(Canvas c) {
        header(c, "Settings", 0xFF0F1012, PAPER);
        List<Toggle> list = toggles();
        clampScroll(list.size());
        c.pushClip(0f, 46f, W, H - 46f);
        for (int i = 0; i < list.size(); i++) {
            Toggle t = list.get(i);
            listRow(c, i, Lang.t(t.label()), t.icon(), null, t.setting().isEnabled(), true);
        }
        c.popClip();
    }

    private boolean settingsClick(float x, float y) {
        List<Toggle> list = toggles();
        int i = rowAt(y);
        if (i >= 0 && i < list.size()) {
            list.get(i).setting().toggle();
            ModuleManager.save();
            Sounds.menu(list.get(i).setting().isEnabled() ? Sfx.SWITCH_ON : Sfx.SWITCH_OFF);
            return true;
        }
        return false;
    }

    private void clampScroll(int rows) {
        float max = Math.max(0f, rows * ROW - (H - LIST_Y - 10f));
        scroll = Math.max(0f, Math.min(max, scroll));
    }

    // ------------------------------------------------------------------ helpers

    private static final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
    private static final String[] MONTHS = {"January", "February", "March", "April", "May", "June", "July", "August",
            "September", "October", "November", "December"};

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
}
