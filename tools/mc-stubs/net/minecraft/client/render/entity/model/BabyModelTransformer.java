package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.UnaryOperator;

public record BabyModelTransformer(boolean scaleHead, float babyYHeadOffset, float babyZHeadOffset, float babyHeadScale, float babyBodyScale, float bodyYOffset, Set<String> headParts) implements ModelTransformer {
	public ModelData apply(ModelData modelData) { throw new UnsupportedOperationException(); }
}
