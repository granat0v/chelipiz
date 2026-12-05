package net.minecraft.recipe.display;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;

public record SmithingRecipeDisplay(SlotDisplay template, SlotDisplay base, SlotDisplay addition, SlotDisplay result, SlotDisplay craftingStation) implements RecipeDisplay {
	public static MapCodec<SmithingRecipeDisplay> CODEC;
	public static PacketCodec<RegistryByteBuf, SmithingRecipeDisplay> PACKET_CODEC;
	public static RecipeDisplay.Serializer<SmithingRecipeDisplay> SERIALIZER;
	public RecipeDisplay.Serializer<SmithingRecipeDisplay> serializer() { throw new UnsupportedOperationException(); }
}
