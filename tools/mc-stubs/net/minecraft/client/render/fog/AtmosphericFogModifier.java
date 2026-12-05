package net.minecraft.client.render.fog;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.CameraOverride;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.LightType;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.biome.Biome;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

public class AtmosphericFogModifier extends FogModifier {
	private static int MIN_VIEW_DISTANCE;
	private static float FOG_START_OFFSET;
	private static float FOG_END_OFFSET;
	private float fogMultiplier;
	public int getFogColor(ClientWorld world, Camera camera, int viewDistance, float skyDarkness) { throw new UnsupportedOperationException(); }
	private static int applyWeatherToSkyColor(int i, float f, float g) { throw new UnsupportedOperationException(); }
	public void applyStartEndModifier(FogData data, Camera camera, ClientWorld clientWorld, float f, RenderTickCounter renderTickCounter) { throw new UnsupportedOperationException(); }
	private void updateFogMultiplier(Camera camera, ClientWorld clientWorld, RenderTickCounter renderTickCounter) { throw new UnsupportedOperationException(); }
	public boolean shouldApply(CameraSubmersionType submersionType, Entity cameraEntity) { throw new UnsupportedOperationException(); }
}
