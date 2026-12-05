package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.ParrotEntityModel;
import net.minecraft.entity.passive.ParrotEntity;

public class ParrotEntityRenderState extends LivingEntityRenderState {
	public ParrotEntity.Variant variant;
	public float flapAngle;
	public ParrotEntityModel.Pose parrotPose;
}
