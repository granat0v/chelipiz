package net.minecraft.entity.mob;

import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Util;
import java.util.Arrays;

public enum Angriness {
	CALM, AGITATED, ANGRY;
	Angriness() {}
	private static Angriness[] VALUES;
	private int threshold;
	private SoundEvent sound;
	private SoundEvent listeningSound;
	Angriness(int threshold, SoundEvent sound, SoundEvent listeningSound) { throw new UnsupportedOperationException(); }
	public int getThreshold() { throw new UnsupportedOperationException(); }
	public SoundEvent getSound() { throw new UnsupportedOperationException(); }
	public SoundEvent getListeningSound() { throw new UnsupportedOperationException(); }
	public static Angriness getForAnger(int anger) { throw new UnsupportedOperationException(); }
	public boolean isAngry() { throw new UnsupportedOperationException(); }
}
