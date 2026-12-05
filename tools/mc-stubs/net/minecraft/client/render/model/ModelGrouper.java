package net.minecraft.client.render.model;

import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.state.property.Property;
import java.util.*;

public class ModelGrouper {
	public static int NO_GROUP;
	private static int FIRST_GROUP;
	public static Object2IntMap<BlockState> group(BlockColors colors, BlockStatesLoader.LoadedModels definition) { throw new UnsupportedOperationException(); }
	record GroupKey(Object equalityGroup, List<Object> coloringValues) {
		public static ModelGrouper.GroupKey of(BlockState state, BlockStateModel.UnbakedGrouped model, List<Property<?>> properties) { throw new UnsupportedOperationException(); }
		private static List<Object> getColoringValues(BlockState state, List<Property<?>> properties) { throw new UnsupportedOperationException(); }
	}
}
