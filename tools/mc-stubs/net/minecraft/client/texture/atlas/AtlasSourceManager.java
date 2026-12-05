package net.minecraft.client.texture.atlas;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;

public class AtlasSourceManager {
	private static Codecs.IdMapper<Identifier, MapCodec<? extends AtlasSource>> ID_MAPPER;
	public static Codec<AtlasSource> TYPE_CODEC;
	public static Codec<List<AtlasSource>> LIST_CODEC;
	public static void bootstrap() { throw new UnsupportedOperationException(); }
}
