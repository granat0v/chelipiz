package net.minecraft.entity.projectile.thrown;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.ChickenEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ItemStackParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;
import java.util.Optional;

public class EggEntity extends ThrownItemEntity {
	private static EntityDimensions EMPTY_DIMENSIONS;
	private static byte BREAK_STATUS;
	private static int BREAK_PARTICLE_COUNT;
	private static double BREAK_PARTICLE_SPREAD;
	private static int CHICK_SPAWN_CHANCE;
	private static int QUAD_CHICK_CHANCE;
	private static int QUAD_CHICK_COUNT;
	private static int CHICK_BREEDING_AGE;
	public EggEntity(EntityType<? extends EggEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public EggEntity(World world, LivingEntity owner, ItemStack stack) { throw new UnsupportedOperationException(); }
	public EggEntity(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	protected Item getDefaultItem() { throw new UnsupportedOperationException(); }
	public EggEntity() {}
}
