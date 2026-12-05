package net.minecraft.item;

import com.google.common.collect.ImmutableMap.Builder;
import com.google.common.collect.Maps;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.Map;

public class ShovelItem extends Item {
	private static int PATH_UPDATE_FLAGS;
	private static int CAMPFIRE_EXTINGUISH_EVENT;
	protected static Map<Block, BlockState> PATH_STATES;
	public ShovelItem(ToolMaterial material, float attackDamage, float attackSpeed, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	private BlockState resolveResultState(World world, BlockPos pos, BlockState blockState, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public ShovelItem() {}
}
