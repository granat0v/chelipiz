package net.minecraft.entity.damage;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.AbstractFireballEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.explosion.Explosion;
import org.jspecify.annotations.Nullable;

public class DamageSources {
	public Registry<DamageType> registry;
	private DamageSource inFire;
	private DamageSource campfire;
	private DamageSource lightningBolt;
	private DamageSource onFire;
	private DamageSource lava;
	private DamageSource hotFloor;
	private DamageSource inWall;
	private DamageSource cramming;
	private DamageSource drown;
	private DamageSource starve;
	private DamageSource cactus;
	private DamageSource fall;
	private DamageSource enderPearl;
	private DamageSource flyIntoWall;
	private DamageSource outOfWorld;
	private DamageSource generic;
	private DamageSource magic;
	private DamageSource wither;
	private DamageSource dragonBreath;
	private DamageSource dryOut;
	private DamageSource sweetBerryBush;
	private DamageSource freeze;
	private DamageSource stalagmite;
	private DamageSource outsideBorder;
	private DamageSource genericKill;
	public DamageSources(DynamicRegistryManager registryManager) { throw new UnsupportedOperationException(); }
	public final DamageSource create(RegistryKey<DamageType> key) { throw new UnsupportedOperationException(); }
	public final DamageSource create(RegistryKey<DamageType> key, Entity attacker) { throw new UnsupportedOperationException(); }
	public final DamageSource create(RegistryKey<DamageType> key, Entity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource inFire() { throw new UnsupportedOperationException(); }
	public DamageSource campfire() { throw new UnsupportedOperationException(); }
	public DamageSource lightningBolt() { throw new UnsupportedOperationException(); }
	public DamageSource onFire() { throw new UnsupportedOperationException(); }
	public DamageSource lava() { throw new UnsupportedOperationException(); }
	public DamageSource hotFloor() { throw new UnsupportedOperationException(); }
	public DamageSource inWall() { throw new UnsupportedOperationException(); }
	public DamageSource cramming() { throw new UnsupportedOperationException(); }
	public DamageSource drown() { throw new UnsupportedOperationException(); }
	public DamageSource starve() { throw new UnsupportedOperationException(); }
	public DamageSource cactus() { throw new UnsupportedOperationException(); }
	public DamageSource fall() { throw new UnsupportedOperationException(); }
	public DamageSource enderPearl() { throw new UnsupportedOperationException(); }
	public DamageSource flyIntoWall() { throw new UnsupportedOperationException(); }
	public DamageSource outOfWorld() { throw new UnsupportedOperationException(); }
	public DamageSource generic() { throw new UnsupportedOperationException(); }
	public DamageSource magic() { throw new UnsupportedOperationException(); }
	public DamageSource wither() { throw new UnsupportedOperationException(); }
	public DamageSource dragonBreath() { throw new UnsupportedOperationException(); }
	public DamageSource dryOut() { throw new UnsupportedOperationException(); }
	public DamageSource sweetBerryBush() { throw new UnsupportedOperationException(); }
	public DamageSource freeze() { throw new UnsupportedOperationException(); }
	public DamageSource stalagmite() { throw new UnsupportedOperationException(); }
	public DamageSource outsideBorder() { throw new UnsupportedOperationException(); }
	public DamageSource genericKill() { throw new UnsupportedOperationException(); }
	public DamageSource fallingBlock(Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource fallingAnvil(Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource fallingStalactite(Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource sting(LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource mobAttack(LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource mobAttackNoAggro(LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource playerAttack(PlayerEntity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource arrow(PersistentProjectileEntity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource trident(Entity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource mobProjectile(Entity source, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource spit(Entity source, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource windCharge(Entity source, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource fireworks(FireworkRocketEntity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource fireball(AbstractFireballEntity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource witherSkull(WitherSkullEntity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource thrown(Entity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource indirectMagic(Entity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource thorns(Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource explosion(Explosion explosion) { throw new UnsupportedOperationException(); }
	public DamageSource explosion(Entity source, Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource sonicBoom(Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource badRespawnPoint(Vec3d position) { throw new UnsupportedOperationException(); }
	public DamageSource maceSmash(Entity attacker) { throw new UnsupportedOperationException(); }
	public DamageSources() {}
}
