package net.minecraft.entity.projectile;

import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.DragonBreathParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.List;

public class DragonFireballEntity extends ExplosiveProjectileEntity {
	public static float DAMAGE_RANGE;
	private static double DAMAGE_RANGE_SQUARED;
	private static float CLOUD_RADIUS;
	private static float CLOUD_RADIUS_ON_USE;
	private static float CLOUD_POTION_DURATION_SCALE;
	private static int INSTANT_DAMAGE_AMPLIFIER;
	private static int CLOUD_WAIT_TIME;
	public DragonFireballEntity(EntityType<? extends DragonFireballEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public DragonFireballEntity(World world, LivingEntity owner, Vec3d velocity) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	protected ParticleEffect getParticleType() { throw new UnsupportedOperationException(); }
	protected boolean isBurning() { throw new UnsupportedOperationException(); }
	public DragonFireballEntity() {}
}
