package net.minecraft.recipe.display;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.resource.featuretoggle.FeatureSet;
import java.util.List;

public record ShapelessCraftingRecipeDisplay(List<SlotDisplay> ingredients, SlotDisplay result, SlotDisplay craftingStation) implements RecipeDisplay {
	public static MapCodec<ShapelessCraftingRecipeDisplay> CODEC;
	public static PacketCodec<RegistryByteBuf, ShapelessCraftingRecipeDisplay> PACKET_CODEC;
	public static RecipeDisplay.Serializer<ShapelessCraftingRecipeDisplay> SERIALIZER;
	public RecipeDisplay.Serializer<ShapelessCraftingRecipeDisplay> serializer() { throw new UnsupportedOperationException(); }
	public boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
}
