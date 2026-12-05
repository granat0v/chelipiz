package net.minecraft.command.argument;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.command.EntitySelector;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.world.waypoint.ServerWaypoint;

public class WaypointArgument {
	public static SimpleCommandExceptionType INVALID_WAYPOINT_EXCEPTION;
	public static ServerWaypoint getWaypoint(CommandContext<ServerCommandSource> context, String argument) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
