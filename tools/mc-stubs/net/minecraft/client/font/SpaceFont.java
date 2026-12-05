package net.minecraft.client.font;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntSets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.util.Map;

public class SpaceFont implements Font {
	private Int2ObjectMap<EmptyGlyph> codePointsToGlyphs;
	public SpaceFont(Map<Integer, Float> codePointsToAdvances) { throw new UnsupportedOperationException(); }
	public Glyph getGlyph(int codePoint) { throw new UnsupportedOperationException(); }
	public IntSet getProvidedGlyphs() { throw new UnsupportedOperationException(); }
	public record Loader(Map<Integer, Float> advances) implements FontLoader {
		public static MapCodec<SpaceFont.Loader> CODEC;
		public FontType getType() { throw new UnsupportedOperationException(); }
		public Either<FontLoader.Loadable, FontLoader.Reference> build() { throw new UnsupportedOperationException(); }
	}
	public SpaceFont() {}
}
