package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.text.Text;

public record CoordinateArgument(boolean relative, double value) {
	private static char TILDE;
	public static SimpleCommandExceptionType MISSING_COORDINATE;
	public static SimpleCommandExceptionType MISSING_BLOCK_POSITION;
	public double toAbsoluteCoordinate(double offset) { throw new UnsupportedOperationException(); }
	public static CoordinateArgument parse(StringReader reader, boolean centerIntegers) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static CoordinateArgument parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static boolean isRelative(StringReader reader) { throw new UnsupportedOperationException(); }
	public boolean isRelative() { throw new UnsupportedOperationException(); }
}
