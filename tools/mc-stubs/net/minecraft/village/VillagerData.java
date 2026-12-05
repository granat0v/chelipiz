package net.minecraft.village;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;

public record VillagerData(RegistryEntry<VillagerType> type, RegistryEntry<VillagerProfession> profession, int level) {
	public static int MIN_LEVEL;
	public static int MAX_LEVEL;
	private static int[] LEVEL_BASE_EXPERIENCE;
	public static Codec<VillagerData> CODEC;
	public static PacketCodec<RegistryByteBuf, VillagerData> PACKET_CODEC;
	public VillagerData withType(RegistryEntry<VillagerType> type) { throw new UnsupportedOperationException(); }
	public VillagerData withType(RegistryEntryLookup.RegistryLookup registries, RegistryKey<VillagerType> typeKey) { throw new UnsupportedOperationException(); }
	public VillagerData withProfession(RegistryEntry<VillagerProfession> profession) { throw new UnsupportedOperationException(); }
	public VillagerData withProfession(RegistryEntryLookup.RegistryLookup registries, RegistryKey<VillagerProfession> professionKey) { throw new UnsupportedOperationException(); }
	public VillagerData withLevel(int level) { throw new UnsupportedOperationException(); }
	public static int getLowerLevelExperience(int level) { throw new UnsupportedOperationException(); }
	public static int getUpperLevelExperience(int level) { throw new UnsupportedOperationException(); }
	public static boolean canLevelUp(int level) { throw new UnsupportedOperationException(); }
}
