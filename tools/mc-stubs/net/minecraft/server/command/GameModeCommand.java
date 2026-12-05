package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.GameModeArgumentType;
import net.minecraft.command.permission.PermissionCheck;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.world.GameMode;
import net.minecraft.world.rule.GameRules;
import java.util.Collection;
import java.util.Collections;

public class GameModeCommand {
	public static PermissionCheck PERMISSION_CHECK;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static void sendFeedback(ServerCommandSource source, ServerPlayerEntity player, GameMode gameMode) { throw new UnsupportedOperationException(); }
	private static int execute(CommandContext<ServerCommandSource> context, Collection<ServerPlayerEntity> targets, GameMode gameMode) { throw new UnsupportedOperationException(); }
	public static void execute(ServerPlayerEntity target, GameMode gameMode) { throw new UnsupportedOperationException(); }
	private static boolean execute(ServerCommandSource source, ServerPlayerEntity target, GameMode gameMode) { throw new UnsupportedOperationException(); }
}
