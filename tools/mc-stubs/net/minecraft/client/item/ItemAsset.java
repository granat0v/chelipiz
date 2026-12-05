package net.minecraft.client.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.item.model.ItemModelTypes;
import net.minecraft.registry.ContextSwapper;
import org.jspecify.annotations.Nullable;

public record ItemAsset(ItemModel.Unbaked model, ItemAsset.Properties properties, ContextSwapper registrySwapper) {
	public static Codec<ItemAsset> CODEC;
	public ItemAsset withContextSwapper(ContextSwapper contextSwapper) { throw new UnsupportedOperationException(); }
	public record Properties(boolean handAnimationOnSwap, boolean oversizedInGui, float swapAnimationScale) {
		public static ItemAsset.Properties DEFAULT;
		public static MapCodec<ItemAsset.Properties> CODEC;
	}
}
