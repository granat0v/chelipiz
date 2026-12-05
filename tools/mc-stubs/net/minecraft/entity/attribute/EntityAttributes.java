package net.minecraft.entity.attribute;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class EntityAttributes {
	public static double DEFAULT_ATTACK_SPEED;
	public static RegistryEntry<EntityAttribute> ARMOR;
	public static RegistryEntry<EntityAttribute> ARMOR_TOUGHNESS;
	public static RegistryEntry<EntityAttribute> ATTACK_DAMAGE;
	public static RegistryEntry<EntityAttribute> ATTACK_KNOCKBACK;
	public static RegistryEntry<EntityAttribute> ATTACK_SPEED;
	public static RegistryEntry<EntityAttribute> BLOCK_BREAK_SPEED;
	public static RegistryEntry<EntityAttribute> BLOCK_INTERACTION_RANGE;
	public static RegistryEntry<EntityAttribute> BURNING_TIME;
	public static RegistryEntry<EntityAttribute> CAMERA_DISTANCE;
	public static RegistryEntry<EntityAttribute> EXPLOSION_KNOCKBACK_RESISTANCE;
	public static RegistryEntry<EntityAttribute> ENTITY_INTERACTION_RANGE;
	public static RegistryEntry<EntityAttribute> FALL_DAMAGE_MULTIPLIER;
	public static RegistryEntry<EntityAttribute> FLYING_SPEED;
	public static RegistryEntry<EntityAttribute> FOLLOW_RANGE;
	public static RegistryEntry<EntityAttribute> GRAVITY;
	public static RegistryEntry<EntityAttribute> JUMP_STRENGTH;
	public static RegistryEntry<EntityAttribute> KNOCKBACK_RESISTANCE;
	public static RegistryEntry<EntityAttribute> LUCK;
	public static RegistryEntry<EntityAttribute> MAX_ABSORPTION;
	public static RegistryEntry<EntityAttribute> MAX_HEALTH;
	public static RegistryEntry<EntityAttribute> MINING_EFFICIENCY;
	public static RegistryEntry<EntityAttribute> MOVEMENT_EFFICIENCY;
	public static RegistryEntry<EntityAttribute> MOVEMENT_SPEED;
	public static RegistryEntry<EntityAttribute> OXYGEN_BONUS;
	public static RegistryEntry<EntityAttribute> SAFE_FALL_DISTANCE;
	public static RegistryEntry<EntityAttribute> SCALE;
	public static RegistryEntry<EntityAttribute> SNEAKING_SPEED;
	public static RegistryEntry<EntityAttribute> SPAWN_REINFORCEMENTS;
	public static RegistryEntry<EntityAttribute> STEP_HEIGHT;
	public static RegistryEntry<EntityAttribute> SUBMERGED_MINING_SPEED;
	public static RegistryEntry<EntityAttribute> SWEEPING_DAMAGE_RATIO;
	public static RegistryEntry<EntityAttribute> TEMPT_RANGE;
	public static RegistryEntry<EntityAttribute> WATER_MOVEMENT_EFFICIENCY;
	public static RegistryEntry<EntityAttribute> WAYPOINT_TRANSMIT_RANGE;
	public static RegistryEntry<EntityAttribute> WAYPOINT_RECEIVE_RANGE;
	private static RegistryEntry<EntityAttribute> register(String id, EntityAttribute attribute) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<EntityAttribute> registerAndGetDefault(Registry<EntityAttribute> registry) { throw new UnsupportedOperationException(); }
}
