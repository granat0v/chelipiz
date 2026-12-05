package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.argument.TimeArgumentType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.intprovider.IntProvider;

public class WeatherCommand {
	private static int DEFAULT_DURATION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int processDuration(ServerCommandSource source, int duration, IntProvider provider) { throw new UnsupportedOperationException(); }
	private static int executeClear(ServerCommandSource source, int duration) { throw new UnsupportedOperationException(); }
	private static int executeRain(ServerCommandSource source, int duration) { throw new UnsupportedOperationException(); }
	private static int executeThunder(ServerCommandSource source, int duration) { throw new UnsupportedOperationException(); }
}
