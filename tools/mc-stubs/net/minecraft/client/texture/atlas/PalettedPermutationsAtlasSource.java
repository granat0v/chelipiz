package net.minecraft.client.texture.atlas;

import com.google.common.base.Suppliers;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.SpriteContents;
import net.minecraft.client.texture.SpriteDimensions;
import net.minecraft.client.texture.SpriteOpener;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.IntUnaryOperator;
import java.util.function.Supplier;

public record PalettedPermutationsAtlasSource(List<Identifier> textures, Identifier paletteKey, Map<String, Identifier> permutations, String separator) implements AtlasSource {
	static Logger LOGGER;
	public static String DEFAULT_SEPARATOR;
	public static MapCodec<PalettedPermutationsAtlasSource> CODEC;
	public void load(ResourceManager resourceManager, AtlasSource.SpriteRegions regions) { throw new UnsupportedOperationException(); }
	private static IntUnaryOperator toMapper(int[] from, int[] to) { throw new UnsupportedOperationException(); }
	private static int[] open(ResourceManager resourceManager, Identifier texture) { throw new UnsupportedOperationException(); }
	public MapCodec<PalettedPermutationsAtlasSource> getCodec() { throw new UnsupportedOperationException(); }
	record PalettedSpriteRegion(AtlasSprite baseImage, Supplier<IntUnaryOperator> palette, Identifier permutationLocation) implements AtlasSource.SpriteRegion {
		public SpriteContents load(SpriteOpener spriteOpener) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
	}
}
