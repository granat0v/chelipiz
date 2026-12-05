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
import net.minecraft.util.AssetInfo;
import java.util.List;

public record WolfVariant(WolfVariant.WolfAssetInfo assetInfo, SpawnConditionSelectors spawnConditions) implements VariantSelectorProvider<SpawnContext, SpawnCondition> {
	public static Codec<WolfVariant> CODEC;
	public static Codec<WolfVariant> NETWORK_CODEC;
	public static Codec<RegistryEntry<WolfVariant>> ENTRY_CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<WolfVariant>> ENTRY_PACKET_CODEC;
	public List<VariantSelectorProvider.Selector<SpawnContext, SpawnCondition>> getSelectors() { throw new UnsupportedOperationException(); }
	public record WolfAssetInfo(AssetInfo.TextureAssetInfo wild, AssetInfo.TextureAssetInfo tame, AssetInfo.TextureAssetInfo angry) {
		public static Codec<WolfVariant.WolfAssetInfo> CODEC;
	}
}
