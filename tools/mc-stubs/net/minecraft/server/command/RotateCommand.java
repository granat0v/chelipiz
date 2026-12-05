package net.minecraft.server.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.command.argument.*;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec2f;

public class RotateCommand {
	public static void register(CommandDispatcher<ServerCommandSource> dispatcher) { throw new UnsupportedOperationException(); }
	private static int rotateToPos(ServerCommandSource source, Entity entity, PosArgument pos) { throw new UnsupportedOperationException(); }
	private static int rotateFacingLookTarget(ServerCommandSource source, Entity entity, LookTarget lookTarget) { throw new UnsupportedOperationException(); }
}
