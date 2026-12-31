package zombie.client.aqua.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

import java.util.ArrayList;
import java.util.List;

/**
 * Hybrid rich-text renderer for Scoreboard & BossBar titles/lines:
 * renders standard Latin/Cyrillic runs with crisp TikTok Display while seamlessly delegating
 * custom server resource-pack glyphs (PUA rank icons, custom fonts) & special Unicode symbols
 * to Minecraft's native TextRenderer — preserving 100% of colors, gradients, and symbols.
 */
public final class RichTextRenderer {
    private RichTextRenderer() {
    }

    private record GlyphSpan(int codePoint, Style style, boolean useVanilla) {
    }

    private static List<GlyphSpan> tokenize(Text text, AquaFont baseFont) {
        List<GlyphSpan> spans = new ArrayList<>();
        if (text == null) {
            return spans;
        }
        OrderedText ordered = text.asOrderedText();
        ordered.accept((index, style, codePoint) -> {
            boolean customFont = style.getFont() != null && !style.getFont().equals(StyleSpriteSource.DEFAULT);
            boolean pua = (codePoint >= 0xE000 && codePoint <= 0xF8FF) || codePoint >= 0x10000;
            boolean useVanilla = customFont || pua || !baseFont.canRender(codePoint);
            spans.add(new GlyphSpan(codePoint, style, useVanilla));
            return true;
        });
        return spans;
    }

    public static float getWidth(Text text, float size) {
        if (text == null) {
            return 0.0f;
        }
        List<GlyphSpan> spans = tokenize(text, FontManager.MEDIUM);
        if (spans.isEmpty()) {
            return 0.0f;
        }
        TextRenderer tr = MinecraftClient.getInstance().textRenderer;
        float vanillaScale = size / 10.5f;
        float total = 0.0f;

        for (GlyphSpan gs : spans) {
            if (gs.useVanilla) {
                Text ch = Text.literal(Character.toString(gs.codePoint)).setStyle(gs.style);
                total += tr.getWidth(ch) * vanillaScale;
            } else {
                AquaFont f = gs.style.isBold() ? FontManager.SEMIBOLD : FontManager.MEDIUM;
                total += f.getCharAdvance(gs.codePoint, size);
            }
        }
        return total;
    }

    public static void drawVCentered(
            DrawContext context,
            Text text,
            float x,
            float rowY,
            float rowHeight,
            float size,
            int defaultArgb,
            float masterAlpha
    ) {
        if (text == null || masterAlpha <= 0.01f) {
            return;
        }
        List<GlyphSpan> spans = tokenize(text, FontManager.MEDIUM);
        if (spans.isEmpty()) {
            return;
        }

        TextRenderer tr = MinecraftClient.getInstance().textRenderer;
        float vanillaScale = size / 10.5f;
        float penX = x;

        for (GlyphSpan gs : spans) {
            TextColor tc = gs.style.getColor();
            int baseCol = tc != null ? (0xFF000000 | tc.getRgb()) : defaultArgb;
            int argb = ColorUtil.multiplyAlpha(baseCol, masterAlpha);

            if (gs.useVanilla) {
                Text ch = Text.literal(Character.toString(gs.codePoint)).setStyle(gs.style);
                float vw = tr.getWidth(ch) * vanillaScale;
                float vy = rowY + (rowHeight - 8.5f * vanillaScale) * 0.5f;
                context.getMatrices().pushMatrix();
                context.getMatrices().translate(penX, vy);
                context.getMatrices().scale(vanillaScale, vanillaScale);
                context.drawText(tr, ch, 0, 0, argb, false);
                context.getMatrices().popMatrix();
                penX += vw;
            } else {
                AquaFont f = gs.style.isBold() ? FontManager.SEMIBOLD : FontManager.MEDIUM;
                String chStr = Character.toString(gs.codePoint);
                f.drawVCentered(context, chStr, penX, rowY, rowHeight, size, argb);
                if (gs.style.isStrikethrough()) {
                    float adv = f.getCharAdvance(gs.codePoint, size);
                    Render2DEngine.drawRoundedRect(context, penX, rowY + rowHeight * 0.5f, adv, 1.0f, 0.0f, argb);
                }
                penX += f.getCharAdvance(gs.codePoint, size);
            }
        }
    }
}
