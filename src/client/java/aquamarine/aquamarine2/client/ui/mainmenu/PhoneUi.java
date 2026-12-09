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
import aquamarine.aquamarine2.client.ui.anim.Easing;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * What the phone in the main menu shows: the boot, our logo as a little character that lives on the screen (it
 * breathes, blinks and follows the cursor with its eyes), the status bar and, now and then, a notification sliding in
 * from the top. Drawn by the interface renderer into the texture the 3D display samples.
 */
final class PhoneUi {
    static final float W = 160f;
    static final float H = 200f;

    private record Note(String title, String body, int icon, int iconColor, String link) {
    }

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
    private int shown;
    private Note note;
    private float noteAge;
    private float vibrate;
    private int lastPool = -1;
    private float blinkIn = 2.5f;
    private float blink = -1f;
    private float lookX;
    private float lookY;
    private float bounce;
    private final List<Integer> recent = new ArrayList<>();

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

    /** The phone was clicked: the character hops. */
    void poke() {
        if (boot > 0.9f) {
            bounce = 1f;
        }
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
        if (allowed && note == null && nextNote >= 0f && boot >= nextNote) {
            post();
        }
        // eyes: the cursor, or the notification while it is there
        float tx = targetLookX;
        float ty = targetLookY;
        if (note != null && noteAge < 4.2f) {
            tx = 0f;
            ty = -1f;
        }
        float k = 1f - (float) Math.exp(-dt * 7f);
        lookX += (tx - lookX) * k;
        lookY += (ty - lookY) * k;
        blinkIn -= dt;
        if (blink >= 0f) {
            blink += dt;
            if (blink > 0.16f) {
                blink = -1f;
            }
        } else if (blinkIn <= 0f) {
            blink = 0f;
            blinkIn = 2.2f + ThreadLocalRandom.current().nextFloat() * 3.8f;
        }
        bounce = Math.max(0f, bounce - dt * 1.8f);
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
        // wallpaper: deep, slightly tinted, lighter where the character stands
        int top = Colors.lerp(0xFF0B0D12, accent, 0.22f);
        int bottom = Colors.lerp(0xFF05060A, accent2, 0.08f);
        c.gradientV(Shape.rect(0f, 0f, W, H), top, bottom);
        float pulse = 0.5f + 0.5f * (float) Math.sin(clock * 1.4f);
        c.shadow(Shape.circle(W * 0.5f, 92f, 34f), 46f, Colors.withAlpha(accent, (int) (70 + 30 * pulse)), false);
        c.shadow(Shape.circle(W * 0.5f + 18f, 70f, 16f), 40f, Colors.withAlpha(accent2, 46), false);

        float logoIn = Easing.clamp01((boot - 0.12f) / 0.75f);
        float statusIn = Easing.clamp01((boot - 1.0f) / 0.45f);
        float noteDim = note != null ? smoothBump(noteAge, 0.3f, 4.2f, 0.5f) : 0f;

        // the character
        if (logoIn > 0f) {
            float pop = Easing.outBack(logoIn);
            float breathe = 1f + 0.025f * (float) Math.sin(clock * 2.1f);
            float hop = (float) Math.sin(Math.min(1f, (1f - bounce)) * Math.PI) * bounce * 7f;
            float cx = W * 0.5f + lookX * 2.5f;
            float cy = 92f - hop + (float) Math.sin(clock * 1.05f) * 1.6f + lookY * 1.5f;
            float size = 86f * pop * breathe;
            float angle = (float) Math.sin(clock * 0.8f) * 0.06f + lookX * 0.05f;
            c.pushAlpha(Math.min(1f, logoIn * 2f) * (1f - noteDim * 0.35f));
            // cartoon outline: the mark in ink, nudged around, then the mark itself on top
            int ink = 0xFF07080C;
            float o = 2.4f * pop;
            for (int i = 0; i < 8; i++) {
                double a = i * Math.PI / 4.0;
                c.icon(Icons.LOGO, cx + (float) Math.cos(a) * o, cy + (float) Math.sin(a) * o + 1.2f, size, angle, ink);
            }
            c.icon(Icons.LOGO, cx, cy + 3.2f, size, angle, Colors.withAlpha(accent, 120));
            c.icon(Icons.LOGO, cx, cy, size, angle, 0xFFF4F6FA);
            // eyes peeking from the hole in the middle
            float eyeIn = Easing.clamp01((boot - 0.55f) / 0.35f);
            if (eyeIn > 0f) {
                float open = blink >= 0f ? Math.abs(blink / 0.08f - 1f) : 1f;
                open = Math.max(0.12f, open) * Easing.outBack(eyeIn);
                float ex = 6.2f * pop;
                float ew = 6.4f * pop;
                float eh = 8.6f * pop * open;
                for (int side = -1; side <= 1; side += 2) {
                    float x = cx + side * ex + lookX * 1.2f;
                    float y = cy + 0.5f + lookY * 1.2f;
                    c.rect(x - ew * 0.5f, y - eh * 0.5f, ew, eh, Math.min(ew, eh) * 0.5f, 0xFFF4F6FA);
                    if (open > 0.4f) {
                        float pr = 1.75f * pop;
                        float px = x + lookX * 1.5f;
                        float py = y + lookY * 2.2f;
                        c.circle(px, py, pr, ink);
                        c.circle(px - pr * 0.35f, py - pr * 0.4f, pr * 0.35f, 0xCCFFFFFF);
                    }
                }
            }
            c.popAlpha();
        }

        // wordmark, letter by letter
        float wordIn = Easing.clamp01((boot - 0.5f) / 0.7f);
        if (wordIn > 0f) {
            String word = "aquamarine";
            float size = 12.5f;
            float w = Fonts.BRAND.width(word, size);
            float x = (W - w) * 0.5f;
            for (int i = 0; i < word.length(); i++) {
                String ch = word.substring(i, i + 1);
                float t = Easing.clamp01(wordIn * 1.6f - i * 0.06f);
                if (t > 0f) {
                    float y = 152f + (1f - Easing.outCubic(t)) * 5f;
                    c.text(Fonts.BRAND, ch, x, y, size, Colors.alpha(0xFFF4F6FA, t * (1f - noteDim * 0.4f)));
                }
                x += Fonts.BRAND.width(ch, size);
            }
            c.textCentered(Fonts.TEXT, "1.21.11", W * 0.5f, 166f, 7.5f, Colors.alpha(0xFF9AA0AA, wordIn * 0.8f));
        }

        // status bar and soft keys
        if (statusIn > 0f) {
            c.pushAlpha(statusIn);
            LocalTime now = LocalTime.now();
            String time = String.format("%02d:%02d", now.getHour(), now.getMinute());
            c.text(Fonts.TEXT_BOLD, time, 9f, 10f, 8.5f, 0xFFF4F6FA);
            // signal
            float sx = W - 46f;
            for (int i = 0; i < 4; i++) {
                float bh = 2.5f + i * 1.6f;
                c.rect(sx + i * 3.6f, 13.5f - bh, 2.4f, bh, 0.8f, 0xFFF4F6FA);
            }
            // battery
            float bx = W - 25f;
            c.stroke(Shape.rect(bx, 6.5f, 14f, 7f, 2f), 1f, 0xCCF4F6FA);
            c.rect(bx + 14.6f, 8.6f, 1.4f, 2.8f, 0.6f, 0xCCF4F6FA);
            c.rect(bx + 1.6f, 8.1f, 10.8f * (0.62f + 0.05f * (float) Math.sin(clock * 0.05f)), 3.8f, 1f, 0xFFF4F6FA);
            c.text(Fonts.TEXT, Lang.t("Menu"), 9f, H - 9f, 7.5f, 0xAAF4F6FA);
            c.textRight(Fonts.TEXT, Lang.t("Contacts"), W - 9f, H - 9f, 7.5f, 0xAAF4F6FA);
            c.circle(W * 0.5f, H - 9f, 1.6f, 0x88F4F6FA);
            c.popAlpha();
        }

        if (note != null) {
            paintNote(c);
        }

        // the backlight coming on: a white flash that settles
        if (boot < 0.4f) {
            float f = 1f - boot / 0.4f;
            c.rect(0f, 0f, W, H, 0f, Colors.alpha(0xFFFFFFFF, f * f * 0.85f));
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
