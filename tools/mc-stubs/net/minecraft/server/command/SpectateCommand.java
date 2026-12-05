package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;

public class SpectateCommand {
	private static SimpleCommandExceptionType SPECTATE_SELF_EXCEPTION;
	private static DynamicCommandExceptionType NOT_SPECTATOR_EXCEPTION;
	private static DynamicCommandExceptionType CANNOT_SPECTATE_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int execute(ServerCommandSource source, Entity entity, ServerPlayerEntity player) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
