package net.minecraft.client.render.block.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.item.model.special.SpecialModelTypes;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import java.util.Map;

public class LoadedBlockEntityModels {
	public static LoadedBlockEntityModels EMPTY;
	private Map<Block, SpecialModelRenderer<?>> renderers;
	public LoadedBlockEntityModels(Map<Block, SpecialModelRenderer<?>> renderers) { throw new UnsupportedOperationException(); }
	public static LoadedBlockEntityModels fromModels(SpecialModelRenderer.BakeContext context) { throw new UnsupportedOperationException(); }
	public void render(Block block, ItemDisplayContext displayContext, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, int overlay, int outlineColor) { throw new UnsupportedOperationException(); }
	public LoadedBlockEntityModels() {}
}
