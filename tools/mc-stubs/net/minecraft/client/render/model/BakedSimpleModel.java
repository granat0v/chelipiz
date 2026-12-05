package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.texture.Sprite;
import net.minecraft.item.ItemDisplayContext;
import org.jspecify.annotations.Nullable;

public interface BakedSimpleModel extends SimpleModel {
	public static final boolean DEFAULT_AMBIENT_OCCLUSION = false;
	public static final UnbakedModel.GuiLight DEFAULT_GUI_LIGHT = null;
	UnbakedModel getModel();
	BakedSimpleModel getParent();
	static ModelTextures getTextures(BakedSimpleModel model) { throw new UnsupportedOperationException(); }
	default ModelTextures getTextures() { throw new UnsupportedOperationException(); }
	static boolean getAmbientOcclusion(BakedSimpleModel model) { throw new UnsupportedOperationException(); }
	default boolean getAmbientOcclusion() { throw new UnsupportedOperationException(); }
	static UnbakedModel.GuiLight getGuiLight(BakedSimpleModel model) { throw new UnsupportedOperationException(); }
	default UnbakedModel.GuiLight getGuiLight() { throw new UnsupportedOperationException(); }
	static Geometry getGeometry(BakedSimpleModel model) { throw new UnsupportedOperationException(); }
	default Geometry getGeometry() { throw new UnsupportedOperationException(); }
	default BakedGeometry bakeGeometry(ModelTextures textures, Baker baker, ModelBakeSettings settings) { throw new UnsupportedOperationException(); }
	static Sprite getParticleTexture(ModelTextures textures, Baker baker, SimpleModel model) { throw new UnsupportedOperationException(); }
	default Sprite getParticleTexture(ModelTextures textures, Baker baker) { throw new UnsupportedOperationException(); }
	static Transformation extractTransformation(BakedSimpleModel model, ItemDisplayContext mode) { throw new UnsupportedOperationException(); }
	static ModelTransformation copyTransformations(BakedSimpleModel model) { throw new UnsupportedOperationException(); }
	default ModelTransformation getTransformations() { throw new UnsupportedOperationException(); }
}
