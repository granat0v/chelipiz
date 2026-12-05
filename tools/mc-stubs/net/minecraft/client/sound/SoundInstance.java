package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.sound.v1.FabricSoundInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public interface SoundInstance extends FabricSoundInstance {
	Identifier getId();
	WeightedSoundSet getSoundSet(SoundManager soundManager);
	Sound getSound();
	SoundCategory getCategory();
	boolean isRepeatable();
	boolean isRelative();
	int getRepeatDelay();
	float getVolume();
	float getPitch();
	double getX();
	double getY();
	double getZ();
	SoundInstance.AttenuationType getAttenuationType();
	default boolean shouldAlwaysPlay() { throw new UnsupportedOperationException(); }
	default boolean canPlay() { throw new UnsupportedOperationException(); }
	static Random createRandom() { throw new UnsupportedOperationException(); }
	public static enum AttenuationType {
		NONE, LINEAR;
	}
}
