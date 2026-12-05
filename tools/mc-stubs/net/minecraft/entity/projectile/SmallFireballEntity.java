package net.minecraft.entity.projectile;

import net.minecraft.block.AbstractFireBlock;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;

public class SmallFireballEntity extends AbstractFireballEntity {
	private static float ENTITY_HIT_DAMAGE;
	private static float FIRE_DURATION;
	public SmallFireballEntity(EntityType<? extends SmallFireballEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public SmallFireballEntity(World world, LivingEntity owner, Vec3d velocity) { throw new UnsupportedOperationException(); }
	public SmallFireballEntity(World world, double x, double y, double z, Vec3d velocity) { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	protected void onCollision(HitResult hitResult) { throw new UnsupportedOperationException(); }
	public SmallFireballEntity() {}
}
