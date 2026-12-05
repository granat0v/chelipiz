package net.minecraft.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.component.ComponentChanges;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.recipe.display.SlotDisplay;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.dynamic.Codecs;

public record TransmuteRecipeResult(RegistryEntry<Item> itemEntry, int count, ComponentChanges components) {
	private static Codec<TransmuteRecipeResult> BASE_CODEC;
	public static Codec<TransmuteRecipeResult> CODEC;
	public static PacketCodec<RegistryByteBuf, TransmuteRecipeResult> PACKET_CODEC;
	private static DataResult<TransmuteRecipeResult> validate(TransmuteRecipeResult result) { throw new UnsupportedOperationException(); }
	public ItemStack apply(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean isEqualToResult(ItemStack stack) { throw new UnsupportedOperationException(); }
	public SlotDisplay createSlotDisplay() { throw new UnsupportedOperationException(); }
}
