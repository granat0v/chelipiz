package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.VariantSelectorProvider;
import net.minecraft.entity.spawn.SpawnCondition;
import net.minecraft.entity.spawn.SpawnConditionSelectors;
import net.minecraft.entity.spawn.SpawnContext;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.util.ModelAndTexture;
import net.minecraft.util.StringIdentifiable;
import java.util.List;

public record CowVariant(ModelAndTexture<CowVariant.Model> modelAndTexture, SpawnConditionSelectors spawnConditions) implements VariantSelectorProvider<SpawnContext, SpawnCondition> {
	public static Codec<CowVariant> CODEC;
	public static Codec<CowVariant> NETWORK_CODEC;
	public static Codec<RegistryEntry<CowVariant>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<CowVariant>> ENTRY_PACKET_CODEC;
	public List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> getSelectors() { throw new UnsupportedOperationException(); }
	public enum Model implements StringIdentifiable {
		NORMAL, COLD, WARM;
		Model() {}
		public static Codec<Model> CODEC;
		private String id;
		Model(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
