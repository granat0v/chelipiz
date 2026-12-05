package net.minecraft.entity.projectile.thrown;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class SnowballEntity extends ThrownItemEntity {
	private static byte STATUS_BREAK;
	private static int BLAZE_DAMAGE;
	private static int PARTICLE_COUNT;
	public SnowballEntity(EntityType<? extends SnowballEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public SnowballEntity(World world, LivingEntity owner, ItemStack stack) { throw new UnsupportedOperationException(); }
	public SnowballEntity(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected Item getDefaultItem() { throw new UnsupportedOperationException(); }
	private ParticleEffect getParticleParameters() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	public SnowballEntity() {}
}
