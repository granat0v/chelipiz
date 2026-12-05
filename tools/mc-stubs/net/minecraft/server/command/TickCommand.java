package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.TimeArgumentType;
import net.minecraft.server.ServerTickManager;
import net.minecraft.text.Text;
import net.minecraft.util.TimeHelper;
import java.util.Arrays;
import java.util.Locale;

public class TickCommand {
	private static float MAX_TICK_RATE;
	private static String DEFAULT_TICK_RATE_STRING;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static String format(long nanos) { throw new UnsupportedOperationException(); }
	private static int executeRate(ServerCommandSource source, float rate) { throw new UnsupportedOperationException(); }
	private static int executeQuery(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeSprint(ServerCommandSource source, int ticks) { throw new UnsupportedOperationException(); }
	private static int executeFreeze(ServerCommandSource source, boolean frozen) { throw new UnsupportedOperationException(); }
	private static int executeStep(ServerCommandSource source, int steps) { throw new UnsupportedOperationException(); }
	private static int executeStopStep(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	private static int executeStopSprint(ServerCommandSource source) { throw new UnsupportedOperationException(); }
}
