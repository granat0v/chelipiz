package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.argument.BlockPosArgumentType;
import net.minecraft.entity.ai.pathing.EntityNavigation;
import net.minecraft.entity.ai.pathing.MobNavigation;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class DebugPathCommand {
	private static SimpleCommandExceptionType SOURCE_NOT_MOB_EXCEPTION;
	private static SimpleCommandExceptionType PATH_NOT_FOUND_EXCEPTION;
	private static SimpleCommandExceptionType TARGET_NOT_REACHED_EXCEPTION;
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int execute(ServerCommandSource source, BlockPos pos) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
