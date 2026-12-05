package net.minecraft.entity.projectile.thrown;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ExperienceBottleEntity extends ThrownItemEntity {
	private static int MIN_EXPERIENCE;
	private static int EXPERIENCE_RANDOM_RANGE;
	private static int BREAK_WORLD_EVENT;
	private static int EXPERIENCE_PARTICLE_COLOR;
	public ExperienceBottleEntity(EntityType<? extends ExperienceBottleEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ExperienceBottleEntity(World world, LivingEntity owner, ItemStack stack) { throw new UnsupportedOperationException(); }
	public ExperienceBottleEntity(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected Item getDefaultItem() { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	public ExperienceBottleEntity() {}
}
