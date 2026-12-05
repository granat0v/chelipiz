package net.minecraft.world.attribute;

import com.mojang.serialization.Codec;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.Interpolator;
import net.minecraft.world.MoonPhase;
import java.util.List;

public interface EnvironmentAttributeTypes {
	public static final EnvironmentAttributeType<Boolean> BOOLEAN = null;
	public static final EnvironmentAttributeType<TriState> TRI_STATE = null;
	public static final EnvironmentAttributeType<Float> FLOAT = null;
	public static final EnvironmentAttributeType<Float> ANGLE_DEGREES = null;
	public static final EnvironmentAttributeType<Integer> RGB_COLOR = null;
	public static final EnvironmentAttributeType<Integer> ARGB_COLOR = null;
	public static final EnvironmentAttributeType<MoonPhase> MOON_PHASE = null;
	public static final EnvironmentAttributeType<Activity> ACTIVITY = null;
	public static final EnvironmentAttributeType<BedRule> BED_RULE = null;
	public static final EnvironmentAttributeType<ParticleEffect> PARTICLE = null;
	public static final EnvironmentAttributeType<List<AmbientParticle>> AMBIENT_PARTICLES = null;
	public static final EnvironmentAttributeType<BackgroundMusic> BACKGROUND_MUSIC = null;
	public static final EnvironmentAttributeType<AmbientSounds> AMBIENT_SOUNDS = null;
	public static final Codec<EnvironmentAttributeType<?>> CODEC = null;
	static EnvironmentAttributeType<?> registerAndGetDefault(Registry<EnvironmentAttributeType<?>> registry) { throw new UnsupportedOperationException(); }
	private static <Value>EnvironmentAttributeType<Value> register(String path, EnvironmentAttributeType<Value> type) { throw new UnsupportedOperationException(); }
}
