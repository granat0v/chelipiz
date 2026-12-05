package net.minecraft.text;

import com.mojang.serialization.MapCodec;
import net.minecraft.util.dynamic.Codecs;

public class NbtDataSourceTypes {
	private static Codecs.IdMapper<String, MapCodec<? extends NbtDataSource>> ID_MAPPER;
	public static MapCodec<NbtDataSource> CODEC;
}
