package net.minecraft.recipe.display;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.resource.featuretoggle.FeatureSet;

public record FurnaceRecipeDisplay(SlotDisplay ingredient, SlotDisplay fuel, SlotDisplay result, SlotDisplay craftingStation, int duration, float experience) implements RecipeDisplay {
	public static MapCodec<FurnaceRecipeDisplay> CODEC;
	public static PacketCodec<RegistryByteBuf, FurnaceRecipeDisplay> PACKET_CODEC;
	public static RecipeDisplay.Serializer<FurnaceRecipeDisplay> SERIALIZER;
	public RecipeDisplay.Serializer<FurnaceRecipeDisplay> serializer() { throw new UnsupportedOperationException(); }
	public boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
}
