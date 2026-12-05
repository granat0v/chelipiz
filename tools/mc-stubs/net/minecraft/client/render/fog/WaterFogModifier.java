package net.minecraft.client.render.fog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.jspecify.annotations.Nullable;

public class WaterFogModifier extends FogModifier {
	public void applyStartEndModifier(FogData data, Camera camera, ClientWorld clientWorld, float f, RenderTickCounter renderTickCounter) { throw new UnsupportedOperationException(); }
	public boolean shouldApply(CameraSubmersionType submersionType, Entity cameraEntity) { throw new UnsupportedOperationException(); }
	public int getFogColor(ClientWorld world, Camera camera, int viewDistance, float skyDarkness) { throw new UnsupportedOperationException(); }
}
