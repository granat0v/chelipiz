package net.minecraft.client.render.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;

public class EmptyEntityRenderer<T> extends EntityRenderer<T, EntityRenderState> {
	public EmptyEntityRenderer(EntityRendererFactory.Context context) { throw new UnsupportedOperationException(); }
	public EntityRenderState createRenderState() { throw new UnsupportedOperationException(); }
	public EmptyEntityRenderer() {}
}
