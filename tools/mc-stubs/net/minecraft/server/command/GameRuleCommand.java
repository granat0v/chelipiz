package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.text.Text;
import net.minecraft.world.rule.GameRule;
import net.minecraft.world.rule.GameRuleVisitor;
import net.minecraft.world.rule.GameRules;

public class GameRuleCommand {
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
	static <T>LiteralArgumentBuilder<ServerCommandSource> appendRule(GameRule<T> rule, LiteralArgumentBuilder<ServerCommandSource> builder) { throw new UnsupportedOperationException(); }
	private static <T>int executeSet(CommandContext<ServerCommandSource> context, GameRule<T> key) { throw new UnsupportedOperationException(); }
	private static <T>int executeQuery(ServerCommandSource source, GameRule<T> key) { throw new UnsupportedOperationException(); }
}
