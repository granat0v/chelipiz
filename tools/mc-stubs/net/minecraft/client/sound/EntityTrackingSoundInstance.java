package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.random.Random;

public class EntityTrackingSoundInstance extends MovingSoundInstance {
	private Entity entity;
	public EntityTrackingSoundInstance(SoundEvent sound, SoundCategory category, float volume, float pitch, Entity entity, long seed) { throw new UnsupportedOperationException(); }
	public boolean canPlay() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public EntityTrackingSoundInstance() {}
}
