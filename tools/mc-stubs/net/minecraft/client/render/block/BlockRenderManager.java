package net.minecraft.client.render.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.renderer.v1.render.FabricBlockRenderManager;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.render.BlockRenderLayers;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.model.BlockModelPart;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.texture.SpriteHolder;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.fluid.FluidState;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockRenderView;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BlockRenderManager implements SynchronousResourceReloader, FabricBlockRenderManager {
	private BlockModels models;
	private SpriteHolder spriteHolder;
	private BlockModelRenderer blockModelRenderer;
	private FluidRenderer fluidRenderer;
	private Random random;
	private List<BlockModelPart> parts;
	private BlockColors blockColors;
	public BlockRenderManager(BlockModels models, SpriteHolder spriteHolder, BlockColors blockColors) { throw new UnsupportedOperationException(); }
	public BlockModels getModels() { throw new UnsupportedOperationException(); }
	public void renderDamage(BlockState state, BlockPos pos, BlockRenderView world, MatrixStack matrices, VertexConsumer vertexConsumer) { throw new UnsupportedOperationException(); }
	public void renderBlock(BlockState state, BlockPos pos, BlockRenderView world, MatrixStack matrices, VertexConsumer vertexConsumer, boolean cull, List<BlockModelPart> parts) { throw new UnsupportedOperationException(); }
	public void renderFluid(BlockPos pos, BlockRenderView world, VertexConsumer vertexConsumer, BlockState blockState, FluidState fluidState) { throw new UnsupportedOperationException(); }
	public BlockModelRenderer getModelRenderer() { throw new UnsupportedOperationException(); }
	public BlockStateModel getModel(BlockState state) { throw new UnsupportedOperationException(); }
	public void renderBlockAsEntity(BlockState state, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) { throw new UnsupportedOperationException(); }
	public void reload(ResourceManager manager) { throw new UnsupportedOperationException(); }
	public BlockRenderManager() {}
}
