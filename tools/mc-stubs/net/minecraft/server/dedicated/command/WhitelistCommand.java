package net.minecraft.server.dedicated.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.GameProfileArgumentType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.PlayerConfigEntry;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.Whitelist;
import net.minecraft.server.WhitelistEntry;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import java.util.Collection;

public class WhitelistCommand {
	private static SimpleCommandExceptionType ALREADY_ON_EXCEPTION;
	private static SimpleCommandExceptionType ALREADY_OFF_EXCEPTION;
	private static SimpleCommandExceptionType ADD_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType REMOVE_FAILED_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeReload(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeAdd(ServerCommandSource source, Collection<PlayerConfigEntry> targets) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeRemove(ServerCommandSource source, Collection<PlayerConfigEntry> targets) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeOn(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeOff(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeList(ServerCommandSource source) { throw new UnsupportedOperationException(); }
}
