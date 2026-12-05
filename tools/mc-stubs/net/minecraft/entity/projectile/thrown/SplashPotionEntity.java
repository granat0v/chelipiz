package net.minecraft.entity.projectile.thrown;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import java.util.List;

public class SplashPotionEntity extends PotionEntity {
	private static double EXPLOSION_RADIUS_SQUARED;
	private static double EFFECT_RADIUS_DIVISOR;
	private static int MIN_EFFECT_DURATION;
	private static float DURATION_ROUNDING_OFFSET;
	public SplashPotionEntity(EntityType<? extends SplashPotionEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public SplashPotionEntity(World world, LivingEntity owner, ItemStack stack) { throw new UnsupportedOperationException(); }
	public SplashPotionEntity(World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected Item getDefaultItem() { throw new UnsupportedOperationException(); }
	public void spawnAreaEffectCloud(ServerWorld world, ItemStack stack, HitResult hitResult) { throw new UnsupportedOperationException(); }
	public SplashPotionEntity() {}
}
