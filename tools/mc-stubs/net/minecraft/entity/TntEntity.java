package net.minecraft.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.fluid.FluidState;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.BlockView;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.explosion.ExplosionBehavior;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public class TntEntity extends Entity implements Ownable {
	private static TrackedData<Integer> FUSE;
	private static TrackedData<BlockState> BLOCK_STATE;
	private static short DEFAULT_FUSE;
	private static float DEFAULT_EXPLOSION_POWER;
	private static float MAX_EXPLOSION_POWER;
	private static double SPAWN_VELOCITY_HORIZONTAL;
	private static double SPAWN_VELOCITY_VERTICAL;
	private static double TWO_PI;
	private static BlockState DEFAULT_BLOCK_STATE;
	private static String BLOCK_STATE_NBT_KEY;
	public static String FUSE_NBT_KEY;
	private static String EXPLOSION_POWER_NBT_KEY;
	private static ExplosionBehavior TELEPORTED_EXPLOSION_BEHAVIOR;
	private LazyEntityReference<LivingEntity> causingEntity;
	private boolean teleported;
	private float explosionPower;
	public TntEntity(EntityType<? extends TntEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public TntEntity(World world, double x, double y, double z, LivingEntity igniter) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void explode() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public LivingEntity getOwner() { throw new UnsupportedOperationException(); }
	public void copyFrom(Entity original) { throw new UnsupportedOperationException(); }
	public void setFuse(int fuse) { throw new UnsupportedOperationException(); }
	public int getFuse() { throw new UnsupportedOperationException(); }
	public void setBlockState(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState() { throw new UnsupportedOperationException(); }
	private void setTeleported(boolean teleported) { throw new UnsupportedOperationException(); }
	public Entity teleportTo(TeleportTarget teleportTarget) { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public TntEntity() {}
}
