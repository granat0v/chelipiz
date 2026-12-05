package net.minecraft.world.attribute.timeline;

import net.minecraft.util.math.Interpolator;
import net.minecraft.world.attribute.EnvironmentAttributeFunction;
import net.minecraft.world.attribute.EnvironmentAttributeModifier;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.function.LongSupplier;

public class TrackAttributeModification<Value, Argument> implements EnvironmentAttributeFunction.TimeBased<Value> {
	private EnvironmentAttributeModifier<Value, Argument> modifier;
	private TrackEvaluator<Argument> evaluator;
	private LongSupplier timeSupplier;
	private int lastComputedTick;
	private Argument lastComputedValue;
	public TrackAttributeModification(Optional<Integer> period, EnvironmentAttributeModifier<Value, Argument> modifier, Track<Argument> track, Interpolator<Argument> interpolator, LongSupplier timeSupplier) { throw new UnsupportedOperationException(); }
	public Value applyTimeBased(Value current, int tick) { throw new UnsupportedOperationException(); }
	public TrackAttributeModification() {}
}
