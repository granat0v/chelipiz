package net.minecraft.client.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

public record ModelTransform(float x, float y, float z, float pitch, float yaw, float roll, float xScale, float yScale, float zScale) {
	public static ModelTransform NONE;
	public static ModelTransform origin(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public static ModelTransform rotation(float pitch, float yaw, float roll) { throw new UnsupportedOperationException(); }
	public static ModelTransform of(float originX, float originY, float originZ, float pitch, float yaw, float roll) { throw new UnsupportedOperationException(); }
	public ModelTransform moveOrigin(float x, float y, float z) { throw new UnsupportedOperationException(); }
	public ModelTransform withScale(float scale) { throw new UnsupportedOperationException(); }
	public ModelTransform scaled(float scale) { throw new UnsupportedOperationException(); }
	public ModelTransform scaled(float xScale, float yScale, float zScale) { throw new UnsupportedOperationException(); }
}
