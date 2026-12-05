package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.model.json.ModelTransformation;
import net.minecraft.client.texture.Sprite;
import net.minecraft.item.ItemDisplayContext;

public record ModelSettings(boolean usesBlockLight, Sprite particleIcon, ModelTransformation transforms) {
	public static ModelSettings resolveSettings(Baker baker, BakedSimpleModel model, ModelTextures textures) { throw new UnsupportedOperationException(); }
	public void addSettings(ItemRenderState.LayerRenderState state, ItemDisplayContext mode) { throw new UnsupportedOperationException(); }
}
