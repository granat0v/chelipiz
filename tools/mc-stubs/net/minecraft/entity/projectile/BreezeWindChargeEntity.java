package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.BreezeEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class BreezeWindChargeEntity extends AbstractWindChargeEntity {
	private static float EXPLOSION_POWER;
	public BreezeWindChargeEntity(EntityType<? extends AbstractWindChargeEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public BreezeWindChargeEntity(BreezeEntity breeze, World world) { throw new UnsupportedOperationException(); }
	protected void createExplosion(Vec3d pos) { throw new UnsupportedOperationException(); }
	public BreezeWindChargeEntity() {}
}
