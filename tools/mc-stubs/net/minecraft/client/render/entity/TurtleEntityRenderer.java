package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.TurtleEntityModel;
import net.minecraft.client.render.entity.state.TurtleEntityRenderState;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.util.Identifier;

public class TurtleEntityRenderer extends AgeableMobEntityRenderer<TurtleEntity, TurtleEntityRenderState, TurtleEntityModel> {
	private static Identifier TEXTURE;
	public TurtleEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	protected float getShadowRadius(TurtleEntityRenderState turtleEntityRenderState) { throw new UnsupportedOperationException(); }
	public TurtleEntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public void updateRenderState(TurtleEntity turtleEntity, TurtleEntityRenderState turtleEntityRenderState, float f) { throw new UnsupportedOperationException(); }
	public Identifier getTexture(TurtleEntityRenderState turtleEntityRenderState) { throw new UnsupportedOperationException(); }
	public TurtleEntityRenderer() {}
}
