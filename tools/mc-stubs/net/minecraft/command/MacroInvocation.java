package net.minecraft.command;

import com.google.common.collect.ImmutableList;
import net.minecraft.server.function.CommandFunction;
import java.util.List;

public record MacroInvocation(List<String> segments, List<String> variables) {
	private static char MACRO_SIGIL;
	private static char MACRO_OPEN;
	private static char MACRO_CLOSE;
	public static MacroInvocation parse(String command) { throw new UnsupportedOperationException(); }
	public static boolean isValidMacroName(String name) { throw new UnsupportedOperationException(); }
	public String apply(List<String> arguments) { throw new UnsupportedOperationException(); }
}
