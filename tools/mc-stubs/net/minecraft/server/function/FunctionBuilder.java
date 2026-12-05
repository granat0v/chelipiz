package net.minecraft.server.function;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.command.MacroInvocation;
import net.minecraft.command.SourcedCommandAction;
import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

class FunctionBuilder<T> {
	private List<SourcedCommandAction<T>> actions;
	private List<Macro.Line<T>> macroLines;
	private List<String> usedVariables;
	public void addAction(SourcedCommandAction<T> action) { throw new UnsupportedOperationException(); }
	private int indexOfVariable(String variable) { throw new UnsupportedOperationException(); }
	private IntList indicesOfVariables(List<String> variables) { throw new UnsupportedOperationException(); }
	public void addMacroCommand(String command, int lineNum, T source) { throw new UnsupportedOperationException(); }
	public CommandFunction<T> toCommandFunction(Identifier id) { throw new UnsupportedOperationException(); }
}
