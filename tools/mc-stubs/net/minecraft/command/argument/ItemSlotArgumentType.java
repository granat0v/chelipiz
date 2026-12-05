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
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class ItemSlotArgumentType implements ArgumentType<Integer> {
	private static Collection<String> EXAMPLES;
	private static DynamicCommandExceptionType UNKNOWN_SLOT_EXCEPTION;
	private static DynamicCommandExceptionType ONLY_SINGLE_ALLOWED_EXCEPTION;
	public static ItemSlotArgumentType itemSlot() { throw new UnsupportedOperationException(); }
	public static int getItemSlot(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public Integer parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
}
