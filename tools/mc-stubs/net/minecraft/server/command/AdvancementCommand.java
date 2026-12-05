package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import net.minecraft.advancement.*;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.RegistryKeyArgumentType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class AdvancementCommand {
	private static DynamicCommandExceptionType GENERIC_EXCEPTION;
	private static Dynamic2CommandExceptionType CRITERION_NOT_FOUND_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeAdvancement(ServerCommandSource source, Collection<ServerPlayerEntity> targets, AdvancementCommand.Operation operation, Collection<AdvancementEntry> selection) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeAdvancement(ServerCommandSource source, Collection<ServerPlayerEntity> targets, AdvancementCommand.Operation operation, Collection<AdvancementEntry> selection, boolean skipSync) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeCriterion(ServerCommandSource source, Collection<ServerPlayerEntity> targets, AdvancementCommand.Operation operation, AdvancementEntry advancement, String criterion) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static List<AdvancementEntry> select(CommandContext<ServerCommandSource> context, AdvancementEntry advancement, AdvancementCommand.Selection selection) { throw new UnsupportedOperationException(); }
	private static void addChildrenRecursivelyToList(PlacedAdvancement parent, List<AdvancementEntry> childList) { throw new UnsupportedOperationException(); }
	static enum Operation {
		GRANT, REVOKE;
		Operation() {}
		private String commandPrefix;
		Operation(String name) { throw new UnsupportedOperationException(); }
		public int processAll(ServerPlayerEntity player, Iterable<AdvancementEntry> advancements, boolean skipSync) { throw new UnsupportedOperationException(); }
		protected boolean processEach(ServerPlayerEntity player, AdvancementEntry advancement) { throw new UnsupportedOperationException(); }
		protected boolean processEachCriterion(ServerPlayerEntity player, AdvancementEntry advancement, String criterion) { throw new UnsupportedOperationException(); }
		protected String getCommandPrefix() { throw new UnsupportedOperationException(); }
	}
	static enum Selection {
		ONLY, THROUGH, FROM, UNTIL, EVERYTHING;
		Selection() {}
		public boolean before;
		public boolean after;
		Selection(boolean before, boolean after) { throw new UnsupportedOperationException(); }
	}
}
