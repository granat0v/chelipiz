package net.minecraft.item;

import com.google.common.collect.ImmutableMap.Builder;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.*;
import net.minecraft.block.enums.ChestType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;

public class AxeItem extends Item {
	private static int STRIP_UPDATE_FLAGS;
	private static int SCRAPE_EVENT_ID;
	private static int WAX_OFF_EVENT_ID;
	protected static Map<Block, Block> STRIPPED_BLOCKS;
	public AxeItem(ToolMaterial material, float attackDamage, float attackSpeed, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	private static boolean shouldCancelStripAttempt(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	private Optional<BlockState> tryStrip(World world, BlockPos pos, PlayerEntity player, BlockState state) { throw new UnsupportedOperationException(); }
	private static void strip(World world, BlockPos pos, PlayerEntity player, BlockState state, SoundEvent sound, int worldEvent) { throw new UnsupportedOperationException(); }
	private Optional<BlockState> getStrippedState(BlockState state) { throw new UnsupportedOperationException(); }
	public AxeItem() {}
}
