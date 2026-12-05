package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;

public class MovingMinecartSoundInstance extends MovingSoundInstance {
	private static float MIN_VOLUME;
	private static float MAX_VOLUME;
	private static float MIN_SPEED_FOR_LERP;
	private static float MAX_DISTANCE;
	private static float DISTANCE_INCREMENT;
	private AbstractMinecartEntity minecart;
	private float distance;
	public MovingMinecartSoundInstance(AbstractMinecartEntity minecart) { throw new UnsupportedOperationException(); }
	public boolean canPlay() { throw new UnsupportedOperationException(); }
	public boolean shouldAlwaysPlay() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public MovingMinecartSoundInstance() {}
}
