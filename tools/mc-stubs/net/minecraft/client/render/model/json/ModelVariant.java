package net.minecraft.client.render.model.json;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.*;
import net.minecraft.client.render.model.ModelRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.AxisRotation;

public record ModelVariant(Identifier modelId, ModelVariant.ModelState modelState) implements BlockModelPart.Unbaked {
	public static MapCodec<ModelVariant> MAP_CODEC;
	public static Codec<ModelVariant> CODEC;
	public ModelVariant withRotationX(AxisRotation amount) { throw new UnsupportedOperationException(); }
	public ModelVariant withRotationY(AxisRotation amount) { throw new UnsupportedOperationException(); }
	public ModelVariant withRotationZ(AxisRotation axisRotation) { throw new UnsupportedOperationException(); }
	public ModelVariant withUVLock(boolean uvLock) { throw new UnsupportedOperationException(); }
	public ModelVariant withModel(Identifier newModelId) { throw new UnsupportedOperationException(); }
	public ModelVariant setState(ModelVariant.ModelState newState) { throw new UnsupportedOperationException(); }
	public ModelVariant with(ModelVariantOperator variantOperator) { throw new UnsupportedOperationException(); }
	public BlockModelPart bake(Baker baker) { throw new UnsupportedOperationException(); }
	public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
	public record ModelState(AxisRotation x, AxisRotation y, AxisRotation z, boolean uvLock) {
		public static MapCodec<ModelVariant.ModelState> CODEC;
		public static ModelVariant.ModelState DEFAULT;
		public ModelBakeSettings asModelBakeSettings() { throw new UnsupportedOperationException(); }
		public ModelVariant.ModelState setRotationX(AxisRotation amount) { throw new UnsupportedOperationException(); }
		public ModelVariant.ModelState setRotationY(AxisRotation amount) { throw new UnsupportedOperationException(); }
		public ModelVariant.ModelState setRotationZ(AxisRotation axisRotation) { throw new UnsupportedOperationException(); }
		public ModelVariant.ModelState setUVLock(boolean newUvLock) { throw new UnsupportedOperationException(); }
	}
}
