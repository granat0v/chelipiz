package net.minecraft.client.texture.atlas;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.*;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.MathHelper;
import org.slf4j.Logger;
import java.util.List;
import java.util.Optional;

public record UnstitchAtlasSource(Identifier resource, List<UnstitchAtlasSource.Region> regions, double divisorX, double divisorY) implements AtlasSource {
	static Logger LOGGER;
	public static MapCodec<UnstitchAtlasSource> CODEC;
	public void load(ResourceManager resourceManager, AtlasSource.SpriteRegions regions) { throw new UnsupportedOperationException(); }
	public MapCodec<UnstitchAtlasSource> getCodec() { throw new UnsupportedOperationException(); }
	public record Region(Identifier sprite, double x, double y, double width, double height) {
		public static Codec<UnstitchAtlasSource.Region> CODEC;
	}
	static class SpriteRegion implements AtlasSource.SpriteRegion {
		private AtlasSprite sprite;
		private UnstitchAtlasSource.Region region;
		private double divisorX;
		private double divisorY;
		public SpriteRegion(AtlasSprite sprite, UnstitchAtlasSource.Region region, double divisorX, double divisorY) { throw new UnsupportedOperationException(); }
		public SpriteContents load(SpriteOpener spriteOpener) { throw new UnsupportedOperationException(); }
		public void close() { throw new UnsupportedOperationException(); }
		public SpriteRegion() {}
	}
}
