package net.minecraft.entity;

import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.function.Consumer;

public class PositionInterpolator {
	public static int DEFAULT_INTERPOLATION_DURATION;
	private Entity entity;
	private int lerpDuration;
	private Data data;
	private Vec3d lastPos;
	private Vec2f lastRotation;
	private Consumer<PositionInterpolator> callback;
	public PositionInterpolator(Entity entity) { throw new UnsupportedOperationException(); }
	public PositionInterpolator(Entity entity, int lerpDuration) { throw new UnsupportedOperationException(); }
	public PositionInterpolator(Entity entity, Consumer<PositionInterpolator> callback) { throw new UnsupportedOperationException(); }
	public PositionInterpolator(Entity entity, int lerpDuration, Consumer<PositionInterpolator> callback) { throw new UnsupportedOperationException(); }
	public Vec3d getLerpedPos() { throw new UnsupportedOperationException(); }
	public float getLerpedYaw() { throw new UnsupportedOperationException(); }
	public float getLerpedPitch() { throw new UnsupportedOperationException(); }
	public void refreshPositionAndAngles(Vec3d targetPos, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public boolean isInterpolating() { throw new UnsupportedOperationException(); }
	public void setLerpDuration(int lerpDuration) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void clear() { throw new UnsupportedOperationException(); }
	static class Data {
		protected int step;
		public Vec3d pos;
		public float yaw;
		public float pitch;
		public Data(int step, Vec3d pos, float yaw, float pitch) { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public void addPos(Vec3d delta) { throw new UnsupportedOperationException(); }
		public void addRotation(float yawDelta, float pitchDelta) { throw new UnsupportedOperationException(); }
		public Data() {}
	}
	public PositionInterpolator() {}
}
