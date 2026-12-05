package net.minecraft.village;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import java.util.Map;

public final class VillagerType {
	public static RegistryKey<VillagerType> DESERT;
	public static RegistryKey<VillagerType> JUNGLE;
	public static RegistryKey<VillagerType> PLAINS;
	public static RegistryKey<VillagerType> SAVANNA;
	public static RegistryKey<VillagerType> SNOW;
	public static RegistryKey<VillagerType> SWAMP;
	public static RegistryKey<VillagerType> TAIGA;
	public static Codec<RegistryEntry<VillagerType>> CODEC;
	public static PacketCodec<RegistryByteBuf, RegistryEntry<VillagerType>> PACKET_CODEC;
	public static Map<RegistryKey<Biome>, RegistryKey<VillagerType>> BIOME_TO_TYPE;
	private static RegistryKey<VillagerType> of(String id) { throw new UnsupportedOperationException(); }
	private static VillagerType create(Registry<VillagerType> registry, RegistryKey<VillagerType> key) { throw new UnsupportedOperationException(); }
	public static VillagerType registerAndGetDefault(Registry<VillagerType> registry) { throw new UnsupportedOperationException(); }
	public static RegistryKey<VillagerType> forBiome(RegistryEntry<Biome> biomeEntry) { throw new UnsupportedOperationException(); }
}
