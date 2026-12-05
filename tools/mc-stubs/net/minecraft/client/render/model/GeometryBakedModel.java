package net.minecraft.client.render.model;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;

public record GeometryBakedModel(BakedGeometry quads, boolean useAmbientOcclusion, Sprite particleSprite) implements BlockModelPart {
	private static Logger LOGGER;
	public static BlockModelPart create(Baker baker, Identifier id, ModelBakeSettings bakeSettings) { throw new UnsupportedOperationException(); }
	public List<BakedQuad> getQuads(Direction side) { throw new UnsupportedOperationException(); }
}
