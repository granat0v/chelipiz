package net.minecraft.entity.projectile;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.FlyingItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.explosion.AdvancedExplosionBehavior;
import net.minecraft.world.explosion.ExplosionBehavior;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.Function;

public abstract class AbstractWindChargeEntity extends ExplosiveProjectileEntity implements FlyingItemEntity {
	public static ExplosionBehavior EXPLOSION_BEHAVIOR;
	public static double BLOCK_HIT_EXPLOSION_OFFSET;
	private static int ABOVE_WORLD_EXPLODE_MARGIN;
	private static float ENTITY_HIT_DAMAGE;
	private static float BOUNDING_BOX_Y_OFFSET;
	public AbstractWindChargeEntity(EntityType<? extends AbstractWindChargeEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public AbstractWindChargeEntity(EntityType<? extends AbstractWindChargeEntity> type, World world, Entity owner, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public AbstractWindChargeEntity(EntityType<? extends AbstractWindChargeEntity> entityType, double x, double y, double z, Vec3d velocity, World world) { throw new UnsupportedOperationException(); }
	protected Box calculateDefaultBoundingBox(Vec3d pos) { throw new UnsupportedOperationException(); }
	public boolean collidesWith(Entity other) { throw new UnsupportedOperationException(); }
	protected boolean canHit(Entity entity) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	public void addVelocity(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	protected abstract void createExplosion(Vec3d pos);
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	protected boolean isBurning() { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	protected float getDrag() { throw new UnsupportedOperationException(); }
	protected float getDragInWater() { throw new UnsupportedOperationException(); }
	protected ParticleEffect getParticleType() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public AbstractWindChargeEntity() {}
}
