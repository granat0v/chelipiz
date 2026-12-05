package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.BiomeAdditionsSound;
import net.minecraft.sound.BiomeMoodSound;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.dynamic.Codecs;
import java.util.List;
import java.util.Optional;

public record AmbientSounds(Optional<RegistryEntry<SoundEvent>> loop, Optional<BiomeMoodSound> mood, List<BiomeAdditionsSound> additions) {
	public static AmbientSounds DEFAULT;
	public static AmbientSounds CAVE;
	public static Codec<AmbientSounds> CODEC;
}
