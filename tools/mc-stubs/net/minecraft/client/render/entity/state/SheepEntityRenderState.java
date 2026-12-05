package net.minecraft.client.render.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.ColorLerper;
import net.minecraft.util.DyeColor;

public class SheepEntityRenderState extends LivingEntityRenderState {
	public float neckAngle;
	public float headAngle;
	public boolean sheared;
	public DyeColor color;
	public boolean rainbow;
	public int getRgbColor() { throw new UnsupportedOperationException(); }
}
