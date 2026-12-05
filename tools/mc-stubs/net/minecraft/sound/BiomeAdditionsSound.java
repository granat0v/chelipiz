package net.minecraft.sound;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;

public record BiomeAdditionsSound(RegistryEntry<SoundEvent> sound, double tickChance) {
	public static Codec<BiomeAdditionsSound> CODEC;
}
