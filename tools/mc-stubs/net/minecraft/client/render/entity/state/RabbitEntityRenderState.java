package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.RabbitEntity;

public class RabbitEntityRenderState extends LivingEntityRenderState {
	public float jumpProgress;
	public boolean isToast;
	public RabbitEntity.Variant type;
}
