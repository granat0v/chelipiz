package net.minecraft.entity;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.util.math.Vec3d;

public class TrackedPosition {
	private static double COORDINATE_SCALE;
	private Vec3d pos;
	static long pack(double value) { throw new UnsupportedOperationException(); }
	static double unpack(long value) { throw new UnsupportedOperationException(); }
	public Vec3d withDelta(long x, long y, long z) { throw new UnsupportedOperationException(); }
	public long getDeltaX(Vec3d newPos) { throw new UnsupportedOperationException(); }
	public long getDeltaY(Vec3d newPos) { throw new UnsupportedOperationException(); }
	public long getDeltaZ(Vec3d newPos) { throw new UnsupportedOperationException(); }
	public Vec3d subtract(Vec3d other) { throw new UnsupportedOperationException(); }
	public void setPos(Vec3d newPos) { throw new UnsupportedOperationException(); }
	public Vec3d getPos() { throw new UnsupportedOperationException(); }
}
