package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import java.util.Arrays;
import java.util.Collection;

public class AngleArgumentType implements ArgumentType<AngleArgumentType.Angle> {
	private static Collection<String> EXAMPLES;
	public static SimpleCommandExceptionType INCOMPLETE_ANGLE_EXCEPTION;
	public static SimpleCommandExceptionType INVALID_ANGLE_EXCEPTION;
	public static AngleArgumentType angle() { throw new UnsupportedOperationException(); }
	public static float getAngle(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public AngleArgumentType.Angle parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static final class Angle {
		private float angle;
		private boolean relative;
		public Angle(float angle, boolean relative) { throw new UnsupportedOperationException(); }
		public float getAngle(ServerCommandSource source) { throw new UnsupportedOperationException(); }
		public Angle() {}
	}
}
