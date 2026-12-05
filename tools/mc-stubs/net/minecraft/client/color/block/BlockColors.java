package net.minecraft.client.color.block;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.*;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.client.color.world.BiomeColors;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Property;
import net.minecraft.util.collection.IdList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.world.BlockRenderView;
import net.minecraft.world.World;
import net.minecraft.world.biome.GrassColors;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Set;

public class BlockColors {
	private static int NO_COLOR;
	public static int PLACED_LILY_PAD;
	public static int LILY_PAD;
	private static int SPRUCE_LEAVES_COLOR;
	private static int BIRCH_LEAVES_COLOR;
	private static int DEFAULT_FOLIAGE_COLOR;
	private static int DEFAULT_DRY_FOLIAGE_COLOR;
	private static int ATTACHED_STEM_COLOR;
	private IdList<BlockColorProvider> providers;
	private Map<Block, Set<Property<?>>> properties;
	public static BlockColors create() { throw new UnsupportedOperationException(); }
	public int getParticleColor(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getColor(BlockState state, BlockRenderView world, BlockPos pos, int tintIndex) { throw new UnsupportedOperationException(); }
	public void registerColorProvider(BlockColorProvider provider, Block... blocks) { throw new UnsupportedOperationException(); }
	private void registerColorProperties(Set<Property<?>> colorProperties, Block... blocks) { throw new UnsupportedOperationException(); }
	private void registerColorProperty(Property<?> property, Block... blocks) { throw new UnsupportedOperationException(); }
	public Set<Property<?>> getProperties(Block block) { throw new UnsupportedOperationException(); }
}
