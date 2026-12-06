package aquamarine.aquamarine2.client.ui;

import aquamarine.aquamarine2.client.render.Canvas;
import aquamarine.aquamarine2.client.render.font.Fonts;
import aquamarine.aquamarine2.client.render.font.SdfFont;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

import java.util.ArrayList;
import java.util.List;

/**
 * Minecraft text converted into colored runs for the SDF renderer. Goes through
 * {@link Text#asOrderedText()}, so legacy section-sign codes inside server strings are resolved too.
 * Bold runs use the semibold face; obfuscation and other decorations are dropped on purpose.
 */
public final class StyledText {
    public static final StyledText EMPTY = new StyledText(List.of(), "");

    private final List<Run> runs;
    private final String plain;

    private StyledText(List<Run> runs, String plain) {
        this.runs = runs;
        this.plain = plain;
    }

    public static StyledText of(Text text) {
        if (text == null) {
            return EMPTY;
        }
        List<Run> runs = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        StringBuilder plain = new StringBuilder();
        int[] state = {Integer.MIN_VALUE, 0};
        text.asOrderedText().accept((index, style, codePoint) -> {
            int color = colorOf(style);
            int bold = style.isBold() ? 1 : 0;
            if (!current.isEmpty() && (color != state[0] || bold != state[1])) {
                runs.add(new Run(current.toString(), state[0], state[1] == 1));
                current.setLength(0);
            }
            state[0] = color;
            state[1] = bold;
            current.appendCodePoint(codePoint);
            plain.appendCodePoint(codePoint);
            return true;
        });
        if (!current.isEmpty()) {
            runs.add(new Run(current.toString(), state[0], state[1] == 1));
        }
        return new StyledText(runs, plain.toString());
    }

    public static StyledText plain(String text, int color) {
        return new StyledText(List.of(new Run(text, color, false)), text);
    }

    private static int colorOf(Style style) {
        TextColor color = style.getColor();
        return color == null ? 0 : 0xFF000000 | color.getRgb();
    }

    public String plain() {
        return plain;
    }

    public boolean isBlank() {
        return plain.isBlank();
    }

    public float width(float size) {
        float w = 0f;
        for (Run run : runs) {
            w += font(run).width(run.text, size);
        }
        return w;
    }

    /**
     * Draws the runs starting at x; runs without an explicit color use {@code fallback}.
     * Pure white and black from servers are softened to the interface palette.
     */
    public float draw(Canvas c, float x, float cy, float size, int fallback) {
        float pen = x;
        for (Run run : runs) {
            int color = run.color == 0 ? fallback : soften(run.color, fallback);
            pen += c.text(font(run), run.text, pen, cy, size, Colors.alpha(color, ((fallback >>> 24) & 0xFF) / 255f));
        }
        return pen - x;
    }

    private static int soften(int color, int fallback) {
        int rgb = color & 0xFFFFFF;
        if (rgb == 0xFFFFFF) {
            return fallback | 0xFF000000;
        }
        return color;
    }

    private static SdfFont font(Run run) {
        return run.bold ? Fonts.TEXT_BOLD : Fonts.TEXT;
    }

    private record Run(String text, int color, boolean bold) {
    }
}
