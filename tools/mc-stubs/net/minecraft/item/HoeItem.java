package net.minecraft.item;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class HoeItem extends Item {
	private static int TILL_UPDATE_FLAGS;
	protected static Map<Block, Pair<Predicate<ItemUsageContext>, Consumer<ItemUsageContext>>> TILLING_ACTIONS;
	public HoeItem(ToolMaterial material, float attackDamage, float attackSpeed, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public static Consumer<ItemUsageContext> createTillAction(BlockState result) { throw new UnsupportedOperationException(); }
	public static Consumer<ItemUsageContext> createTillAndDropAction(BlockState result, ItemConvertible droppedItem) { throw new UnsupportedOperationException(); }
	public static boolean canTillFarmland(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public HoeItem() {}
}
