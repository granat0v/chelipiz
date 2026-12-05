package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public record DefaultPosArgument(CoordinateArgument x, CoordinateArgument y, CoordinateArgument z) implements PosArgument {
	public static DefaultPosArgument DEFAULT_ROTATION;
	public Vec3d getPos(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public Vec2f getRotation(ServerCommandSource source) { throw new UnsupportedOperationException(); }
	public boolean isXRelative() { throw new UnsupportedOperationException(); }
	public boolean isYRelative() { throw new UnsupportedOperationException(); }
	public boolean isZRelative() { throw new UnsupportedOperationException(); }
	public static DefaultPosArgument parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static DefaultPosArgument parse(StringReader reader, boolean centerIntegers) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static DefaultPosArgument absolute(double x, double y, double z) { throw new UnsupportedOperationException(); }
	public static DefaultPosArgument absolute(Vec2f vec) { throw new UnsupportedOperationException(); }
}
