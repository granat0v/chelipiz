package net.minecraft.server.command;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.argument.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public class LootCommand {
	private static DynamicCommandExceptionType NO_HELD_ITEMS_EXCEPTION;
	private static DynamicCommandExceptionType NO_LOOT_TABLE_ENTITY_EXCEPTION;
	private static DynamicCommandExceptionType NO_LOOT_TABLE_BLOCK_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	private static <T extends ArgumentBuilder<ServerCommandSource, T>>T addTargetArguments(T rootArgument, LootCommand.SourceConstructor sourceConstructor) { throw new UnsupportedOperationException(); }
	private static Inventory getBlockInventory(ServerCommandSource source, BlockPos pos) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeInsert(ServerCommandSource source, BlockPos targetPos, List<ItemStack> stacks, LootCommand.FeedbackMessage messageSender) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static boolean insert(Inventory inventory, ItemStack stack) { throw new UnsupportedOperationException(); }
	private static int executeBlock(ServerCommandSource source, BlockPos targetPos, int slot, int stackCount, List<ItemStack> stacks, LootCommand.FeedbackMessage messageSender) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static boolean itemsMatch(ItemStack first, ItemStack second) { throw new UnsupportedOperationException(); }
	private static int executeGive(Collection<ServerPlayerEntity> players, List<ItemStack> stacks, LootCommand.FeedbackMessage messageSender) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static void replace(Entity entity, List<ItemStack> stacks, int slot, int stackCount, List<ItemStack> addedStacks) { throw new UnsupportedOperationException(); }
	private static int executeReplace(Collection<? extends Entity> targets, int slot, int stackCount, List<ItemStack> stacks, LootCommand.FeedbackMessage messageSender) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeSpawn(ServerCommandSource source, Vec3d pos, List<ItemStack> stacks, LootCommand.FeedbackMessage messageSender) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static void sendDroppedFeedback(ServerCommandSource source, List<ItemStack> stacks) { throw new UnsupportedOperationException(); }
	private static void sendDroppedFeedback(ServerCommandSource source, List<ItemStack> stacks, RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
	private static ItemStack getHeldItem(ServerCommandSource source, EquipmentSlot slot) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeMine(CommandContext<ServerCommandSource> context, BlockPos pos, ItemStack stack, LootCommand.Target constructor) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeKill(CommandContext<ServerCommandSource> context, Entity entity, LootCommand.Target constructor) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeLoot(CommandContext<ServerCommandSource> context, RegistryEntry<LootTable> lootTable, LootCommand.Target constructor) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeFish(CommandContext<ServerCommandSource> context, RegistryEntry<LootTable> lootTable, BlockPos pos, ItemStack stack, LootCommand.Target constructor) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int getFeedbackMessageSingle(CommandContext<ServerCommandSource> context, RegistryEntry<LootTable> lootTable, LootWorldContext lootContextParameters, LootCommand.Target constructor) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	interface FeedbackMessage {
		void accept(List<ItemStack> items) throws CommandSyntaxException;
	}
	interface SourceConstructor {
		ArgumentBuilder<ServerCommandSource, ?> construct(ArgumentBuilder<ServerCommandSource, ?> builder, LootCommand.Target target);
	}
	interface Target {
		int accept(CommandContext<ServerCommandSource> context, List<ItemStack> items, LootCommand.FeedbackMessage messageSender) throws CommandSyntaxException;
	}
}
