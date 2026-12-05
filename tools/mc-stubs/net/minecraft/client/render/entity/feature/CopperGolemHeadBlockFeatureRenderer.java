package net.minecraft.client.render.entity.feature;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.*;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

public class CopperGolemHeadBlockFeatureRenderer<S, M> extends FeatureRenderer<S, M> {
	private Function<S, Optional<BlockState>> state;
	private Consumer<MatrixStack> matrixTransformer;
	public CopperGolemHeadBlockFeatureRenderer(FeatureRendererContext<S, M> context, Function<S, Optional<BlockState>> state, Consumer<MatrixStack> matrixTransformer) { throw new UnsupportedOperationException(); }
	public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, S state, float limbAngle, float limbDistance) { throw new UnsupportedOperationException(); }
	public CopperGolemHeadBlockFeatureRenderer() {}
}
