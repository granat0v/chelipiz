package net.minecraft.entity.vehicle;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FurnaceBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class FurnaceMinecartEntity extends AbstractMinecartEntity {
	private static TrackedData<Boolean> LIT;
	private static int FUEL_PER_ITEM;
	private static int MAX_FUEL;
	private static double SPEED_FACTOR_NORMAL;
	private static double SPEED_FACTOR_WATER;
	private static double PUSH_VEC_ALIGN_MIN_SPEED_SQ;
	private static double PUSH_VEC_ALIGN_MIN_LENGTH_SQ;
	private static float SMOKE_PARTICLE_Y_OFFSET;
	private static int SMOKE_PARTICLE_CHANCE;
	private static float SLOWDOWN_WITH_PUSH;
	private static float SLOWDOWN_WITHOUT_PUSH;
	private static float WATER_SLOWDOWN;
	private int fuel;
	public Vec3d pushVec;
	public FurnaceMinecartEntity(EntityType<? extends FurnaceMinecartEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public boolean isSelfPropelling() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected double getMaxSpeed(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected Item asItem() { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	protected Vec3d applySlowdown(Vec3d velocity) { throw new UnsupportedOperationException(); }
	private Vec3d alignPushVec(Vec3d velocity) { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean addFuel(Vec3d playerPos, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected boolean isLit() { throw new UnsupportedOperationException(); }
	protected void setLit(boolean lit) { throw new UnsupportedOperationException(); }
	public BlockState getDefaultContainedBlock() { throw new UnsupportedOperationException(); }
	public FurnaceMinecartEntity() {}
}
