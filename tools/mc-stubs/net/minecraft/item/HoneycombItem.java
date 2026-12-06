package net.minecraft.item;

import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableMap;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.entity.SignText;
import net.minecraft.block.enums.ChestType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.Optional;
import java.util.function.Supplier;

public class HoneycombItem extends Item implements SignChangingItem {
	private static int WAX_UPDATE_FLAGS;
	private static int WAX_APPLY_EVENT_ID;
	public static Supplier<BiMap<Block, Block>> UNWAXED_TO_WAXED_BLOCKS;
	public static Supplier<BiMap<Block, Block>> WAXED_TO_UNWAXED_BLOCKS;
	private static String WAXED_COPPER_DOOR_GROUP;
	private static String WAXED_COPPER_TRAPDOOR_GROUP;
	private static String WAXED_COPPER_GOLEM_STATUE_GROUP;
	private static String WAXED_COPPER_CHEST_GROUP;
	private static String WAXED_LIGHTNING_ROD_GROUP;
	private static String WAXED_COPPER_BAR_GROUP;
	private static String WAXED_COPPER_CHAIN_GROUP;
	private static String WAXED_COPPER_LANTERN_GROUP;
	private static String WAXED_COPPER_BLOCK_GROUP;
	public static ImmutableMap<Block, Pair<RecipeCategory, String>> WAXED_RECIPE_GROUPS;
	public HoneycombItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	public static Optional<BlockState> getWaxedState(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean useOnSign(World world, SignBlockEntity signBlockEntity, boolean front, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean canUseOnSignText(SignText signText, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public HoneycombItem() {}
}
