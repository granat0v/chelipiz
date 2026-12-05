package net.minecraft.client.gui.screen.narration;

import com.google.common.collect.ImmutableList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;

public interface NarrationMessageBuilder {
	default void put(NarrationPart part, Text text) { throw new UnsupportedOperationException(); }
	default void put(NarrationPart part, String string) { throw new UnsupportedOperationException(); }
	default void put(NarrationPart part, Text... texts) { throw new UnsupportedOperationException(); }
	void put(NarrationPart part, Narration<?> narration);
	NarrationMessageBuilder nextMessage();
}
