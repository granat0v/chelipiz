package net.minecraft.entity.projectile;

import net.minecraft.block.BlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.fluid.FluidState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.explosion.Explosion;

public class WitherSkullEntity extends ExplosiveProjectileEntity {
	private static float CHARGED_DRAG;
	private static float EXPLOSION_POWER;
	private static float OWNER_DAMAGE;
	private static float MAGIC_DAMAGE;
	private static float OWNER_HEAL_ON_KILL;
	private static float MAX_EXPLOSION_RESISTANCE;
	private static int WITHER_DURATION_NORMAL;
	private static int WITHER_DURATION_HARD;
	private static int WITHER_AMPLIFIER;
	private static TrackedData<Boolean> CHARGED;
	public WitherSkullEntity(EntityType<? extends WitherSkullEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public WitherSkullEntity(World world, LivingEntity owner, Vec3d velocity) { throw new UnsupportedOperationException(); }
	protected float getDrag() { throw new UnsupportedOperationException(); }
	public boolean isOnFire() { throw new UnsupportedOperationException(); }
	public float getEffectiveExplosionResistance(Explosion explosion, BlockView world, BlockPos pos, BlockState blockState, FluidState fluidState, float max) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean isCharged() { throw new UnsupportedOperationException(); }
	public void setCharged(boolean charged) { throw new UnsupportedOperationException(); }
	protected boolean isBurning() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public WitherSkullEntity() {}
}
