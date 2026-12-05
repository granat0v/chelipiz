package net.minecraft.block;

import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.SilverfishEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.rule.GameRules;
import java.util.Map;
import java.util.function.Supplier;

public class InfestedBlock extends Block {
	public static MapCodec<InfestedBlock> CODEC;
	private Block regularBlock;
	private static Map<Block, Block> REGULAR_TO_INFESTED_BLOCK;
	private static Map<BlockState, BlockState> REGULAR_TO_INFESTED_STATE;
	private static Map<BlockState, BlockState> INFESTED_TO_REGULAR_STATE;
	public MapCodec<? extends InfestedBlock> getCodec() { throw new UnsupportedOperationException(); }
	public InfestedBlock(Block regularBlock, AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	public Block getRegularBlock() { throw new UnsupportedOperationException(); }
	public static boolean isInfestable(BlockState block) { throw new UnsupportedOperationException(); }
	private void spawnSilverfish(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void onStacksDropped(BlockState state, ServerWorld world, BlockPos pos, ItemStack tool, boolean dropExperience) { throw new UnsupportedOperationException(); }
	public static BlockState fromRegularState(BlockState regularState) { throw new UnsupportedOperationException(); }
	public BlockState toRegularState(BlockState infestedState) { throw new UnsupportedOperationException(); }
	private static BlockState copyProperties(Map<BlockState, BlockState> stateMap, BlockState fromState, Supplier<BlockState> toStateSupplier) { throw new UnsupportedOperationException(); }
	public InfestedBlock() {}
}
