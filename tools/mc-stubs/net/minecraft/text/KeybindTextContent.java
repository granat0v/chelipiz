package net.minecraft.text;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.Supplier;

public class KeybindTextContent implements TextContent {
	public static MapCodec<KeybindTextContent> CODEC;
	private String key;
	private Supplier<Text> translated;
	public KeybindTextContent(String key) { throw new UnsupportedOperationException(); }
	public String getKey() { throw new UnsupportedOperationException(); }
	public MapCodec<KeybindTextContent> getCodec() { throw new UnsupportedOperationException(); }
	private Text getTranslated() { throw new UnsupportedOperationException(); }
	public <T>Optional<T> visit(StringVisitable.Visitor<T> visitor) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public KeybindTextContent() {}
}
