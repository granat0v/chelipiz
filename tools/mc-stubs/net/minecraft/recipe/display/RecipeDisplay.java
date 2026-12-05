package net.minecraft.recipe.display;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.resource.featuretoggle.FeatureSet;

public interface RecipeDisplay {
	public static final Codec<RecipeDisplay> CODEC = null;
	public static final PacketCodec<RegistryByteBuf, RecipeDisplay> PACKET_CODEC = null;
	SlotDisplay result();
	SlotDisplay craftingStation();
	Serializer<? extends RecipeDisplay> serializer();
	default boolean isEnabled(FeatureSet features) { throw new UnsupportedOperationException(); }
	record Serializer<T>(MapCodec<T> codec, PacketCodec<RegistryByteBuf, T> streamCodec) {
	}
}
