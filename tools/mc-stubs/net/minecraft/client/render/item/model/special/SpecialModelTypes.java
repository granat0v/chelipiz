package net.minecraft.client.render.item.model.special;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.*;
import net.minecraft.client.render.block.entity.ChestBlockEntityRenderer;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.HashMap;
import java.util.Map;

public class SpecialModelTypes {
	public static Codecs.IdMapper<Identifier, MapCodec<? extends SpecialModelRenderer.Unbaked>> ID_MAPPER;
	public static Codec<SpecialModelRenderer.Unbaked> CODEC;
	private static Map<Block, SpecialModelRenderer.Unbaked> BLOCK_TO_MODEL_TYPE;
	private static ChestModelRenderer.Unbaked CHRISTMAS_CHEST;
	public static void bootstrap() { throw new UnsupportedOperationException(); }
	public static Map<Block, SpecialModelRenderer<?>> buildBlockToModelTypeMap(SpecialModelRenderer.BakeContext bakeContext) { throw new UnsupportedOperationException(); }
}
