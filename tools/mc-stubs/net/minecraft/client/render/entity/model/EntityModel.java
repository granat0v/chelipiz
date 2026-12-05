package net.minecraft.client.render.entity.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.util.Identifier;
import java.util.function.Function;

public abstract class EntityModel<T> extends Model<T> {
	public static float RIDING_Y_OFFSET;
	public EntityModel(ModelPart root) { throw new UnsupportedOperationException(); }
	public EntityModel(ModelPart modelPart, Function<Identifier, RenderLayer> function) { throw new UnsupportedOperationException(); }
	public EntityModel() {}
}
