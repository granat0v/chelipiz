package net.minecraft.client.render.model.json;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.render.model.SimpleBlockStateModel;
import net.minecraft.client.render.model.WeightedBlockStateModel;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.collection.Weighted;
import java.util.List;

public record WeightedVariant(Pool<ModelVariant> variants) {
	public WeightedVariant apply(ModelVariantOperator operator) { throw new UnsupportedOperationException(); }
	public BlockStateModel.Unbaked toModel() { throw new UnsupportedOperationException(); }
}
