package net.minecraft.entity.mob;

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

public record ZombieNautilusVariant(ModelAndTexture<ZombieNautilusVariant.Model> modelAndTexture, SpawnConditionSelectors spawnConditions) implements VariantSelectorProvider<SpawnContext, SpawnCondition> {
	public static Codec<ZombieNautilusVariant> CODEC;
	public static Codec<ZombieNautilusVariant> NETWORK_CODEC;
	public static Codec<RegistryEntry<ZombieNautilusVariant>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<ZombieNautilusVariant>> ENTRY_PACKET_CODEC;
	public List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> getSelectors() { throw new UnsupportedOperationException(); }
	public enum Model implements StringIdentifiable {
		NORMAL, WARM;
		Model() {}
		public static Codec<ZombieNautilusVariant.Model> CODEC;
		private String id;
		Model(String id) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
}
