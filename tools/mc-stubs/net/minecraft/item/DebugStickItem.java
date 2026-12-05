package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DebugStickStateComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;
import java.util.Collection;

public class DebugStickItem extends Item {
	private static int BLOCK_UPDATE_FLAGS;
	public DebugStickItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public boolean canMine(ItemStack stack, BlockState state, World world, BlockPos pos, LivingEntity user) { throw new UnsupportedOperationException(); }
	public ActionResult useOnBlock(ItemUsageContext context) { throw new UnsupportedOperationException(); }
	private boolean applyDebugAction(PlayerEntity player, BlockState state, WorldAccess world, BlockPos pos, boolean update, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>BlockState cycle(BlockState state, Property<T> property, boolean inverse) { throw new UnsupportedOperationException(); }
	private static <T>T cycle(Iterable<T> elements, T current, boolean inverse) { throw new UnsupportedOperationException(); }
	private static void sendMessage(PlayerEntity player, Text message) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>String getValueString(BlockState state, Property<T> property) { throw new UnsupportedOperationException(); }
	public DebugStickItem() {}
}
