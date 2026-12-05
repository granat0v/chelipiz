package net.minecraft.client.render.fog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.jspecify.annotations.Nullable;

public abstract class FogModifier {
	public abstract void applyStartEndModifier(FogData data, Camera camera, ClientWorld clientWorld, float f, RenderTickCounter renderTickCounter);
	public boolean isColorSource() { throw new UnsupportedOperationException(); }
	public int getFogColor(ClientWorld world, Camera camera, int viewDistance, float skyDarkness) { throw new UnsupportedOperationException(); }
	public boolean isDarknessModifier() { throw new UnsupportedOperationException(); }
	public float applyDarknessModifier(LivingEntity cameraEntity, float darkness, float tickProgress) { throw new UnsupportedOperationException(); }
	public abstract boolean shouldApply(CameraSubmersionType submersionType, Entity cameraEntity);
}
