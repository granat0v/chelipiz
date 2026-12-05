package net.minecraft.entity;

import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public record EntityDimensions(float width, float height, float eyeHeight, EntityAttachments attachments, boolean fixed) {
	private static float DEFAULT_EYE_HEIGHT_RATIO;
	private static float getDefaultEyeHeight(float height) { throw new UnsupportedOperationException(); }
	public Box getBoxAt(Vec3d pos) { throw new UnsupportedOperationException(); }
	public Box getBoxAt(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public EntityDimensions scaled(float ratio) { throw new UnsupportedOperationException(); }
	public EntityDimensions scaled(float widthRatio, float heightRatio) { throw new UnsupportedOperationException(); }
	public static EntityDimensions changing(float width, float height) { throw new UnsupportedOperationException(); }
	public static EntityDimensions fixed(float width, float height) { throw new UnsupportedOperationException(); }
	public EntityDimensions withEyeHeight(float eyeHeight) { throw new UnsupportedOperationException(); }
	public EntityDimensions withAttachments(EntityAttachments.Builder attachments) { throw new UnsupportedOperationException(); }
}
