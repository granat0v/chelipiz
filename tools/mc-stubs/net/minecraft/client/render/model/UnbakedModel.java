package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public interface UnbakedModel {
	public static final String PARTICLE_TEXTURE = null;
	default Boolean ambientOcclusion() { throw new UnsupportedOperationException(); }
	default UnbakedModel.GuiLight guiLight() { throw new UnsupportedOperationException(); }
	default ModelTransformation transformations() { throw new UnsupportedOperationException(); }
	default ModelTextures.Textures textures() { throw new UnsupportedOperationException(); }
	default Geometry geometry() { throw new UnsupportedOperationException(); }
	default Identifier parent() { throw new UnsupportedOperationException(); }
	enum GuiLight {
		ITEM, BLOCK;
		GuiLight() {}
		private String name;
		GuiLight(String name) { throw new UnsupportedOperationException(); }
		public static UnbakedModel.GuiLight byName(String value) { throw new UnsupportedOperationException(); }
		public boolean isSide() { throw new UnsupportedOperationException(); }
	}
}
