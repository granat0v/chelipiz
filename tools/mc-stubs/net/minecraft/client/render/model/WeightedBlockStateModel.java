package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class WeightedBlockStateModel implements BlockStateModel {
	private Pool<BlockStateModel> models;
	private Sprite particleSprite;
	public WeightedBlockStateModel(Pool<BlockStateModel> models) { throw new UnsupportedOperationException(); }
	public Sprite particleSprite() { throw new UnsupportedOperationException(); }
	public void addParts(Random random, List<BlockModelPart> parts) { throw new UnsupportedOperationException(); }
	public record Unbaked(Pool<BlockStateModel.Unbaked> entries) implements BlockStateModel.Unbaked {
		public BlockStateModel bake(Baker baker) { throw new UnsupportedOperationException(); }
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
	}
	public WeightedBlockStateModel() {}
}
