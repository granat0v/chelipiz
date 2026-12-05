package net.minecraft.recipe.display;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public record StonecutterRecipeDisplay(SlotDisplay input, SlotDisplay result, SlotDisplay craftingStation) implements RecipeDisplay {
	public static MapCodec<StonecutterRecipeDisplay> CODEC;
	public static PacketCodec<RegistryByteBuf, StonecutterRecipeDisplay> PACKET_CODEC;
	public static RecipeDisplay.Serializer<StonecutterRecipeDisplay> SERIALIZER;
	public RecipeDisplay.Serializer<StonecutterRecipeDisplay> serializer() { throw new UnsupportedOperationException(); }
}
