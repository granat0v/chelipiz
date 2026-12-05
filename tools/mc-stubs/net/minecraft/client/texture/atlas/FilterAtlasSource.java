package net.minecraft.client.texture.atlas;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.metadata.BlockEntry;

public record FilterAtlasSource(BlockEntry pattern) implements AtlasSource {
	public static MapCodec<FilterAtlasSource> CODEC;
	public void load(ResourceManager resourceManager, AtlasSource.SpriteRegions regions) { throw new UnsupportedOperationException(); }
	public MapCodec<FilterAtlasSource> getCodec() { throw new UnsupportedOperationException(); }
}
