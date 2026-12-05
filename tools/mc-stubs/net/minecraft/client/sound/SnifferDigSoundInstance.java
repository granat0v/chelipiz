package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class SnifferDigSoundInstance extends MovingSoundInstance {
	private static float PITCH;
	private static float VOLUME;
	private SnifferEntity sniffer;
	public SnifferDigSoundInstance(SnifferEntity sniffer) { throw new UnsupportedOperationException(); }
	public boolean canPlay() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public SnifferDigSoundInstance() {}
}
