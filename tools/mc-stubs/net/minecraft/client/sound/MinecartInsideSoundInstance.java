package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;

public class MinecartInsideSoundInstance extends HappyGhastRidingSoundInstance {
	private PlayerEntity player;
	private AbstractMinecartEntity minecart;
	private boolean underwater;
	public MinecartInsideSoundInstance(PlayerEntity player, AbstractMinecartEntity minecart, boolean underwater, SoundEvent soundEvent, float f, float g, float h) { throw new UnsupportedOperationException(); }
	protected boolean shouldSwitchToMinVolume() { throw new UnsupportedOperationException(); }
	protected float getVehicleSpeed() { throw new UnsupportedOperationException(); }
	protected boolean isVolumeScalingEnabled() { throw new UnsupportedOperationException(); }
	public MinecartInsideSoundInstance() {}
}
