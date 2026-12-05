package net.minecraft.entity;

import net.minecraft.util.math.Vec3d;
import java.util.List;

public enum EntityAttachmentType {
	PASSENGER, VEHICLE, NAME_TAG, WARDEN_CHEST;
	EntityAttachmentType() {}
	private Point point;
	EntityAttachmentType(Point point) { throw new UnsupportedOperationException(); }
	public List<Vec3d> createPoint(float width, float height) { throw new UnsupportedOperationException(); }
	public interface Point {
		public static final List<Vec3d> NONE = null;
		public static final Point ZERO = null;
		public static final Point AT_HEIGHT = null;
		public static final Point WARDEN_CHEST = null;
		List<Vec3d> create(float width, float height);
	}
}
