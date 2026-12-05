package net.minecraft.world.border;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.Entity;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import java.util.ArrayList;
import java.util.List;

public class WorldBorder extends PersistentState {
	public static double STATIC_AREA_SIZE;
	public static double MAX_CENTER_COORDINATES;
	private static int DEFAULT_MAX_RADIUS;
	private static double BOUNDS_EPSILON;
	private static float NO_TICK_PROGRESS;
	public static Codec<WorldBorder> CODEC;
	public static PersistentStateType<WorldBorder> TYPE;
	private WorldBorder.Properties properties;
	private boolean initialized;
	private List<WorldBorderListener> listeners;
	private double damagePerBlock;
	private double safeZone;
	private int warningTime;
	private int warningBlocks;
	private double centerX;
	private double centerZ;
	private int maxRadius;
	private WorldBorder.Area area;
	public WorldBorder() { throw new UnsupportedOperationException(); }
	public WorldBorder(WorldBorder.Properties properties) { throw new UnsupportedOperationException(); }
	public boolean contains(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean contains(Vec3d pos) { throw new UnsupportedOperationException(); }
	public boolean contains(ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public boolean contains(Box box) { throw new UnsupportedOperationException(); }
	private boolean contains(double minX, double minZ, double maxX, double maxZ) { throw new UnsupportedOperationException(); }
	public boolean contains(double x, double z) { throw new UnsupportedOperationException(); }
	public boolean contains(double x, double z, double margin) { throw new UnsupportedOperationException(); }
	public BlockPos clampFloored(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPos clampFloored(Vec3d pos) { throw new UnsupportedOperationException(); }
	public BlockPos clampFloored(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public Vec3d clamp(Vec3d pos) { throw new UnsupportedOperationException(); }
	public Vec3d clamp(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public double getDistanceInsideBorder(Entity entity) { throw new UnsupportedOperationException(); }
	public double getDistanceInsideBorder(double x, double z) { throw new UnsupportedOperationException(); }
	public boolean canCollide(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	public WorldBorderStage getStage() { throw new UnsupportedOperationException(); }
	public double getBoundWest() { throw new UnsupportedOperationException(); }
	public double getBoundWest(float tickProgress) { throw new UnsupportedOperationException(); }
	public double getBoundNorth() { throw new UnsupportedOperationException(); }
	public double getBoundNorth(float tickProgress) { throw new UnsupportedOperationException(); }
	public double getBoundEast() { throw new UnsupportedOperationException(); }
	public double getBoundEast(float tickProgress) { throw new UnsupportedOperationException(); }
	public double getBoundSouth() { throw new UnsupportedOperationException(); }
	public double getBoundSouth(float tickProgress) { throw new UnsupportedOperationException(); }
	public double getCenterX() { throw new UnsupportedOperationException(); }
	public double getCenterZ() { throw new UnsupportedOperationException(); }
	public void setCenter(double x, double z) { throw new UnsupportedOperationException(); }
	public double getSize() { throw new UnsupportedOperationException(); }
	public long getSizeLerpTime() { throw new UnsupportedOperationException(); }
	public double getSizeLerpTarget() { throw new UnsupportedOperationException(); }
	public void setSize(double size) { throw new UnsupportedOperationException(); }
	public void interpolateSize(double fromSize, double toSize, long timeDuration, long timeStart) { throw new UnsupportedOperationException(); }
	protected List<WorldBorderListener> getListeners() { throw new UnsupportedOperationException(); }
	public void addListener(WorldBorderListener listener) { throw new UnsupportedOperationException(); }
	public void removeListener(WorldBorderListener listener) { throw new UnsupportedOperationException(); }
	public void setMaxRadius(int maxRadius) { throw new UnsupportedOperationException(); }
	public int getMaxRadius() { throw new UnsupportedOperationException(); }
	public double getSafeZone() { throw new UnsupportedOperationException(); }
	public void setSafeZone(double safeZone) { throw new UnsupportedOperationException(); }
	public double getDamagePerBlock() { throw new UnsupportedOperationException(); }
	public void setDamagePerBlock(double damagePerBlock) { throw new UnsupportedOperationException(); }
	public double getShrinkingSpeed() { throw new UnsupportedOperationException(); }
	public int getWarningTime() { throw new UnsupportedOperationException(); }
	public void setWarningTime(int warningTime) { throw new UnsupportedOperationException(); }
	public int getWarningBlocks() { throw new UnsupportedOperationException(); }
	public void setWarningBlocks(int warningBlocks) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void ensureInitialized(long time) { throw new UnsupportedOperationException(); }
	public VoxelShape asVoxelShape() { throw new UnsupportedOperationException(); }
	interface Area {
		double getBoundWest(float tickProgress);
		double getBoundEast(float tickProgress);
		double getBoundNorth(float tickProgress);
		double getBoundSouth(float tickProgress);
		double getSize();
		double getShrinkingSpeed();
		long getSizeLerpTime();
		double getSizeLerpTarget();
		WorldBorderStage getStage();
		void onMaxRadiusChanged();
		void onCenterChanged();
		WorldBorder.Area getAreaInstance();
		VoxelShape asVoxelShape();
	}
	class MovingArea implements WorldBorder.Area {
		private double oldSize;
		private double newSize;
		private long timeEnd;
		private long timeStart;
		private double timeDuration;
		private long remainingTimeDuration;
		private double currentSize;
		private double lastSize;
		public MovingArea(double oldSize, double newSize, long timeDuration, long timeStart) { throw new UnsupportedOperationException(); }
		public double getBoundWest(float tickProgress) { throw new UnsupportedOperationException(); }
		public double getBoundNorth(float tickProgress) { throw new UnsupportedOperationException(); }
		public double getBoundEast(float tickProgress) { throw new UnsupportedOperationException(); }
		public double getBoundSouth(float tickProgress) { throw new UnsupportedOperationException(); }
		public double getSize() { throw new UnsupportedOperationException(); }
		public double getLastSize() { throw new UnsupportedOperationException(); }
		private double computeCurrentSize() { throw new UnsupportedOperationException(); }
		public double getShrinkingSpeed() { throw new UnsupportedOperationException(); }
		public long getSizeLerpTime() { throw new UnsupportedOperationException(); }
		public double getSizeLerpTarget() { throw new UnsupportedOperationException(); }
		public WorldBorderStage getStage() { throw new UnsupportedOperationException(); }
		public void onCenterChanged() { throw new UnsupportedOperationException(); }
		public void onMaxRadiusChanged() { throw new UnsupportedOperationException(); }
		public WorldBorder.Area getAreaInstance() { throw new UnsupportedOperationException(); }
		public VoxelShape asVoxelShape() { throw new UnsupportedOperationException(); }
		public MovingArea() {}
	}
	class StaticArea implements WorldBorder.Area {
		private double size;
		private double boundWest;
		private double boundNorth;
		private double boundEast;
		private double boundSouth;
		private VoxelShape shape;
		public StaticArea(double size) { throw new UnsupportedOperationException(); }
		public double getBoundWest(float tickProgress) { throw new UnsupportedOperationException(); }
		public double getBoundEast(float tickProgress) { throw new UnsupportedOperationException(); }
		public double getBoundNorth(float tickProgress) { throw new UnsupportedOperationException(); }
		public double getBoundSouth(float tickProgress) { throw new UnsupportedOperationException(); }
		public double getSize() { throw new UnsupportedOperationException(); }
		public WorldBorderStage getStage() { throw new UnsupportedOperationException(); }
		public double getShrinkingSpeed() { throw new UnsupportedOperationException(); }
		public long getSizeLerpTime() { throw new UnsupportedOperationException(); }
		public double getSizeLerpTarget() { throw new UnsupportedOperationException(); }
		private void recalculateBounds() { throw new UnsupportedOperationException(); }
		public void onMaxRadiusChanged() { throw new UnsupportedOperationException(); }
		public void onCenterChanged() { throw new UnsupportedOperationException(); }
		public WorldBorder.Area getAreaInstance() { throw new UnsupportedOperationException(); }
		public VoxelShape asVoxelShape() { throw new UnsupportedOperationException(); }
		public StaticArea() {}
	}
	public record Properties(double centerX, double centerZ, double damagePerBlock, double safeZone, int warningBlocks, int warningTime, double size, long lerpTime, double lerpTarget) {
		public static WorldBorder.Properties DEFAULT;
		public static Codec<WorldBorder.Properties> CODEC;
	}
}
