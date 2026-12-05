package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.renderer.v1.model.FabricBlockModelPart;
import net.minecraft.client.texture.Sprite;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;
import java.util.List;

public interface BlockModelPart extends FabricBlockModelPart {
	List<BakedQuad> getQuads(Direction side);
	boolean useAmbientOcclusion();
	Sprite particleSprite();
	interface Unbaked extends ResolvableModel {
		BlockModelPart bake(Baker baker);
	}
}
