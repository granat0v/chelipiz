package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.ChickenVariant;
public class ChickenEntityRenderState extends LivingEntityRenderState {
	public float flapProgress;
	public float maxWingDeviation;
	public ChickenVariant variant;
}
