package net.minecraft.entity.damage;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public interface DamageTypes {
	public static final RegistryKey<DamageType> IN_FIRE = null;
	public static final RegistryKey<DamageType> CAMPFIRE = null;
	public static final RegistryKey<DamageType> LIGHTNING_BOLT = null;
	public static final RegistryKey<DamageType> ON_FIRE = null;
	public static final RegistryKey<DamageType> LAVA = null;
	public static final RegistryKey<DamageType> HOT_FLOOR = null;
	public static final RegistryKey<DamageType> IN_WALL = null;
	public static final RegistryKey<DamageType> CRAMMING = null;
	public static final RegistryKey<DamageType> DROWN = null;
	public static final RegistryKey<DamageType> STARVE = null;
	public static final RegistryKey<DamageType> CACTUS = null;
	public static final RegistryKey<DamageType> FALL = null;
	public static final RegistryKey<DamageType> ENDER_PEARL = null;
	public static final RegistryKey<DamageType> FLY_INTO_WALL = null;
	public static final RegistryKey<DamageType> OUT_OF_WORLD = null;
	public static final RegistryKey<DamageType> GENERIC = null;
	public static final RegistryKey<DamageType> MAGIC = null;
	public static final RegistryKey<DamageType> WITHER = null;
	public static final RegistryKey<DamageType> DRAGON_BREATH = null;
	public static final RegistryKey<DamageType> DRY_OUT = null;
	public static final RegistryKey<DamageType> SWEET_BERRY_BUSH = null;
	public static final RegistryKey<DamageType> FREEZE = null;
	public static final RegistryKey<DamageType> STALAGMITE = null;
	public static final RegistryKey<DamageType> FALLING_BLOCK = null;
	public static final RegistryKey<DamageType> FALLING_ANVIL = null;
	public static final RegistryKey<DamageType> FALLING_STALACTITE = null;
	public static final RegistryKey<DamageType> STING = null;
	public static final RegistryKey<DamageType> MOB_ATTACK = null;
	public static final RegistryKey<DamageType> MOB_ATTACK_NO_AGGRO = null;
	public static final RegistryKey<DamageType> PLAYER_ATTACK = null;
	public static final RegistryKey<DamageType> SPEAR = null;
	public static final RegistryKey<DamageType> ARROW = null;
	public static final RegistryKey<DamageType> TRIDENT = null;
	public static final RegistryKey<DamageType> MOB_PROJECTILE = null;
	public static final RegistryKey<DamageType> SPIT = null;
	public static final RegistryKey<DamageType> WIND_CHARGE = null;
	public static final RegistryKey<DamageType> FIREWORKS = null;
	public static final RegistryKey<DamageType> FIREBALL = null;
	public static final RegistryKey<DamageType> UNATTRIBUTED_FIREBALL = null;
	public static final RegistryKey<DamageType> WITHER_SKULL = null;
	public static final RegistryKey<DamageType> THROWN = null;
	public static final RegistryKey<DamageType> INDIRECT_MAGIC = null;
	public static final RegistryKey<DamageType> THORNS = null;
	public static final RegistryKey<DamageType> EXPLOSION = null;
	public static final RegistryKey<DamageType> PLAYER_EXPLOSION = null;
	public static final RegistryKey<DamageType> SONIC_BOOM = null;
	public static final RegistryKey<DamageType> BAD_RESPAWN_POINT = null;
	public static final RegistryKey<DamageType> OUTSIDE_BORDER = null;
	public static final RegistryKey<DamageType> GENERIC_KILL = null;
	public static final RegistryKey<DamageType> MACE_SMASH = null;
	static void bootstrap(Registerable<DamageType> registry) { throw new UnsupportedOperationException(); }
	private static RegistryKey<DamageType> of(String id) { throw new UnsupportedOperationException(); }
}
