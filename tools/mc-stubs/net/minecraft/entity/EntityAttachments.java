package net.minecraft.entity;

import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class EntityAttachments {
	private Map<EntityAttachmentType, List<Vec3d>> points;
	public EntityAttachments(Map<EntityAttachmentType, List<Vec3d>> points) { throw new UnsupportedOperationException(); }
	public static EntityAttachments of(float width, float height) { throw new UnsupportedOperationException(); }
	public static Builder builder() { throw new UnsupportedOperationException(); }
	public EntityAttachments scale(float xScale, float yScale, float zScale) { throw new UnsupportedOperationException(); }
	public Vec3d getPointNullable(EntityAttachmentType type, int index, float yaw) { throw new UnsupportedOperationException(); }
	public Vec3d getPoint(EntityAttachmentType type, int index, float yaw) { throw new UnsupportedOperationException(); }
	public Vec3d getPointOrDefault(EntityAttachmentType type) { throw new UnsupportedOperationException(); }
	public Vec3d getPointOrDefault(EntityAttachmentType type, int index, float yaw) { throw new UnsupportedOperationException(); }
	private static Vec3d rotatePoint(Vec3d point, float yaw) { throw new UnsupportedOperationException(); }
	public static class Builder {
		private Map<EntityAttachmentType, List<Vec3d>> points;
		public Builder() { throw new UnsupportedOperationException(); }
		public Builder add(EntityAttachmentType type, float x, float y, float z) { throw new UnsupportedOperationException(); }
		public Builder add(EntityAttachmentType type, Vec3d point) { throw new UnsupportedOperationException(); }
		public EntityAttachments build(float width, float height) { throw new UnsupportedOperationException(); }
	}
	public EntityAttachments() {}
}
