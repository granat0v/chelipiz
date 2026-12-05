package net.minecraft.command.argument;

import com.google.common.collect.Lists;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.command.EntitySelector;
import net.minecraft.command.EntitySelectorReader;
import net.minecraft.network.message.MessageDecorator;
import net.minecraft.network.message.SignedCommandArguments;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.filter.FilteredMessage;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class MessageArgumentType implements SignedArgumentType<MessageArgumentType.MessageFormat> {
	private static Collection<String> EXAMPLES;
	static Dynamic2CommandExceptionType MESSAGE_TOO_LONG_EXCEPTION;
	public static MessageArgumentType message() { throw new UnsupportedOperationException(); }
	public static Text getMessage(CommandContext<ServerCommandSource> context, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static void getSignedMessage(CommandContext<ServerCommandSource> context, String name, Consumer<SignedMessage> callback) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static void chain(Consumer<SignedMessage> callback, ServerCommandSource source, SignedMessage message) { throw new UnsupportedOperationException(); }
	private static void chainUnsigned(Consumer<SignedMessage> callback, ServerCommandSource source, SignedMessage message) { throw new UnsupportedOperationException(); }
	private static CompletableFuture<FilteredMessage> filterText(ServerCommandSource source, SignedMessage message) { throw new UnsupportedOperationException(); }
	public MessageArgumentType.MessageFormat parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>MessageArgumentType.MessageFormat parse(StringReader stringReader, S object) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public record MessageFormat(String contents, MessageArgumentType.MessageSelector selectors) {
		Text format(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public Text format(ServerCommandSource source, boolean canUseSelectors) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public static MessageArgumentType.MessageFormat parse(StringReader reader, boolean allowAtSelectors) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
	public record MessageSelector(int start, int end, EntitySelector selector) {
		public Text format(ServerCommandSource source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	}
}
