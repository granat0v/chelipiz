package net.minecraft.entity.effect;

import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

public class StatusEffects {
	private static int DARKNESS_PADDING_DURATION;
	public static RegistryEntry<StatusEffect> SPEED;
	public static RegistryEntry<StatusEffect> SLOWNESS;
	public static RegistryEntry<StatusEffect> HASTE;
	public static RegistryEntry<StatusEffect> MINING_FATIGUE;
	public static RegistryEntry<StatusEffect> STRENGTH;
	public static RegistryEntry<StatusEffect> INSTANT_HEALTH;
	public static RegistryEntry<StatusEffect> INSTANT_DAMAGE;
	public static RegistryEntry<StatusEffect> JUMP_BOOST;
	public static RegistryEntry<StatusEffect> NAUSEA;
	public static RegistryEntry<StatusEffect> REGENERATION;
	public static RegistryEntry<StatusEffect> RESISTANCE;
	public static RegistryEntry<StatusEffect> FIRE_RESISTANCE;
	public static RegistryEntry<StatusEffect> WATER_BREATHING;
	public static RegistryEntry<StatusEffect> INVISIBILITY;
	public static RegistryEntry<StatusEffect> BLINDNESS;
	public static RegistryEntry<StatusEffect> NIGHT_VISION;
	public static RegistryEntry<StatusEffect> HUNGER;
	public static RegistryEntry<StatusEffect> WEAKNESS;
	public static RegistryEntry<StatusEffect> POISON;
	public static RegistryEntry<StatusEffect> WITHER;
	public static RegistryEntry<StatusEffect> HEALTH_BOOST;
	public static RegistryEntry<StatusEffect> ABSORPTION;
	public static RegistryEntry<StatusEffect> SATURATION;
	public static RegistryEntry<StatusEffect> GLOWING;
	public static RegistryEntry<StatusEffect> LEVITATION;
	public static RegistryEntry<StatusEffect> LUCK;
	public static RegistryEntry<StatusEffect> UNLUCK;
	public static RegistryEntry<StatusEffect> SLOW_FALLING;
	public static RegistryEntry<StatusEffect> CONDUIT_POWER;
	public static RegistryEntry<StatusEffect> DOLPHINS_GRACE;
	public static RegistryEntry<StatusEffect> BAD_OMEN;
	public static RegistryEntry<StatusEffect> HERO_OF_THE_VILLAGE;
	public static RegistryEntry<StatusEffect> DARKNESS;
	public static RegistryEntry<StatusEffect> TRIAL_OMEN;
	public static RegistryEntry<StatusEffect> RAID_OMEN;
	public static RegistryEntry<StatusEffect> WIND_CHARGED;
	public static RegistryEntry<StatusEffect> WEAVING;
	public static RegistryEntry<StatusEffect> OOZING;
	public static RegistryEntry<StatusEffect> INFESTED;
	public static RegistryEntry<StatusEffect> BREATH_OF_THE_NAUTILUS;
	private static RegistryEntry<StatusEffect> register(String id, StatusEffect statusEffect) { throw new UnsupportedOperationException(); }
	public static RegistryEntry<StatusEffect> registerAndGetDefault(Registry<StatusEffect> registry) { throw new UnsupportedOperationException(); }
}
