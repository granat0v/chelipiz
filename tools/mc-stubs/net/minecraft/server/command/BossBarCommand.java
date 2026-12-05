package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.command.argument.IdentifierArgumentType;
import net.minecraft.command.argument.TextArgumentType;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.BossBarManager;
import net.minecraft.entity.boss.CommandBossBar;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Identifier;
import java.util.Collection;
import java.util.Collections;

public class BossBarCommand {
	private static DynamicCommandExceptionType CREATE_FAILED_EXCEPTION;
	private static DynamicCommandExceptionType UNKNOWN_EXCEPTION;
	private static SimpleCommandExceptionType SET_PLAYERS_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType SET_NAME_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType SET_COLOR_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType SET_STYLE_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType SET_VALUE_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType SET_MAX_UNCHANGED_EXCEPTION;
	private static SimpleCommandExceptionType SET_VISIBILITY_UNCHANGED_HIDDEN_EXCEPTION;
	private static SimpleCommandExceptionType SET_VISIBILITY_UNCHANGED_VISIBLE_EXCEPTION;
	public static SuggestionProvider<ServerCommandSource> SUGGESTION_PROVIDER;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess registryAccess) { throw new UnsupportedOperationException(); }
	private static int getValue(ServerCommandSource source, CommandBossBar bossBar) { throw new UnsupportedOperationException(); }
	private static int getMaxValue(ServerCommandSource source, CommandBossBar bossBar) { throw new UnsupportedOperationException(); }
	private static int isVisible(ServerCommandSource source, CommandBossBar bossBar) { throw new UnsupportedOperationException(); }
	private static int getPlayers(ServerCommandSource source, CommandBossBar bossBar) { throw new UnsupportedOperationException(); }
	private static int setVisible(ServerCommandSource source, CommandBossBar bossBar, boolean visible) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int setValue(ServerCommandSource source, CommandBossBar bossBar, int value) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int setMaxValue(ServerCommandSource source, CommandBossBar bossBar, int value) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int setColor(ServerCommandSource source, CommandBossBar bossBar, BossBar.Color color) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int setStyle(ServerCommandSource source, CommandBossBar bossBar, BossBar.Style style) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int setName(ServerCommandSource source, CommandBossBar bossBar, Text name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int setPlayers(ServerCommandSource source, CommandBossBar bossBar, Collection<ServerPlayerEntity> players) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int listBossBars(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int addBossBar(ServerCommandSource source, Identifier name, Text displayName) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int removeBossBar(ServerCommandSource source, CommandBossBar bossBar) { throw new UnsupportedOperationException(); }
	public static CommandBossBar getBossBar(CommandContext<ServerCommandSource> context) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
