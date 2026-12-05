package net.minecraft.block.entity;

import net.minecraft.block.*;
import net.minecraft.block.enums.PistonType;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.state.property.Properties;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.block.OrientationHelper;
import java.util.List;

public class PistonBlockEntity extends BlockEntity {
	private static int PUSH_TICKS;
	private static double THRESHOLD;
	public static double PUSH_OFFSET;
	private static BlockState DEFAULT_PUSHED_BLOCK_STATE;
	private static ThreadLocal<Direction> ENTITY_MOVEMENT_DIRECTION;
	private BlockState pushedBlockState;
	private Direction facing;
	private boolean extending;
	private boolean source;
	private float progress;
	private float lastProgress;
	private long savedWorldTime;
	private int soundCounter;
	public PistonBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public PistonBlockEntity(BlockPos pos, BlockState state, BlockState pushedBlock, Direction facing, boolean extending, boolean source) { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public boolean isExtending() { throw new UnsupportedOperationException(); }
	public Direction getFacing() { throw new UnsupportedOperationException(); }
	public boolean isSource() { throw new UnsupportedOperationException(); }
	public float getProgress(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getRenderOffsetX(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getRenderOffsetY(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getRenderOffsetZ(float tickProgress) { throw new UnsupportedOperationException(); }
	private float getAmountExtended(float prog) { throw new UnsupportedOperationException(); }
	private BlockState getHeadBlockState() { throw new UnsupportedOperationException(); }
	private static void pushEntities(World world, BlockPos pos, float targetProgress, PistonBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static void moveEntity(Direction direction, Entity entity, double distance, Direction movementDirection) { throw new UnsupportedOperationException(); }
	private static void moveEntitiesInHoneyBlock(World world, BlockPos pos, float targetProgress, PistonBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static boolean canMoveEntity(Box box, Entity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	private boolean isPushingHoneyBlock() { throw new UnsupportedOperationException(); }
	public Direction getMovementDirection() { throw new UnsupportedOperationException(); }
	private static double getIntersectionSize(Box box, Direction direction, Box box2) { throw new UnsupportedOperationException(); }
	private static Box offsetHeadBox(BlockPos pos, Box box, PistonBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	private static void push(BlockPos pos, Entity entity, Direction direction, double amount) { throw new UnsupportedOperationException(); }
	public BlockState getPushedBlock() { throw new UnsupportedOperationException(); }
	public void finish() { throw new UnsupportedOperationException(); }
	public void onBlockReplaced(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public Direction getDirection() { throw new UnsupportedOperationException(); }
	public static void tick(World world, BlockPos pos, BlockState state, PistonBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public VoxelShape getCollisionShape(BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public long getSavedWorldTime() { throw new UnsupportedOperationException(); }
	public void setWorld(World world) { throw new UnsupportedOperationException(); }
	public PistonBlockEntity() {}
}
