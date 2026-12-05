package net.minecraft.sound;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;

public record BiomeMoodSound(RegistryEntry<SoundEvent> sound, int tickDelay, int blockSearchExtent, double offset) {
	public static BiomeMoodSound CAVE;
	public static Codec<BiomeMoodSound> CODEC;
}
