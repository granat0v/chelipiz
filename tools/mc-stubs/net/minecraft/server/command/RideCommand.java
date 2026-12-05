package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.text.Text;

public class RideCommand {
	private static DynamicCommandExceptionType NOT_RIDING_EXCEPTION;
	private static Dynamic2CommandExceptionType ALREADY_RIDING_EXCEPTION;
	private static Dynamic2CommandExceptionType GENERIC_FAILURE_EXCEPTION;
	private static SimpleCommandExceptionType CANT_RIDE_PLAYERS_EXCEPTION;
	private static SimpleCommandExceptionType RIDE_LOOP_EXCEPTION;
	private static SimpleCommandExceptionType WRONG_DIMENSION_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeMount(ServerCommandSource source, Entity rider, Entity vehicle) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeDismount(ServerCommandSource source, Entity rider) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
