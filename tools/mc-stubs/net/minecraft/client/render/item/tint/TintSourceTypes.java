package net.minecraft.client.render.item.tint;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;

public class TintSourceTypes {
	public static Codecs.IdMapper<Identifier, MapCodec<? extends TintSource>> ID_MAPPER;
	public static Codec<TintSource> CODEC;
	public static void bootstrap() { throw new UnsupportedOperationException(); }
}
