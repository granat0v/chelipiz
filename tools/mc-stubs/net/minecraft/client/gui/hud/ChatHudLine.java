package net.minecraft.client.gui.hud;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.util.ChatMessages;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.List;

public record ChatHudLine(int creationTick, Text content, MessageSignatureData signature, MessageIndicator indicator) {
	private static int PADDING;
	private static int ICON_MARGIN;
	public List<OrderedText> breakLines(TextRenderer textRenderer, int width) { throw new UnsupportedOperationException(); }
	public record Visible(int addedTime, OrderedText content, MessageIndicator indicator, boolean endOfEntry) {
		public int getWidth(TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
	}
}
