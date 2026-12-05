package net.minecraft.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.inventory.SlotRange;
import net.minecraft.inventory.SlotRanges;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SlotRangeArgumentType implements ArgumentType<SlotRange> {
	private static Collection<String> EXAMPLES;
	private static DynamicCommandExceptionType UNKNOWN_SLOT_EXCEPTION;
	public static SlotRangeArgumentType slotRange() { throw new UnsupportedOperationException(); }
	public static SlotRange getSlotRange(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public SlotRange parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder suggestionsBuilder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
