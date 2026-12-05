package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.argument.TimeArgumentType;
import net.minecraft.command.argument.Vec2ArgumentType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.world.border.WorldBorder;
import java.util.Locale;

public class WorldBorderCommand {
	private static SimpleCommandExceptionType CENTER_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType SET_FAILED_NO_CHANGE_EXCEPTION;
	private static SimpleCommandExceptionType SET_FAILED_SMALL_EXCEPTION;
	private static SimpleCommandExceptionType SET_FAILED_BIG_EXCEPTION;
	private static SimpleCommandExceptionType SET_FAILED_FAR_EXCEPTION;
	private static SimpleCommandExceptionType WARNING_TIME_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType WARNING_DISTANCE_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType DAMAGE_BUFFER_FAILED_EXCEPTION;
	private static SimpleCommandExceptionType DAMAGE_AMOUNT_FAILED_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int executeBuffer(ServerCommandSource source, float distance) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeDamage(ServerCommandSource source, float damagePerBlock) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeWarningTime(ServerCommandSource source, int time) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeWarningDistance(ServerCommandSource source, int distance) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeGet(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeCenter(ServerCommandSource source, Vec2f pos) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static int executeSet(ServerCommandSource source, double distance, long time) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static String toSeconds(long ticks) { throw new UnsupportedOperationException(); }
}
