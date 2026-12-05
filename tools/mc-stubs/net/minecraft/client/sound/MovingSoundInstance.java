package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.random.Random;

public abstract class MovingSoundInstance extends AbstractSoundInstance implements TickableSoundInstance {
	private boolean done;
	public MovingSoundInstance(SoundEvent soundEvent, SoundCategory soundCategory, Random random) { throw new UnsupportedOperationException(); }
	public boolean isDone() { throw new UnsupportedOperationException(); }
	protected final void setDone() { throw new UnsupportedOperationException(); }
	public MovingSoundInstance() {}
}
