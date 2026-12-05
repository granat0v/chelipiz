package net.minecraft.client.render.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class BlockStateManagers {
	private static StateManager<Block, BlockState> ITEM_FRAME;
	private static StateManager<Block, BlockState> GLOW_ITEM_FRAME;
	private static Identifier GLOW_ITEM_FRAME_ID;
	private static Identifier ITEM_FRAME_ID;
	private static Map<Identifier, StateManager<Block, BlockState>> STATIC_MANAGERS;
	private static StateManager<Block, BlockState> createItemFrameStateManager() { throw new UnsupportedOperationException(); }
	public static BlockState getStateForItemFrame(boolean hasGlow, boolean hasMap) { throw new UnsupportedOperationException(); }
	static Function<Identifier, StateManager<Block, BlockState>> createIdToManagerMapper() { throw new UnsupportedOperationException(); }
}
