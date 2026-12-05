package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.AxolotlEntity;

public class AxolotlEntityRenderState extends LivingEntityRenderState {
	public AxolotlEntity.Variant variant;
	public float playingDeadValue;
	public float isMovingValue;
	public float inWaterValue;
	public float onGroundValue;
}
