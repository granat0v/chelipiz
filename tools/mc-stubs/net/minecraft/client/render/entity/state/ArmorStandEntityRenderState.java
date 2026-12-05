package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.util.math.EulerAngle;

public class ArmorStandEntityRenderState extends BipedEntityRenderState {
	public float yaw;
	public float timeSinceLastHit;
	public boolean marker;
	public boolean small;
	public boolean showArms;
	public boolean showBasePlate;
	public EulerAngle headRotation;
	public EulerAngle bodyRotation;
	public EulerAngle leftArmRotation;
	public EulerAngle rightArmRotation;
	public EulerAngle leftLegRotation;
	public EulerAngle rightLegRotation;
}
