package net.minecraft.client.render.model.json;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.AxisRotation;
import java.util.function.UnaryOperator;

public interface ModelVariantOperator extends UnaryOperator<ModelVariant> {
	public static final ModelVariantOperator.Settings<AxisRotation> ROTATION_X = null;
	public static final ModelVariantOperator.Settings<AxisRotation> ROTATION_Y = null;
	public static final ModelVariantOperator.Settings<AxisRotation> ROTATION_GETTER = null;
	public static final ModelVariantOperator.Settings<Identifier> MODEL = null;
	public static final ModelVariantOperator.Settings<Boolean> UV_LOCK = null;
	default ModelVariantOperator then(ModelVariantOperator variant) { throw new UnsupportedOperationException(); }
	interface Settings<T> {
		ModelVariant apply(ModelVariant variant, T value);
		default ModelVariantOperator withValue(T value) { throw new UnsupportedOperationException(); }
	}
}
