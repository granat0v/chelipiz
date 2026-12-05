package net.minecraft.entity.vehicle;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.explosion.Explosion;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;

public class TntMinecartEntity extends AbstractMinecartEntity {
	private static byte PRIME_TNT_STATUS;
	private static String NBT_EXPLOSION_POWER;
	private static String NBT_EXPLOSION_SPEED_FACTOR;
	private static String NBT_FUSE;
	private static float DEFAULT_EXPLOSION_POWER;
	private static float DEFAULT_EXPLOSION_SPEED_FACTOR;
	private static int DEFAULT_FUSE_TICKS;
	private static int FUSE_ON_PRIME;
	private static int FUSE_RANDOM_RANGE;
	private static double MIN_COLLISION_SPEED_SQ;
	private static double MIN_FALL_DISTANCE;
	private static double FALL_POWER_DIVISOR;
	private static double MAX_SPEED_CONTRIBUTION;
	private static float MAX_EXPLOSION_POWER;
	private static float EXPLOSION_RANDOM_SCALE;
	private static float SOUND_VOLUME;
	private static float SOUND_PITCH;
	private DamageSource damageSource;
	private int fuseTicks;
	private float explosionPower;
	private float explosionSpeedFactor;
	public TntMinecartEntity(EntityType<? extends TntMinecartEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public BlockState getDefaultContainedBlock() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void killAndDropSelf(ServerWorld world, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	protected Item asItem() { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	protected void explode(DamageSource damageSource, double speedSquared) { throw new UnsupportedOperationException(); }
	public boolean handleFallDamage(double fallDistance, float damagePerDistance, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public void onActivatorRail(ServerWorld serverWorld, int x, int y, int z, boolean powered) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public void prime(DamageSource source) { throw new UnsupportedOperationException(); }
	public int getFuseTicks() { throw new UnsupportedOperationException(); }
	public boolean isPrimed() { throw new UnsupportedOperationException(); }
	public float getEffectiveExplosionResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState, float max) { throw new UnsupportedOperationException(); }
	public boolean canExplosionDestroyBlock(Explosion explosion, BlockView world, BlockPos pos, BlockState state, float power) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected boolean shouldAlwaysKill(DamageSource source) { throw new UnsupportedOperationException(); }
	private static boolean shouldDetonate(DamageSource source) { throw new UnsupportedOperationException(); }
	public TntMinecartEntity() {}
}
