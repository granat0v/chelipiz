package net.minecraft.server.dedicated.command;

import com.google.common.net.InetAddresses;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.EntitySelector;
import net.minecraft.command.argument.MessageArgumentType;
import net.minecraft.server.BannedIpEntry;
import net.minecraft.server.BannedIpList;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.List;

public class BanIpCommand {
	private static SimpleCommandExceptionType INVALID_IP_EXCEPTION;
	private static SimpleCommandExceptionType ALREADY_BANNED_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int checkIp(ServerCommandSource source, String target, Text reason) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int banIp(ServerCommandSource source, String targetIp, Text reason) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
