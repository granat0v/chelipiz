package net.minecraft.client.render.fog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import org.jspecify.annotations.Nullable;

public class LavaFogModifier extends FogModifier {
	private static int COLOR;
	public int getFogColor(ClientWorld world, Camera camera, int viewDistance, float skyDarkness) { throw new UnsupportedOperationException(); }
	public void applyStartEndModifier(FogData data, Camera camera, ClientWorld clientWorld, float f, RenderTickCounter renderTickCounter) { throw new UnsupportedOperationException(); }
	public boolean shouldApply(CameraSubmersionType submersionType, Entity cameraEntity) { throw new UnsupportedOperationException(); }
}
