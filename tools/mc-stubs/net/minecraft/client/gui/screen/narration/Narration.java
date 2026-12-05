package net.minecraft.client.gui.screen.narration;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.text.Text;
import net.minecraft.util.Unit;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Narration<T> {
	public static Narration<?> EMPTY;
	private T value;
	private BiConsumer<Consumer<String>, T> transformer;
	public Narration(T value, BiConsumer<Consumer<String>, T> transformer) { throw new UnsupportedOperationException(); }
	public static Narration<?> string(String string) { throw new UnsupportedOperationException(); }
	public static Narration<?> text(Text text) { throw new UnsupportedOperationException(); }
	public static Narration<?> texts(List<Text> texts) { throw new UnsupportedOperationException(); }
	public void forEachSentence(Consumer<String> consumer) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public Narration() {}
}
