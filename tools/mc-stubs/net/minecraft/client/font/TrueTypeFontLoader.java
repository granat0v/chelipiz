package net.minecraft.client.font;

import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.util.freetype.FT_Face;
import org.lwjgl.util.freetype.FreeType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public record TrueTypeFontLoader(Identifier location, float size, float oversample, TrueTypeFontLoader.Shift shift, String skip) implements FontLoader {
	private static Codec<String> SKIP_CODEC;
	public static MapCodec<TrueTypeFontLoader> CODEC;
	public FontType getType() { throw new UnsupportedOperationException(); }
	public Either<FontLoader.Loadable, FontLoader.Reference> build() { throw new UnsupportedOperationException(); }
	private Font load(ResourceManager resourceManager) throws IOException { throw new UnsupportedOperationException(); }
	public record Shift(float x, float y) {
		public static TrueTypeFontLoader.Shift NONE;
		public static Codec<TrueTypeFontLoader.Shift> CODEC;
	}
}
