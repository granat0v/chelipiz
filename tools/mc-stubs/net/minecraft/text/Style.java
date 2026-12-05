package net.minecraft.text;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Formatting;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.Optional;

public final class Style {
	public static Style EMPTY;
	public static int DEFAULT_COLOR;
	public TextColor color;
	public Integer shadowColor;
	public Boolean bold;
	public Boolean italic;
	public Boolean underlined;
	public Boolean strikethrough;
	public Boolean obfuscated;
	public ClickEvent clickEvent;
	public HoverEvent hoverEvent;
	public String insertion;
	public StyleSpriteSource font;
	public Style(TextColor color, Integer shadowColor, Boolean bold, Boolean italic, Boolean underlined, Boolean strikethrough, Boolean obfuscated, ClickEvent clickEvent, HoverEvent hoverEvent, String insertion, StyleSpriteSource font) { throw new UnsupportedOperationException(); }
	public TextColor getColor() { throw new UnsupportedOperationException(); }
	public Integer getShadowColor() { throw new UnsupportedOperationException(); }
	public boolean isBold() { throw new UnsupportedOperationException(); }
	public boolean isItalic() { throw new UnsupportedOperationException(); }
	public boolean isStrikethrough() { throw new UnsupportedOperationException(); }
	public boolean isUnderlined() { throw new UnsupportedOperationException(); }
	public boolean isObfuscated() { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public ClickEvent getClickEvent() { throw new UnsupportedOperationException(); }
	public HoverEvent getHoverEvent() { throw new UnsupportedOperationException(); }
	public String getInsertion() { throw new UnsupportedOperationException(); }
	public StyleSpriteSource getFont() { throw new UnsupportedOperationException(); }
	private static <T>Style with(Style newStyle, T oldAttribute, T newAttribute) { throw new UnsupportedOperationException(); }
	public Style withColor(TextColor color) { throw new UnsupportedOperationException(); }
	public Style withColor(Formatting color) { throw new UnsupportedOperationException(); }
	public Style withColor(int rgbColor) { throw new UnsupportedOperationException(); }
	public Style withShadowColor(int shadowColor) { throw new UnsupportedOperationException(); }
	public Style withoutShadow() { throw new UnsupportedOperationException(); }
	public Style withBold(Boolean bold) { throw new UnsupportedOperationException(); }
	public Style withItalic(Boolean italic) { throw new UnsupportedOperationException(); }
	public Style withUnderline(Boolean underline) { throw new UnsupportedOperationException(); }
	public Style withStrikethrough(Boolean strikethrough) { throw new UnsupportedOperationException(); }
	public Style withObfuscated(Boolean obfuscated) { throw new UnsupportedOperationException(); }
	public Style withClickEvent(ClickEvent clickEvent) { throw new UnsupportedOperationException(); }
	public Style withHoverEvent(HoverEvent hoverEvent) { throw new UnsupportedOperationException(); }
	public Style withInsertion(String insertion) { throw new UnsupportedOperationException(); }
	public Style withFont(StyleSpriteSource font) { throw new UnsupportedOperationException(); }
	public Style withFormatting(Formatting formatting) { throw new UnsupportedOperationException(); }
	public Style withExclusiveFormatting(Formatting formatting) { throw new UnsupportedOperationException(); }
	public Style withFormatting(Formatting... formattings) { throw new UnsupportedOperationException(); }
	public Style withParent(Style parent) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public static class Codecs {
		public static MapCodec<Style> MAP_CODEC;
		public static Codec<Style> CODEC;
		public static PacketCodec<RegistryByteBuf, Style> PACKET_CODEC;
	}
	private static Style of(Optional<TextColor> color, Optional<Integer> shadowColor, Optional<Boolean> bold, Optional<Boolean> italic, Optional<Boolean> underlined, Optional<Boolean> strikethrough, Optional<Boolean> obfuscated, Optional<ClickEvent> clickEvent, Optional<HoverEvent> hoverEvent, Optional<String> insertion, Optional<StyleSpriteSource> font) { throw new UnsupportedOperationException(); }
	public Style() {}
}
