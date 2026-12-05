package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;

public class EndLightFlashSoundInstance extends MovingSoundInstance {
	private Camera camera;
	private float lightFlashPitch;
	private float lightFlashYaw;
	public EndLightFlashSoundInstance(SoundEvent soundEvent, SoundCategory category, Random random, Camera camera, float rotationDegreesX, float rotationDegreesY) { throw new UnsupportedOperationException(); }
	private void update() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public EndLightFlashSoundInstance() {}
}
