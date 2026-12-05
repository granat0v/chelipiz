package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public interface SoundInstanceListener {
	void onSoundPlayed(SoundInstance sound, WeightedSoundSet soundSet, float range);
}
