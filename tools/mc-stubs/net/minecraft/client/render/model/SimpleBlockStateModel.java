package net.minecraft.client.render.model;

import com.mojang.serialization.Codec;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.json.ModelVariant;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.random.Random;
import java.util.List;

public class SimpleBlockStateModel implements BlockStateModel {
	private BlockModelPart part;
	public SimpleBlockStateModel(BlockModelPart part) { throw new UnsupportedOperationException(); }
	public void addParts(Random random, List<BlockModelPart> parts) { throw new UnsupportedOperationException(); }
	public Sprite particleSprite() { throw new UnsupportedOperationException(); }
	public record Unbaked(ModelVariant variant) implements BlockStateModel.Unbaked {
		public static Codec<SimpleBlockStateModel.Unbaked> CODEC;
		public BlockStateModel bake(Baker baker) { throw new UnsupportedOperationException(); }
		public void resolve(ResolvableModel.Resolver resolver) { throw new UnsupportedOperationException(); }
	}
	public SimpleBlockStateModel() {}
}
