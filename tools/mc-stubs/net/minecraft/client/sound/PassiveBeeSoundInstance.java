package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class PassiveBeeSoundInstance extends AbstractBeeSoundInstance {
	public PassiveBeeSoundInstance(BeeEntity entity) { throw new UnsupportedOperationException(); }
	protected MovingSoundInstance getReplacement() { throw new UnsupportedOperationException(); }
	protected boolean shouldReplace() { throw new UnsupportedOperationException(); }
	public PassiveBeeSoundInstance() {}
}
