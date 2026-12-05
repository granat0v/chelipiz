package net.minecraft.world.attribute.timeline;

import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.MoonPhase;
import net.minecraft.world.attribute.BooleanModifier;
import net.minecraft.world.attribute.ColorModifier;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.attribute.FloatModifier;
import net.minecraft.world.dimension.DimensionType;

public interface Timelines {
	public static final RegistryKey<Timeline> DAY = null;
	public static final RegistryKey<Timeline> MOON = null;
	public static final RegistryKey<Timeline> VILLAGER_SCHEDULE = null;
	public static final RegistryKey<Timeline> EARLY_GAME = null;
	public static final float DAY_SKY_LIGHT_INTENSITY = 0f;
	public static final float NIGHT_SKY_LIGHT_INTENSITY = 0f;
	public static final int NIGHT_SKY_LIGHT_COLOR = 0;
	public static final float NIGHT_FOG_DENSITY = 0f;
	public static final int TRANSPARENT_COLOR = 0;
	public static final int NIGHT_FOG_COLOR = 0;
	public static final int NIGHT_CLOUD_COLOR = 0;
	static void bootstrap(Registerable<Timeline> registry) { throw new UnsupportedOperationException(); }
	private static RegistryKey<Timeline> key(String path) { throw new UnsupportedOperationException(); }
}
