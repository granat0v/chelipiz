package net.minecraft.client.font;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.Language;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public interface MultilineText {
	public static final MultilineText EMPTY = null;
	static MultilineText create(TextRenderer renderer, Text... texts) { throw new UnsupportedOperationException(); }
	static MultilineText create(TextRenderer renderer, int maxWidth, Text... texts) { throw new UnsupportedOperationException(); }
	static MultilineText create(TextRenderer renderer, Text text, int maxWidth) { throw new UnsupportedOperationException(); }
	static MultilineText create(TextRenderer textRenderer, int maxWidth, int maxLines, Text... texts) { throw new UnsupportedOperationException(); }
	int draw(Alignment alignment, int x, int y, int lineHeight, DrawnTextConsumer consumer);
	int getLineCount();
	int getMaxWidth();
	record Line(OrderedText text, int width) {
	}
}
