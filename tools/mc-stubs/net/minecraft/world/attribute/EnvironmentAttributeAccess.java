package net.minecraft.world.attribute;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public interface EnvironmentAttributeAccess {
	public static final EnvironmentAttributeAccess DEFAULT = null;
	<Value>Value getAttributeValue(EnvironmentAttribute<Value> attribute);
	default <Value>Value getAttributeValue(EnvironmentAttribute<Value> attribute, BlockPos pos) { throw new UnsupportedOperationException(); }
	default <Value>Value getAttributeValue(EnvironmentAttribute<Value> attribute, Vec3d pos) { throw new UnsupportedOperationException(); }
	<Value>Value getAttributeValue(EnvironmentAttribute<Value> attribute, Vec3d pos, WeightedAttributeList pool);
}
