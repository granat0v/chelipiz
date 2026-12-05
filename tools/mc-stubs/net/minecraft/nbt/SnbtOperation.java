package net.minecraft.nbt;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.DynamicOps;
import net.minecraft.text.Text;
import net.minecraft.util.Uuids;
import net.minecraft.util.packrat.CursorExceptionType;
import net.minecraft.util.packrat.ParsingState;
import net.minecraft.util.packrat.Suggestable;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SnbtOperation {
	static CursorExceptionType<CommandSyntaxException> EXPECTED_STRING_UUID_EXCEPTION;
	static CursorExceptionType<CommandSyntaxException> EXPECTED_NUMBER_OR_BOOLEAN_EXCEPTION;
	public static String TRUE;
	public static String FALSE;
	public static Map<SnbtOperation.Type, SnbtOperation.Operator> OPERATIONS;
	public static Suggestable<StringReader> SUGGESTIONS;
	public interface Operator {
		<T>T apply(DynamicOps<T> ops, List<T> args, ParsingState<StringReader> state);
	}
	public record Type(String id, int argCount) {
		public String toString() { throw new UnsupportedOperationException(); }
	}
}
