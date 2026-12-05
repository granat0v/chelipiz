package net.minecraft.client.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.FabricModel;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Unit;
import java.util.List;
import java.util.function.Function;

public abstract class Model<S> implements FabricModel<S> {
	protected ModelPart root;
	protected Function<Identifier, RenderLayer> layerFactory;
	private List<ModelPart> parts;
	public Model(ModelPart root, Function<Identifier, RenderLayer> layerFactory) { throw new UnsupportedOperationException(); }
	public final RenderLayer getLayer(Identifier texture) { throw new UnsupportedOperationException(); }
	public final void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay, int color) { throw new UnsupportedOperationException(); }
	public final void render(MatrixStack matrices, VertexConsumer vertices, int light, int overlay) { throw new UnsupportedOperationException(); }
	public final ModelPart getRootPart() { throw new UnsupportedOperationException(); }
	public final List<ModelPart> getParts() { throw new UnsupportedOperationException(); }
	public void setAngles(S state) { throw new UnsupportedOperationException(); }
	public final void resetTransforms() { throw new UnsupportedOperationException(); }
	public static class SinglePartModel extends Model<Unit> {
		public SinglePartModel(ModelPart part, Function<Identifier, RenderLayer> layerFactory) { throw new UnsupportedOperationException(); }
		public void setAngles(Unit unit) { throw new UnsupportedOperationException(); }
		public SinglePartModel() {}
	}
	public Model() {}
}
