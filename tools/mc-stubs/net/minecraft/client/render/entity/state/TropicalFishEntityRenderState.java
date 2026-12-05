package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.passive.TropicalFishEntity;

public class TropicalFishEntityRenderState extends LivingEntityRenderState {
	public TropicalFishEntity.Pattern variety;
	public int baseColor;
	public int patternColor;
}
