package net.minecraft.text;

import com.google.common.collect.Lists;
import com.mojang.brigadier.Message;
import com.mojang.datafixers.util.Either;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.object.TextObjectContents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ChunkPos;
import org.jspecify.annotations.Nullable;
import java.net.URI;
import java.util.*;

public interface Text extends Message, StringVisitable {
	Style getStyle();
	TextContent getContent();
	default String getString() { throw new UnsupportedOperationException(); }
	default String asTruncatedString(int length) { throw new UnsupportedOperationException(); }
	List<Text> getSiblings();
	default String getLiteralString() { throw new UnsupportedOperationException(); }
	default MutableText copyContentOnly() { throw new UnsupportedOperationException(); }
	default MutableText copy() { throw new UnsupportedOperationException(); }
	OrderedText asOrderedText();
	default <T>Optional<T> visit(StringVisitable.StyledVisitor<T> styledVisitor, Style style) { throw new UnsupportedOperationException(); }
	default <T>Optional<T> visit(StringVisitable.Visitor<T> visitor) { throw new UnsupportedOperationException(); }
	default List<Text> withoutStyle() { throw new UnsupportedOperationException(); }
	default List<Text> getWithStyle(Style style) { throw new UnsupportedOperationException(); }
	default boolean contains(Text text) { throw new UnsupportedOperationException(); }
	static Text of(String string) { throw new UnsupportedOperationException(); }
	static MutableText literal(String string) { throw new UnsupportedOperationException(); }
	static MutableText translatable(String key) { throw new UnsupportedOperationException(); }
	static MutableText translatable(String key, Object... args) { throw new UnsupportedOperationException(); }
	static MutableText stringifiedTranslatable(String key, Object... args) { throw new UnsupportedOperationException(); }
	static MutableText translatableWithFallback(String key, String fallback) { throw new UnsupportedOperationException(); }
	static MutableText translatableWithFallback(String key, String fallback, Object... args) { throw new UnsupportedOperationException(); }
	static MutableText empty() { throw new UnsupportedOperationException(); }
	static MutableText keybind(String string) { throw new UnsupportedOperationException(); }
	static MutableText nbt(String rawPath, boolean interpret, Optional<Text> separator, NbtDataSource dataSource) { throw new UnsupportedOperationException(); }
	static MutableText score(ParsedSelector selector, String objective) { throw new UnsupportedOperationException(); }
	static MutableText score(String name, String objective) { throw new UnsupportedOperationException(); }
	static MutableText selector(ParsedSelector selector, Optional<Text> separator) { throw new UnsupportedOperationException(); }
	static MutableText object(TextObjectContents object) { throw new UnsupportedOperationException(); }
	static Text of(Date date) { throw new UnsupportedOperationException(); }
	static Text of(Message message) { throw new UnsupportedOperationException(); }
	static Text of(UUID uuid) { throw new UnsupportedOperationException(); }
	static Text of(Identifier id) { throw new UnsupportedOperationException(); }
	static Text of(ChunkPos pos) { throw new UnsupportedOperationException(); }
	static Text of(URI uri) { throw new UnsupportedOperationException(); }
}
