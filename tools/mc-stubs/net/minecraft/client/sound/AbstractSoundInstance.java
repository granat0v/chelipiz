package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;

public abstract class AbstractSoundInstance implements SoundInstance {
	protected Sound sound;
	protected SoundCategory category;
	protected Identifier id;
	protected float volume;
	protected float pitch;
	protected double x;
	protected double y;
	protected double z;
	protected boolean repeat;
	protected int repeatDelay;
	protected SoundInstance.AttenuationType attenuationType;
	protected boolean relative;
	protected Random random;
	public AbstractSoundInstance(SoundEvent sound, SoundCategory category, Random random) { throw new UnsupportedOperationException(); }
	public AbstractSoundInstance(Identifier soundId, SoundCategory category, Random random) { throw new UnsupportedOperationException(); }
	public Identifier getId() { throw new UnsupportedOperationException(); }
	public WeightedSoundSet getSoundSet(SoundManager soundManager) { throw new UnsupportedOperationException(); }
	public Sound getSound() { throw new UnsupportedOperationException(); }
	public SoundCategory getCategory() { throw new UnsupportedOperationException(); }
	public boolean isRepeatable() { throw new UnsupportedOperationException(); }
	public int getRepeatDelay() { throw new UnsupportedOperationException(); }
	public float getVolume() { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public double getX() { throw new UnsupportedOperationException(); }
	public double getY() { throw new UnsupportedOperationException(); }
	public double getZ() { throw new UnsupportedOperationException(); }
	public SoundInstance.AttenuationType getAttenuationType() { throw new UnsupportedOperationException(); }
	public boolean isRelative() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public AbstractSoundInstance() {}
}
