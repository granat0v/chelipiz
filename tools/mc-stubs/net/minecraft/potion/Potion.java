package net.minecraft.potion;

import com.mojang.serialization.Codec;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.featuretoggle.FeatureFlag;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.resource.featuretoggle.ToggleableFeature;
import java.util.List;

public class Potion implements ToggleableFeature {
	public static Codec<RegistryEntry<Potion>> CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<Potion>> PACKET_CODEC;
	private String baseName;
	private List<StatusEffectInstance> effects;
	private FeatureSet requiredFeatures;
	public Potion(String baseName, StatusEffectInstance... effects) { throw new UnsupportedOperationException(); }
	public Potion requires(FeatureFlag... requiredFeatures) { throw new UnsupportedOperationException(); }
	public FeatureSet getRequiredFeatures() { throw new UnsupportedOperationException(); }
	public List<StatusEffectInstance> getEffects() { throw new UnsupportedOperationException(); }
	public String getBaseName() { throw new UnsupportedOperationException(); }
	public boolean hasInstantEffect() { throw new UnsupportedOperationException(); }
	public Potion() {}
}
