package net.minecraft.client.gui.tooltip;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Narratable;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Language;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class Tooltip implements Narratable {
	private static int ROW_LENGTH;
	private Text content;
	private Text narration;
	private List<OrderedText> lines;
	private Language language;
	public Tooltip(Text content, Text narration) { throw new UnsupportedOperationException(); }
	public static Tooltip of(Text content, Text narration) { throw new UnsupportedOperationException(); }
	public static Tooltip of(Text content) { throw new UnsupportedOperationException(); }
	public void appendNarrations(NarrationMessageBuilder builder) { throw new UnsupportedOperationException(); }
	public List<OrderedText> getLines(MinecraftClient client) { throw new UnsupportedOperationException(); }
	public static List<OrderedText> wrapLines(MinecraftClient client, Text text) { throw new UnsupportedOperationException(); }
	public Tooltip() {}
}
