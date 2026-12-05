package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SnifferEntityModel;
import net.minecraft.client.render.entity.state.SnifferEntityRenderState;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;

public class SnifferEntityRenderer extends AgeableMobEntityRenderer<SnifferEntity, SnifferEntityRenderState, SnifferEntityModel> {
	private static Identifier TEXTURE;
	public SnifferEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(SnifferEntityRenderState snifferEntityRenderState) { throw new UnsupportedOperationException(); }
	public SnifferEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(SnifferEntity snifferEntity, SnifferEntityRenderState snifferEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	protected Box getBoundingBox(SnifferEntity snifferEntity) { throw new UnsupportedOperationException(); }
	public SnifferEntityRenderer() {}
}
