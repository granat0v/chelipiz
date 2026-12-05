package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.argument.TimeArgumentType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;

public class TimeCommand {
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int getDayTime(ServerWorld world) { throw new UnsupportedOperationException(); }
	private static int executeQuery(ServerCommandSource source, int time) { throw new UnsupportedOperationException(); }
	public static int executeSet(ServerCommandSource source, int time) { throw new UnsupportedOperationException(); }
	public static int executeAdd(ServerCommandSource source, int time) { throw new UnsupportedOperationException(); }
}
