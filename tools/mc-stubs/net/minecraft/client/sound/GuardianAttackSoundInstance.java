package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.mob.GuardianEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;

public class GuardianAttackSoundInstance extends MovingSoundInstance {
	private static float BASE_VOLUME;
	private static float BEAM_PROGRESS_VOLUME_MULTIPLIER;
	private static float BASE_PITCH;
	private static float BEAM_PROGRESS_PITCH_MULTIPLIER;
	private GuardianEntity guardian;
	public GuardianAttackSoundInstance(GuardianEntity guardian) { throw new UnsupportedOperationException(); }
	public boolean canPlay() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public GuardianAttackSoundInstance() {}
}
