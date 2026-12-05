package net.minecraft.client.sound;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.MathHelper;

public class HappyGhastRidingSoundInstance extends MovingSoundInstance {
	private PlayerEntity player;
	private Entity vehicle;
	private boolean wasSubmerged;
	private float minVolume;
	private float maxVolume;
	private float volumeMultiplier;
	public HappyGhastRidingSoundInstance(PlayerEntity player, Entity entity, boolean bl, SoundEvent soundEvent, SoundCategory soundCategory, float f, float g, float h) { throw new UnsupportedOperationException(); }
	public boolean canPlay() { throw new UnsupportedOperationException(); }
	public boolean shouldAlwaysPlay() { throw new UnsupportedOperationException(); }
	protected boolean shouldSwitchToMinVolume() { throw new UnsupportedOperationException(); }
	protected float getVehicleSpeed() { throw new UnsupportedOperationException(); }
	protected boolean isVolumeScalingEnabled() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public HappyGhastRidingSoundInstance() {}
}
