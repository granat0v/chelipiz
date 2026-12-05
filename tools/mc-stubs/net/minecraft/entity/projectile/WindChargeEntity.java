package net.minecraft.entity.projectile;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.ProjectileDeflection;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.explosion.AdvancedExplosionBehavior;
import net.minecraft.world.explosion.ExplosionBehavior;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.Function;

public class WindChargeEntity extends AbstractWindChargeEntity {
	private static ExplosionBehavior EXPLOSION_BEHAVIOR;
	private static float EXPLOSION_POWER;
	private static float MAX_RENDER_DISTANCE_SQUARED_NEW;
	private static int DEFLECT_COOLDOWN_TICKS;
	private int deflectCooldown;
	public WindChargeEntity(EntityType<? extends AbstractWindChargeEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public WindChargeEntity(PlayerEntity player, World world, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public WindChargeEntity(World world, double x, double y, double z, Vec3d velocity) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean deflect(ProjectileDeflection deflection, Entity deflector, LazyEntityReference<Entity> lazyEntityReference, boolean fromAttack) { throw new UnsupportedOperationException(); }
	protected void createExplosion(Vec3d pos) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public WindChargeEntity() {}
}
