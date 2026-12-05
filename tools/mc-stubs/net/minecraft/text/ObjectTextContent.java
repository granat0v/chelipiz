package net.minecraft.text;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.text.object.TextObjectContentTypes;
import net.minecraft.text.object.TextObjectContents;
import java.util.Optional;

public record ObjectTextContent(TextObjectContents contents) implements TextContent {
	private static String OBJECT_REPLACEMENT_CHARACTER;
	public static MapCodec<ObjectTextContent> CODEC;
	public MapCodec<ObjectTextContent> getCodec() { throw new UnsupportedOperationException(); }
	public <T>Optional<T> visit(StringVisitable.Visitor<T> visitor) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) { throw new UnsupportedOperationException(); }
}
