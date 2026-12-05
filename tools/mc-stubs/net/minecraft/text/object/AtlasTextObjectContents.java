package net.minecraft.text.object;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;

public record AtlasTextObjectContents(Identifier atlas, Identifier sprite) implements TextObjectContents {
	public static Identifier DEFAULT_ATLAS;
	public static MapCodec<AtlasTextObjectContents> CODEC;
	public MapCodec<AtlasTextObjectContents> getCodec() { throw new UnsupportedOperationException(); }
	public StyleSpriteSource spriteSource() { throw new UnsupportedOperationException(); }
	public String asText() { throw new UnsupportedOperationException(); }
	private static String toShortId(Identifier id) { throw new UnsupportedOperationException(); }
}
