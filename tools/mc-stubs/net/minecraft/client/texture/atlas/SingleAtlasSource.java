package net.minecraft.client.texture.atlas;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import java.util.Optional;

public record SingleAtlasSource(Identifier resourceId, Optional<Identifier> spriteId) implements AtlasSource {
	private static Logger LOGGER;
	public static MapCodec<SingleAtlasSource> CODEC;
	public void load(ResourceManager resourceManager, AtlasSource.SpriteRegions regions) { throw new UnsupportedOperationException(); }
	public MapCodec<SingleAtlasSource> getCodec() { throw new UnsupportedOperationException(); }
}
