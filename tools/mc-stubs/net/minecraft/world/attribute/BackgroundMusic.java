package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.MusicSound;
import net.minecraft.sound.MusicType;
import net.minecraft.sound.SoundEvent;
import java.util.Optional;

public record BackgroundMusic(Optional<MusicSound> defaultMusic, Optional<MusicSound> creativeMusic, Optional<MusicSound> underwaterMusic) {
	public static BackgroundMusic EMPTY;
	public static BackgroundMusic DEFAULT;
	public static Codec<BackgroundMusic> CODEC;
	public BackgroundMusic withUnderwater(MusicSound underwater) { throw new UnsupportedOperationException(); }
	public Optional<MusicSound> getCurrent(boolean creative, boolean underwater) { throw new UnsupportedOperationException(); }
}
