package net.minecraft.client.util;

import com.google.common.collect.Lists;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Style;
import net.minecraft.util.Formatting;
import net.minecraft.util.Language;
import java.util.List;
import java.util.Optional;

public class ChatMessages {
	private static OrderedText SPACES;
	private static String getRenderedChatMessage(String message) { throw new UnsupportedOperationException(); }
	public static List<OrderedText> breakRenderedChatMessageLines(StringVisitable message, int width, TextRenderer textRenderer) { throw new UnsupportedOperationException(); }
}
