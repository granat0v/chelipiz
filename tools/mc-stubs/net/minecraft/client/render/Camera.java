package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.entity.vehicle.MinecartEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributeInterpolator;
import net.minecraft.world.waypoint.TrackedWaypoint;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import java.util.Arrays;

public class Camera implements TrackedWaypoint.YawProvider {
	private static float BASE_CAMERA_DISTANCE;
	private static float CLIP_CORNER_OFFSET;
	private static float SLEEP_VERTICAL_OFFSET;
	private static Vector3f HORIZONTAL;
	private static Vector3f VERTICAL;
	private static Vector3f DIAGONAL;
	private boolean ready;
	private World area;
	private Entity focusedEntity;
	private Vec3d pos;
	private BlockPos.Mutable blockPos;
	private Vector3f horizontalPlane;
	private Vector3f verticalPlane;
	private Vector3f diagonalPlane;
	private float pitch;
	private float yaw;
	private Quaternionf rotation;
	private boolean thirdPerson;
	private float cameraY;
	private float lastCameraY;
	private float lastTickProgress;
	private EnvironmentAttributeInterpolator environmentAttributeInterpolator;
	public void update(World area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickProgress) { throw new UnsupportedOperationException(); }
	public void updateEyeHeight() { throw new UnsupportedOperationException(); }
	private float clipToSpace(float distance) { throw new UnsupportedOperationException(); }
	protected void moveBy(float surge, float heave, float sway) { throw new UnsupportedOperationException(); }
	protected void setRotation(float yaw, float pitch) { throw new UnsupportedOperationException(); }
	protected void setPos(double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected void setPos(Vec3d pos) { throw new UnsupportedOperationException(); }
	public Vec3d getCameraPos() { throw new UnsupportedOperationException(); }
	public BlockPos getBlockPos() { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public float getYaw() { throw new UnsupportedOperationException(); }
	public float getCameraYaw() { throw new UnsupportedOperationException(); }
	public Quaternionf getRotation() { throw new UnsupportedOperationException(); }
	public Entity getFocusedEntity() { throw new UnsupportedOperationException(); }
	public boolean isReady() { throw new UnsupportedOperationException(); }
	public boolean isThirdPerson() { throw new UnsupportedOperationException(); }
	public EnvironmentAttributeInterpolator getEnvironmentAttributeInterpolator() { throw new UnsupportedOperationException(); }
	public Camera.Projection getProjection() { throw new UnsupportedOperationException(); }
	public CameraSubmersionType getSubmersionType() { throw new UnsupportedOperationException(); }
	public Vector3fc getHorizontalPlane() { throw new UnsupportedOperationException(); }
	public Vector3fc getVerticalPlane() { throw new UnsupportedOperationException(); }
	public Vector3fc getDiagonalPlane() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public float getLastTickProgress() { throw new UnsupportedOperationException(); }
	public static class Projection {
		public Vec3d center;
		private Vec3d x;
		private Vec3d y;
		public Projection(Vec3d center, Vec3d x, Vec3d y) { throw new UnsupportedOperationException(); }
		public Vec3d getBottomRight() { throw new UnsupportedOperationException(); }
		public Vec3d getTopRight() { throw new UnsupportedOperationException(); }
		public Vec3d getBottomLeft() { throw new UnsupportedOperationException(); }
		public Vec3d getTopLeft() { throw new UnsupportedOperationException(); }
		public Vec3d getPosition(float factorX, float factorY) { throw new UnsupportedOperationException(); }
		public Projection() {}
	}
}
