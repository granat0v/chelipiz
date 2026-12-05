package net.minecraft.world.attribute;

import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public interface EnvironmentAttributeFunction<Value> {
	interface Constant<Value> extends EnvironmentAttributeFunction<Value> {
		Value applyConstant(Value value);
	}
	interface TimeBased<Value> extends EnvironmentAttributeFunction<Value> {
		Value applyTimeBased(Value value, int time);
	}
	interface Positional<Value> extends EnvironmentAttributeFunction<Value> {
		Value applyPositional(Value value, Vec3d pos, WeightedAttributeList weightedAttributeList);
	}
}
