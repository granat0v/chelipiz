package net.minecraft.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.AutomaticItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.function.Predicate;

public class FallingBlockEntity extends Entity {
	private static Logger LOGGER;
	private static BlockState DEFAULT_BLOCK_STATE;
	private static int DEFAULT_TIME;
	private static float DEFAULT_FALL_HURT_AMOUNT;
	private static int DEFAULT_FALL_HURT_MAX;
	private static boolean DEFAULT_DROP_ITEM;
	private static boolean DEFAULT_DESTROYED_ON_LANDING;
	private BlockState blockState;
	public int timeFalling;
	public boolean dropItem;
	private boolean destroyedOnLanding;
	private boolean hurtEntities;
	private int fallHurtMax;
	private float fallHurtAmount;
	public NbtCompound blockEntityData;
	public boolean shouldDupe;
	protected static TrackedData<BlockPos> BLOCK_POS;
	public FallingBlockEntity(EntityType<? extends FallingBlockEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public FallingBlockEntity(World world, double x, double y, double z, BlockState blockState) { throw new UnsupportedOperationException(); }
	public static FallingBlockEntity spawnFromBlock(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isAttackable() { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void setFallingBlockPos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPos getFallingBlockPos() { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void serverTick(ServerWorld serverWorld, Block block) { throw new UnsupportedOperationException(); }
	private void placeBlock(ServerWorld serverWorld, Block block, BlockPos pos, BlockState landedOnState) { throw new UnsupportedOperationException(); }
	private void restoreBlockEntityData(ServerWorld serverWorld, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void onDestroyedOnLanding(Block block, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void setHurtEntities(float fallHurtAmount, int fallHurtMax) { throw new UnsupportedOperationException(); }
	public void setDestroyedOnLanding() { throw new UnsupportedOperationException(); }
	public boolean doesRenderOnFire() { throw new UnsupportedOperationException(); }
	public void populateCrashReport(CrashReportSection section) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState() { throw new UnsupportedOperationException(); }
	protected Text getDefaultName() { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public Entity teleportTo(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	public FallingBlockEntity() {}
}
