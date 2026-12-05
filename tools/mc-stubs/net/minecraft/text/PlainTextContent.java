package net.minecraft.text;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;

public interface PlainTextContent extends TextContent {
	public static final MapCodec<PlainTextContent> CODEC = null;
	public static final PlainTextContent EMPTY = null;
	static PlainTextContent of(String string) { throw new UnsupportedOperationException(); }
	String string();
	default MapCodec<PlainTextContent> getCodec() { throw new UnsupportedOperationException(); }
	record Literal(String string) implements PlainTextContent {
		public <T>Optional<T> visit(StringVisitable.Visitor<T> visitor) { throw new UnsupportedOperationException(); }
		public <T>Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
}
