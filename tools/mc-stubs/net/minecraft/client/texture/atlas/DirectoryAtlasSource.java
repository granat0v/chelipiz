package net.minecraft.client.texture.atlas;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;

public record DirectoryAtlasSource(String sourcePath, String idPrefix) implements AtlasSource {
	public static MapCodec<DirectoryAtlasSource> CODEC;
	public void load(ResourceManager resourceManager, AtlasSource.SpriteRegions regions) { throw new UnsupportedOperationException(); }
	public MapCodec<DirectoryAtlasSource> getCodec() { throw new UnsupportedOperationException(); }
}
