package net.minecraft.entity.projectile.thrown;

import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class LingeringPotionEntity extends PotionEntity {
	private static float CLOUD_INITIAL_RADIUS;
	private static float CLOUD_RADIUS_ON_USE;
	private static int CLOUD_WAIT_TIME;
	public LingeringPotionEntity(EntityType<? extends LingeringPotionEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public LingeringPotionEntity(World world, LivingEntity owner, ItemStack stack) { throw new UnsupportedOperationException(); }
	public LingeringPotionEntity(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected Item getDefaultItem() { throw new UnsupportedOperationException(); }
	public void spawnAreaEffectCloud(ServerWorld world, ItemStack stack, HitResult hitResult) { throw new UnsupportedOperationException(); }
	public LingeringPotionEntity() {}
}
