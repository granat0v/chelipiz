package zombie.client.util;

import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import zombie.client.module.impl.visual.NameProtect;

/**
 * The text pipeline of {@link NameProtect}: replaces your real name with the chosen one (colored,
 * optionally as an animated gradient) and masks passwords in auth commands. Everything that draws
 * text — vanilla chat/scoreboard/tab list, the custom HUD chat and scoreboard — passes through
 * these transforms.
 */
public final class NameProtectText {

    private static final String[] AUTH_COMMANDS = {
            "/reg", "/register", "/login", "/l", "/changepassword", "/changepass", "/auth", "/setpass"};

    private NameProtectText() {
    }

    /** The local player's real name, or null outside a world. */
    public static String realName() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        return player == null ? null : player.getName().getString();
    }

    /** True when anything at all should be transformed. */
    public static boolean active() {
        NameProtect m = NameProtect.active();
        return m != null && (m.nickActive() || m.hidePasswords());
    }

    // ------------------------------------------------------------------ passwords

    /** Masks the arguments of auth commands: {@code /login secret} becomes {@code /login ******}. */
    public static String maskPasswords(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        String out = s;
        for (String cmd : AUTH_COMMANDS) {
            out = maskAfter(out, cmd);
        }
        return out;
    }

    private static String maskAfter(String s, String cmd) {
        String lower = s.toLowerCase();
        StringBuilder result = new StringBuilder();
        int from = 0;
        while (true) {
            int at = lower.indexOf(cmd, from);
            if (at < 0) {
                break;
            }
            int end = at + cmd.length();
            boolean beforeOk = at == 0 || boundary(s.charAt(at - 1));
            boolean afterOk = end < s.length() && s.charAt(end) == ' ';
            if (!beforeOk || !afterOk) {
                from = at + 1;
                continue;
            }
            result.append(s, from, end);
            int i = end;
            int masked = 0;
            while (i < s.length() && masked < 3) {
                while (i < s.length() && s.charAt(i) == ' ') {
                    result.append(' ');
                    i++;
                }
                int start = i;
                while (i < s.length() && s.charAt(i) != ' ') {
                    i++;
                }
                if (i <= start) {
                    break;
                }
                String token = s.substring(start, i);
                if (token.startsWith("/")) {
                    i = start;
                    break; // the next command begins here
                }
                result.append("*".repeat(token.length()));
                masked++;
            }
            from = i;
        }
        result.append(s, from, s.length());
        return result.toString();
    }

    private static boolean boundary(char c) {
        return c == ' ' || c == ':' || c == '>' || c == ']';
    }

    // ------------------------------------------------------------------ transforms

    /** Transforms a Text: password mask plus the colored (or gradient) nick replacement. */
    public static Text transform(Text text) {
        if (text == null || !active()) {
            return text;
        }
        NameProtect m = NameProtect.active();
        String real = realName();
        String fake = m.fakeName();
        boolean doNick = m.nickActive() && real != null;
        String plain = text.getString();
        boolean doMask = m.hidePasswords();
        if (!(doNick && plain.contains(real)) && !doMask) {
            return text;
        }
        MutableText out = Text.empty();
        text.visit((style, str) -> {
            String masked = doMask ? maskPasswords(str) : str;
            if (doNick && real != null && masked.contains(real)) {
                int from = 0;
                while (true) {
                    int at = masked.indexOf(real, from);
                    if (at < 0) {
                        break;
                    }
                    if (at > from) {
                        out.append(Text.literal(masked.substring(from, at)).setStyle(style));
                    }
                    out.append(nickText(style, fake, m));
                    from = at + real.length();
                }
                if (from < masked.length()) {
                    out.append(Text.literal(masked.substring(from)).setStyle(style));
                }
            } else {
                out.append(Text.literal(masked).setStyle(style));
            }
            return Optional.empty();
        }, Style.EMPTY);
        return out;
    }

    /** Transforms an OrderedText the same way, keeping per-character styles. */
    public static OrderedText transform(OrderedText text) {
        if (text == null || !active()) {
            return text;
        }
        MutableText out = Text.empty();
        text.accept((index, style, cp) -> {
            out.append(Text.literal(new String(Character.toChars(cp))).setStyle(style));
            return true;
        });
        return transform(out).asOrderedText();
    }

    /** Plain-string transform for text that carries a single fixed color. */
    public static String transformPlain(String s) {
        if (s == null || s.isEmpty() || !active()) {
            return s;
        }
        NameProtect m = NameProtect.active();
        String out = m.hidePasswords() ? maskPasswords(s) : s;
        String real = realName();
        if (m.nickActive() && real != null && out.contains(real)) {
            out = out.replace(real, m.fakeName());
        }
        return out;
    }

    /** Input-field mask: only auth commands are touched, the length never changes (caret-safe). */
    public static String maskInput(String s) {
        NameProtect m = NameProtect.active();
        if (m == null || !m.hidePasswords() || s == null) {
            return s;
        }
        return maskPasswords(s);
    }

    // ------------------------------------------------------------------ nick rendering

    /** The fake name, colored — or animated per character between the two configured colors. */
    private static Text nickText(Style base, String fake, NameProtect m) {
        MutableText t = Text.empty();
        if (m.dynamic()) {
            int n = fake.codePointCount(0, fake.length());
            for (int i = 0; i < n; i++) {
                int cp = fake.codePointAt(fake.offsetByCodePoints(0, i));
                int rgb = gradientColor(m, i, n);
                t.append(Text.literal(new String(Character.toChars(cp))).setStyle(base.withColor(rgb)));
            }
        } else {
            t.append(Text.literal(fake).setStyle(base.withColor(m.colorArgb() & 0xFFFFFF)));
        }
        return t;
    }

    /** Animated gradient color for one character of the fake nick. */
    public static int gradientColor(NameProtect m, int index, int length) {
        int c1 = m.colorArgb() & 0xFFFFFF;
        int c2 = m.secondColorArgb() & 0xFFFFFF;
        double phase = (System.currentTimeMillis() / 1000.0) * m.speed() * 0.5
                + index / (double) Math.max(1, length);
        double t = 0.5 + 0.5 * Math.sin(phase * Math.PI * 2.0);
        int r = lerp((c1 >> 16) & 0xFF, (c2 >> 16) & 0xFF, t);
        int g = lerp((c1 >> 8) & 0xFF, (c2 >> 8) & 0xFF, t);
        int b = lerp(c1 & 0xFF, c2 & 0xFF, t);
        return (r << 16) | (g << 8) | b;
    }

    private static int lerp(int a, int b, double t) {
        return (int) Math.round(a + (b - a) * t);
    }
}
