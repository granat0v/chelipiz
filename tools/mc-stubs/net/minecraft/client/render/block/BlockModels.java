package net.minecraft.client.render.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.renderer.v1.model.FabricBlockModels;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.model.BakedModelManager;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.texture.Sprite;
import java.util.Map;

public class BlockModels implements FabricBlockModels {
	private Map<BlockState, BlockStateModel> models;
	private BakedModelManager modelManager;
	public BlockModels(BakedModelManager modelManager) { throw new UnsupportedOperationException(); }
	public Sprite getModelParticleSprite(BlockState state) { throw new UnsupportedOperationException(); }
	public BlockStateModel getModel(BlockState state) { throw new UnsupportedOperationException(); }
	public BakedModelManager getModelManager() { throw new UnsupportedOperationException(); }
	public void setModels(Map<BlockState, BlockStateModel> models) { throw new UnsupportedOperationException(); }
	public BlockModels() {}
}
