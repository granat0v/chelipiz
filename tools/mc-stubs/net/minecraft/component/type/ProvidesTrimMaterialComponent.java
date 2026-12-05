package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.entry.LazyRegistryEntryReference;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.Optional;

public record ProvidesTrimMaterialComponent(LazyRegistryEntryReference<ArmorTrimMaterial> material) {
	public static Codec<ProvidesTrimMaterialComponent> CODEC;
	public static PacketCodec<RegistryByteBuf, ProvidesTrimMaterialComponent> PACKET_CODEC;
	public Optional<RegistryEntry<ArmorTrimMaterial>> getMaterial(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
}
