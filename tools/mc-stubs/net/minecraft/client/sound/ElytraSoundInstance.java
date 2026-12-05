package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;

public class ElytraSoundInstance extends MovingSoundInstance {
	public static int FADE_TICKS;
	private ClientPlayerEntity player;
	private int tickCount;
	public ElytraSoundInstance(ClientPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public ElytraSoundInstance() {}
}
