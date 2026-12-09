package aquamarine.aquamarine2.client.command;

import aquamarine.aquamarine2.client.ui.Colors;
import aquamarine.aquamarine2.client.ui.Theme;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

/** Answers of the client in the chat: {@code [AquamarineDLC] - answer}, the name in the gradient of the theme. */
public final class Reply {
    public static final int TEXT = 0xE6E9EF;
    public static final int DIM = 0x8A909C;
    public static final int ERROR = 0xFF6B7A;
    public static final int GOOD = 0x6EE7A0;

    private Reply() {
    }

    /** The prefix: brackets and dash in grey, the name letter by letter from the accent to the second accent. */
    public static MutableText prefix() {
        String name = "AquamarineDLC";
        MutableText out = Text.literal("[").styled(s -> s.withColor(DIM));
        int a = readable(Theme.accent);
        int b = readable(Theme.ACCENT_2);
        for (int i = 0; i < name.length(); i++) {
            float t = name.length() == 1 ? 0f : i / (float) (name.length() - 1);
            int c = Colors.lerp(a, b, t) & 0xFFFFFF;
            out.append(Text.literal(name.substring(i, i + 1)).styled(s -> s.withColor(c).withBold(true)));
        }
        out.append(Text.literal("] - ").styled(s -> s.withColor(DIM).withBold(false)));
        return out;
    }

    /** Lifts a dark theme colour toward white until it reads on the dark chat background. */
    private static int readable(int argb) {
        int r = argb >> 16 & 0xFF;
        int g = argb >> 8 & 0xFF;
        int bl = argb & 0xFF;
        float luma = (0.2126f * r + 0.7152f * g + 0.0722f * bl) / 255f;
        float min = 0.58f;
        if (luma >= min) {
            return argb;
        }
        float k = (min - luma) / (1f - luma);
        return Colors.lerp(argb | 0xFF000000, 0xFFFFFFFF, k);
    }

    public static void send(Text body) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.inGameHud == null) {
            return;
        }
        mc.inGameHud.getChatHud().addMessage(prefix().append(body.copy().styled(s -> s.withBold(false))));
    }

    public static void info(String text) {
        send(text(text));
    }

    public static void good(String text) {
        send(Text.literal(text).styled(s -> s.withColor(GOOD)));
    }

    public static void error(String text) {
        send(Text.literal(text).styled(s -> s.withColor(ERROR)));
    }

    public static MutableText text(String s) {
        return Text.literal(s).styled(st -> st.withColor(TEXT));
    }

    public static MutableText dim(String s) {
        return Text.literal(s).styled(st -> st.withColor(DIM));
    }

    public static MutableText accent(String s) {
        int c = Theme.accent & 0xFFFFFF;
        return Text.literal(s).styled(st -> st.withColor(c));
    }

    public static MutableText colored(String s, int rgb) {
        return Text.literal(s).styled(st -> st.withColor(rgb & 0xFFFFFF));
    }
}
