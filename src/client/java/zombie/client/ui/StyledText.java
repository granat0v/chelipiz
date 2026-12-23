package zombie.client.ui;

import zombie.client.render.Canvas;
import zombie.client.render.font.Fonts;
import zombie.client.render.font.SdfFont;
import zombie.client.render.text.VanillaText;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

import java.util.ArrayList;
import java.util.List;

/**
 * Minecraft text converted into runs for the client renderer. Everything a server can send is kept:
 * <ul>
 *     <li>colours (named, hex, legacy section-sign codes - those are resolved by {@link Text#asOrderedText()}),</li>
 *     <li>bold (semibold face), underline and strikethrough,</li>
 *     <li>obfuscated text, glyphs of custom fonts (rank icons of resource packs) and every symbol our face has no glyph
 *     for - those runs are drawn by the vanilla text renderer in place, so icons and rare symbols never turn into
 *     boxes or disappear.</li>
 * </ul>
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
        return text == null ? EMPTY : of(text.asOrderedText());
    }

    public static StyledText of(OrderedText text) {
        if (text == null) {
            return EMPTY;
        }
        text = zombie.client.util.NameProtectText.transform(text); // NameProtect
        Builder b = new Builder();
        text.accept((index, style, codePoint) -> {
            b.add(style, codePoint);
            return true;
        });
        return b.build();
    }

    public static StyledText plain(String text, int color) {
        text = zombie.client.util.NameProtectText.transformPlain(text); // NameProtect
        return new StyledText(List.of(new Run(text, color, 0, null, null)), text);
    }

    /** Styled text followed by more styled text. */
    public StyledText concat(StyledText other) {
        if (other.runs.isEmpty()) {
            return this;
        }
        if (runs.isEmpty()) {
            return other;
        }
        List<Run> all = new ArrayList<>(runs);
        all.addAll(other.runs);
        return new StyledText(all, plain + other.plain);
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
            w += run.width(size);
        }
        return w;
    }

    /**
     * Draws the runs starting at x; runs without an explicit color use {@code fallback}.
     * Pure white from servers is softened to the interface palette.
     */
    public float draw(Canvas c, float x, float cy, float size, int fallback) {
        return draw(c, x, cy, size, fallback, true);
    }

    /** As {@link #draw(Canvas, float, float, float, int)}; {@code soften} off keeps the server's white as is. */
    public float draw(Canvas c, float x, float cy, float size, int fallback, boolean soften) {
        float pen = x;
        float a = ((fallback >>> 24) & 0xFF) / 255f;
        for (Run run : runs) {
            int color = run.color == 0 ? fallback : soften ? soften(run.color, fallback) : run.color;
            color = Colors.alpha(color | 0xFF000000, a);
            if (run.vanilla != null) {
                pen += VanillaText.draw(c, run.vanilla, pen, cy, vanillaScale(size), color);
                continue;
            }
            float w = c.text(run.font(), run.text, pen, cy, size, color);
            if ((run.flags & (UNDERLINE | STRIKE)) != 0) {
                float t = Math.max(0.6f, size * 0.075f);
                float cap = capHeight(size);
                if ((run.flags & UNDERLINE) != 0) {
                    c.rect(pen, cy + cap * 0.5f + size * 0.12f, w, t, 0f, color);
                }
                if ((run.flags & STRIKE) != 0) {
                    c.rect(pen, cy - t * 0.5f, w, t, 0f, color);
                }
            }
            pen += w;
        }
        return pen - x;
    }

    private static float capHeight(float size) {
        return Fonts.TEXT.capHeight() / Fonts.TEXT.base() * size;
    }

    /** Vanilla pixels are scaled so their cap height (7 px) matches ours. */
    private static float vanillaScale(float size) {
        return capHeight(size) / 7f;
    }

    private static int soften(int color, int fallback) {
        int rgb = color & 0xFFFFFF;
        if (rgb == 0xFFFFFF) {
            return fallback | 0xFF000000;
        }
        return color;
    }

    private static int colorOf(Style style) {
        TextColor color = style.getColor();
        return color == null ? 0 : 0xFF000000 | color.getRgb();
    }

    private static final int BOLD = 1;
    private static final int UNDERLINE = 2;
    private static final int STRIKE = 4;

    private record Run(String text, int color, int flags, OrderedText vanilla, Object unused) {
        SdfFont font() {
            return (flags & BOLD) != 0 ? Fonts.TEXT_BOLD : Fonts.TEXT;
        }

        float width(float size) {
            if (vanilla != null) {
                return MinecraftClient.getInstance().textRenderer.getWidth(vanilla) * vanillaScale(size);
            }
            return font().width(text, size);
        }
    }

    private static final class Builder {
        private final List<Run> runs = new ArrayList<>();
        private final StringBuilder plain = new StringBuilder();
        private final StringBuilder current = new StringBuilder();
        private final List<int[]> vanillaChars = new ArrayList<>();
        private final List<Style> vanillaStyles = new ArrayList<>();
        private int color = Integer.MIN_VALUE;
        private int flags;
        private boolean vanilla;

        void add(Style style, int cp) {
            plain.appendCodePoint(cp);
            boolean customFont = style.getFont() != null && !StyleSpriteSource.DEFAULT.equals(style.getFont());
            int f = (style.isBold() ? BOLD : 0) | (style.isUnderlined() ? UNDERLINE : 0) | (style.isStrikethrough() ? STRIKE : 0);
            boolean v = customFont || style.isObfuscated() || (cp != ' ' && !(Fonts.TEXT.has(cp) && ((f & BOLD) == 0 || Fonts.TEXT_BOLD.has(cp))));
            int col = colorOf(style);
            if (v) {
                if (!vanilla) {
                    flush();
                }
                vanilla = true;
                vanillaChars.add(new int[]{cp});
                vanillaStyles.add(style);
                color = col;
                return;
            }
            if (vanilla || (!current.isEmpty() && (col != color || f != flags))) {
                flush();
            }
            color = col;
            flags = f;
            current.appendCodePoint(cp);
        }

        private void flush() {
            if (vanilla && !vanillaChars.isEmpty()) {
                int[] cps = new int[vanillaChars.size()];
                Style[] styles = vanillaStyles.toArray(new Style[0]);
                for (int i = 0; i < cps.length; i++) {
                    cps[i] = vanillaChars.get(i)[0];
                }
                OrderedText ordered = visitor -> {
                    for (int i = 0; i < cps.length; i++) {
                        if (!visitor.accept(i, styles[i], cps[i])) {
                            return false;
                        }
                    }
                    return true;
                };
                // colour comes from the styles themselves; uncoloured vanilla runs take the fallback
                runs.add(new Run("", colorOfFirst(styles), 0, ordered, null));
                vanillaChars.clear();
                vanillaStyles.clear();
            } else if (!current.isEmpty()) {
                runs.add(new Run(current.toString(), color, flags, null, null));
                current.setLength(0);
            }
            vanilla = false;
        }

        private static int colorOfFirst(Style[] styles) {
            return styles.length == 0 ? 0 : colorOf(styles[0]);
        }

        StyledText build() {
            flush();
            return runs.isEmpty() ? EMPTY : new StyledText(List.copyOf(runs), plain.toString());
        }
    }
}
