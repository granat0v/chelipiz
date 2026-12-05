package net.minecraft.server.function;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntLists;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.minecraft.command.MacroInvocation;
import net.minecraft.command.SourcedCommandAction;
import net.minecraft.nbt.*;
import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Macro<T> implements CommandFunction<T> {
	private static DecimalFormat DECIMAL_FORMAT;
	private static int CACHE_SIZE;
	private List<String> varNames;
	private Object2ObjectLinkedOpenHashMap<List<String>, Procedure<T>> cache;
	private Identifier id;
	private List<Macro.Line<T>> lines;
	public Macro(Identifier id, List<Macro.Line<T>> lines, List<String> varNames) { throw new UnsupportedOperationException(); }
	public Identifier id() { throw new UnsupportedOperationException(); }
	public Procedure<T> withMacroReplaced(NbtCompound arguments, CommandDispatcher<T> dispatcher) throws MacroException { throw new UnsupportedOperationException(); }
	private static String toString(NbtElement nbt) { throw new UnsupportedOperationException(); }
	private static void addArgumentsByIndices(List<String> arguments, IntList indices, List<String> out) { throw new UnsupportedOperationException(); }
	private Procedure<T> expandWithValues(List<String> varNames, List<String> arguments, CommandDispatcher<T> dispatcher) throws MacroException { throw new UnsupportedOperationException(); }
	interface Line<T> {
		IntList getDependentVariables();
		SourcedCommandAction<T> instantiate(List<String> args, CommandDispatcher<T> dispatcher, Identifier id) throws MacroException;
	}
	static class FixedLine<T> implements Macro.Line<T> {
		private SourcedCommandAction<T> action;
		public FixedLine(SourcedCommandAction<T> action) { throw new UnsupportedOperationException(); }
		public IntList getDependentVariables() { throw new UnsupportedOperationException(); }
		public SourcedCommandAction<T> instantiate(List<String> args, CommandDispatcher<T> dispatcher, Identifier id) { throw new UnsupportedOperationException(); }
		public FixedLine() {}
	}
	static class VariableLine<T> implements Macro.Line<T> {
		private MacroInvocation invocation;
		private IntList variableIndices;
		private T source;
		public VariableLine(MacroInvocation invocation, IntList variableIndices, T source) { throw new UnsupportedOperationException(); }
		public IntList getDependentVariables() { throw new UnsupportedOperationException(); }
		public SourcedCommandAction<T> instantiate(List<String> args, CommandDispatcher<T> dispatcher, Identifier id) throws MacroException { throw new UnsupportedOperationException(); }
		public VariableLine() {}
	}
	public Macro() {}
}
