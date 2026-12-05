package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.mob.IllagerEntity;
import net.minecraft.util.Arm;

public class IllagerEntityRenderState extends LancerEntityRenderState {
	public boolean hasVehicle;
	public boolean attacking;
	public Arm illagerMainArm;
	public IllagerEntity.State illagerState;
	public int crossbowPullTime;
	public float itemUseTime;
	public float handSwingProgress;
}
