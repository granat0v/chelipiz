package net.minecraft.entity.projectile.thrown;

import it.unimi.dsi.fastutil.doubles.DoubleDoubleImmutablePair;
import net.minecraft.block.AbstractCandleBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.CampfireBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.AxolotlEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potions;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import java.util.function.Predicate;

public abstract class PotionEntity extends ThrownItemEntity {
	public static double POTION_EXPLOSION_RADIUS;
	protected static double WATER_POTION_EXPLOSION_SQUARED_RADIUS;
	public static Predicate<LivingEntity> AFFECTED_BY_WATER;
	private static int INSTANT_EFFECT_WORLD_EVENT;
	private static int NORMAL_EFFECT_WORLD_EVENT;
	private static double ENTITY_SEARCH_Y_EXPAND;
	public PotionEntity(EntityType<? extends PotionEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public PotionEntity(EntityType<? extends PotionEntity> type, World world, LivingEntity owner, ItemStack stack) { throw new UnsupportedOperationException(); }
	public PotionEntity(EntityType<? extends PotionEntity> type, World world, double x, double y, double z, ItemStack stack) { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	private void explodeWaterPotion(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected abstract void spawnAreaEffectCloud(ServerWorld world, ItemStack stack, HitResult hitResult);
	private void extinguishFire(BlockPos pos) { throw new UnsupportedOperationException(); }
	public DoubleDoubleImmutablePair getKnockback(LivingEntity target, DamageSource source) { throw new UnsupportedOperationException(); }
	public PotionEntity() {}
}
