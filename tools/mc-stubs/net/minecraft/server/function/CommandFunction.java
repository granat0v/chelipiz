package net.minecraft.server.function;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.command.SingleCommandAction;
import net.minecraft.command.SourcedCommandAction;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.command.AbstractServerCommandSource;
import net.minecraft.server.command.CommandManager;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public interface CommandFunction<T> {
	public static final int MAX_COMMAND_LENGTH = 0;
	public static final int MAX_COMMAND_PREVIEW_LENGTH = 0;
	Identifier id();
	Procedure<T> withMacroReplaced(NbtCompound arguments, CommandDispatcher<T> dispatcher) throws MacroException;
	private static boolean continuesToNextLine(CharSequence line) { throw new UnsupportedOperationException(); }
	static <T extends AbstractServerCommandSource<T>>CommandFunction<T> create(Identifier id, CommandDispatcher<T> dispatcher, T source, List<String> lines) { throw new UnsupportedOperationException(); }
	static void validateCommandLength(CharSequence command) { throw new UnsupportedOperationException(); }
	static <T extends AbstractServerCommandSource<T>>SourcedCommandAction<T> parse(CommandDispatcher<T> dispatcher, T source, StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
}
