package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public record LocalPosArgument(double x, double y, double z) implements PosArgument {
	public static char CARET;
	public Vec3d getPos(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public Vec2f getRotation(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public boolean isXRelative() { throw new UnsupportedOperationException(); }
	public boolean isYRelative() { throw new UnsupportedOperationException(); }
	public boolean isZRelative() { throw new UnsupportedOperationException(); }
	public static LocalPosArgument parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static double readCoordinate(StringReader reader, int startingCursorPos) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
