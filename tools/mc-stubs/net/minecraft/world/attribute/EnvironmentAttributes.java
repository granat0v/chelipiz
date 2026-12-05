package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.world.MoonPhase;
import java.util.List;

public interface EnvironmentAttributes {
	public static final EnvironmentAttribute<Integer> FOG_COLOR_VISUAL = null;
	public static final EnvironmentAttribute<Float> FOG_START_DISTANCE_VISUAL = null;
	public static final EnvironmentAttribute<Float> FOG_END_DISTANCE_VISUAL = null;
	public static final EnvironmentAttribute<Float> SKY_FOG_END_DISTANCE_VISUAL = null;
	public static final EnvironmentAttribute<Float> CLOUD_FOG_END_DISTANCE_VISUAL = null;
	public static final EnvironmentAttribute<Integer> WATER_FOG_COLOR_VISUAL = null;
	public static final EnvironmentAttribute<Float> WATER_FOG_START_DISTANCE_VISUAL = null;
	public static final EnvironmentAttribute<Float> WATER_FOG_END_DISTANCE_VISUAL = null;
	public static final EnvironmentAttribute<Integer> SKY_COLOR_VISUAL = null;
	public static final EnvironmentAttribute<Integer> SUNRISE_SUNSET_COLOR_VISUAL = null;
	public static final EnvironmentAttribute<Integer> CLOUD_COLOR_VISUAL = null;
	public static final EnvironmentAttribute<Float> CLOUD_HEIGHT_VISUAL = null;
	public static final EnvironmentAttribute<Float> SUN_ANGLE_VISUAL = null;
	public static final EnvironmentAttribute<Float> MOON_ANGLE_VISUAL = null;
	public static final EnvironmentAttribute<Float> STAR_ANGLE_VISUAL = null;
	public static final EnvironmentAttribute<MoonPhase> MOON_PHASE_VISUAL = null;
	public static final EnvironmentAttribute<Float> STAR_BRIGHTNESS_VISUAL = null;
	public static final EnvironmentAttribute<Integer> SKY_LIGHT_COLOR_VISUAL = null;
	public static final EnvironmentAttribute<Float> SKY_LIGHT_FACTOR_VISUAL = null;
	public static final EnvironmentAttribute<ParticleEffect> DEFAULT_DRIPSTONE_PARTICLE_VISUAL = null;
	public static final EnvironmentAttribute<List<AmbientParticle>> AMBIENT_PARTICLES_VISUAL = null;
	public static final EnvironmentAttribute<BackgroundMusic> BACKGROUND_MUSIC_AUDIO = null;
	public static final EnvironmentAttribute<Float> MUSIC_VOLUME_AUDIO = null;
	public static final EnvironmentAttribute<AmbientSounds> AMBIENT_SOUNDS_AUDIO = null;
	public static final EnvironmentAttribute<Boolean> FIREFLY_BUSH_SOUNDS_AUDIO = null;
	public static final EnvironmentAttribute<Float> SKY_LIGHT_LEVEL_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> CAN_START_RAID_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> WATER_EVAPORATES_GAMEPLAY = null;
	public static final EnvironmentAttribute<BedRule> BED_RULE_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> RESPAWN_ANCHOR_WORKS_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> NETHER_PORTAL_SPAWNS_PIGLIN_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> FAST_LAVA_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> INCREASED_FIRE_BURNOUT_GAMEPLAY = null;
	public static final EnvironmentAttribute<TriState> EYEBLOSSOM_OPEN_GAMEPLAY = null;
	public static final EnvironmentAttribute<Float> TURTLE_EGG_HATCH_CHANCE_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> PIGLINS_ZOMBIFY_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> SNOW_GOLEM_MELTS_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> CREAKING_ACTIVE_GAMEPLAY = null;
	public static final EnvironmentAttribute<Float> SURFACE_SLIME_SPAWN_CHANCE_GAMEPLAY = null;
	public static final EnvironmentAttribute<Float> CAT_WAKING_UP_GIFT_CHANCE_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> BEES_STAY_IN_HIVE_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> MONSTERS_BURN_GAMEPLAY = null;
	public static final EnvironmentAttribute<Boolean> CAN_PILLAGER_PATROL_SPAWN_GAMEPLAY = null;
	public static final EnvironmentAttribute<Activity> VILLAGER_ACTIVITY_GAMEPLAY = null;
	public static final EnvironmentAttribute<Activity> BABY_VILLAGER_ACTIVITY_GAMEPLAY = null;
	public static final Codec<EnvironmentAttribute<?>> CODEC = null;
	static EnvironmentAttribute<?> registerAndGetDefault(Registry<EnvironmentAttribute<?>> registry) { throw new UnsupportedOperationException(); }
	private static <Value>EnvironmentAttribute<Value> register(String path, EnvironmentAttribute.Builder<Value> builder) { throw new UnsupportedOperationException(); }
}
