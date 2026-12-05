package net.minecraft.entity.projectile;

import net.minecraft.block.AbstractBlock;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class LlamaSpitEntity extends ProjectileEntity {
	private static float DRAG;
	private static float ENTITY_HIT_DAMAGE;
	private static int SPAWN_PARTICLE_COUNT;
	private static double SPAWN_PARTICLE_VELOCITY_BASE;
	private static double SPAWN_PARTICLE_VELOCITY_STEP;
	public LlamaSpitEntity(EntityType<? extends LlamaSpitEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public LlamaSpitEntity(World world, LlamaEntity owner) { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void onEntityHit(EntityHitResult entityHitResult) { throw new UnsupportedOperationException(); }
	protected void onBlockHit(BlockHitResult blockHitResult) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public LlamaSpitEntity() {}
}
