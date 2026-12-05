package net.minecraft.world.attribute;

import com.google.common.collect.Sets;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.World;
import net.minecraft.world.attribute.timeline.Timelines;
import java.util.Set;

public class WeatherAttributes {
	public static EnvironmentAttributeMap RAIN_EFFECTS;
	public static EnvironmentAttributeMap THUNDER_EFFECTS;
	private static Set<EnvironmentAttribute<?>> ATTRIBUTES;
	public static void addWeatherAttributes(WorldEnvironmentAttributeAccess.Builder builder, WeatherAccess weather) { throw new UnsupportedOperationException(); }
	private static <Value>void addWeatherAttribute(WorldEnvironmentAttributeAccess.Builder builder, WeatherAccess weather, EnvironmentAttribute<Value> attribute) { throw new UnsupportedOperationException(); }
	public interface WeatherAccess {
		static WeatherAccess ofWorld(World world) { throw new UnsupportedOperationException(); }
		float getRainGradient();
		float getThunderGradient();
	}
}
