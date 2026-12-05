package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.MathHelper;

public abstract class AbstractBeeSoundInstance extends MovingSoundInstance {
	private static float MIN_PITCH;
	private static float MAX_PITCH;
	private static float MIN_VOLUME;
	protected BeeEntity bee;
	private boolean replaced;
	public AbstractBeeSoundInstance(BeeEntity entity, SoundEvent sound, SoundCategory soundCategory) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private float getMinPitch() { throw new UnsupportedOperationException(); }
	private float getMaxPitch() { throw new UnsupportedOperationException(); }
	public boolean shouldAlwaysPlay() { throw new UnsupportedOperationException(); }
	public boolean canPlay() { throw new UnsupportedOperationException(); }
	protected abstract MovingSoundInstance getReplacement();
	protected abstract boolean shouldReplace();
	public AbstractBeeSoundInstance() {}
}
