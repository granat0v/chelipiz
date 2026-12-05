package net.minecraft.client.render.item.property.numeric;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.util.HeldItemContext;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.MoonPhase;
import net.minecraft.world.attribute.EnvironmentAttributes;

public class TimeProperty extends NeedleAngleState implements NumericProperty {
	public static MapCodec<TimeProperty> CODEC;
	private TimeProperty.Source source;
	private Random random;
	private NeedleAngleState.Angler angler;
	public TimeProperty(boolean wobble, TimeProperty.Source source) { throw new UnsupportedOperationException(); }
	protected float getAngle(ItemStack stack, ClientWorld world, int seed, HeldItemContext context) { throw new UnsupportedOperationException(); }
	public MapCodec<TimeProperty> getCodec() { throw new UnsupportedOperationException(); }
	public enum Source implements StringIdentifiable {
		RANDOM, DAYTIME, MOON_PHASE;
		Source() {}
		public static Codec<TimeProperty.Source> CODEC;
		private String name;
		Source(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		float getAngle(ClientWorld world, ItemStack stack, HeldItemContext heldItemContext, Random random) { throw new UnsupportedOperationException(); }
	}
	public TimeProperty() {}
}
