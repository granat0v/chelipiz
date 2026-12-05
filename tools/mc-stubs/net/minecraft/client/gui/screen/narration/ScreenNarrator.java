package net.minecraft.client.gui.screen.narration;

import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Consumer;

public class ScreenNarrator {
	public int currentMessageIndex;
	public Map<ScreenNarrator.PartIndex, ScreenNarrator.Message> narrations;
	public void buildNarrations(Consumer<NarrationMessageBuilder> builderConsumer) { throw new UnsupportedOperationException(); }
	public String buildNarratorText(boolean includeUnchanged) { throw new UnsupportedOperationException(); }
	static class Message {
		public Narration<?> narration;
		public int index;
		public boolean used;
		public ScreenNarrator.Message setNarration(int index, Narration<?> narration) { throw new UnsupportedOperationException(); }
	}
	class MessageBuilder implements NarrationMessageBuilder {
		private int depth;
		public MessageBuilder(int depth) { throw new UnsupportedOperationException(); }
		public void put(NarrationPart part, Narration<?> narration) { throw new UnsupportedOperationException(); }
		public NarrationMessageBuilder nextMessage() { throw new UnsupportedOperationException(); }
		public MessageBuilder() {}
	}
	record PartIndex(NarrationPart part, int depth) {
	}
}
