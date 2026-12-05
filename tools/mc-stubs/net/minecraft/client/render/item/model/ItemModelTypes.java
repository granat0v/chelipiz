package net.minecraft.client.render.item.model;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;

public class ItemModelTypes {
	public static Codecs.IdMapper<Identifier, MapCodec<? extends ItemModel.Unbaked>> ID_MAPPER;
	public static Codec<ItemModel.Unbaked> CODEC;
	public static void bootstrap() { throw new UnsupportedOperationException(); }
}
