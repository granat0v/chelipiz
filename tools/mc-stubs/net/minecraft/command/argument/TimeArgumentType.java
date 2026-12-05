package net.minecraft.command.argument;

import com.google.gson.JsonObject;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.command.argument.serialize.ArgumentSerializer;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.text.Text;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class TimeArgumentType implements ArgumentType<Integer> {
	private static Collection<String> EXAMPLES;
	private static SimpleCommandExceptionType INVALID_UNIT_EXCEPTION;
	private static Dynamic2CommandExceptionType TICK_COUNT_TOO_LOW_EXCEPTION;
	private static Object2IntMap<String> UNITS;
	public int minimum;
	public TimeArgumentType(int minimum) { throw new UnsupportedOperationException(); }
	public static TimeArgumentType time() { throw new UnsupportedOperationException(); }
	public static TimeArgumentType time(int minimum) { throw new UnsupportedOperationException(); }
	public Integer parse(StringReader stringReader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public <S>CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	public static class Serializer implements ArgumentSerializer<TimeArgumentType, TimeArgumentType.Serializer.Properties> {
		public void writePacket(TimeArgumentType.Serializer.Properties properties, PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public TimeArgumentType.Serializer.Properties fromPacket(PacketByteBuf packetByteBuf) { throw new UnsupportedOperationException(); }
		public void writeJson(TimeArgumentType.Serializer.Properties properties, JsonObject jsonObject) { throw new UnsupportedOperationException(); }
		public TimeArgumentType.Serializer.Properties getArgumentTypeProperties(TimeArgumentType timeArgumentType) { throw new UnsupportedOperationException(); }
		public final class Properties implements ArgumentSerializer.ArgumentTypeProperties<TimeArgumentType> {
			public int minimum;
			public Properties(int minimum) { throw new UnsupportedOperationException(); }
			public TimeArgumentType createType(CommandRegistryAccess commandRegistryAccess) { throw new UnsupportedOperationException(); }
			public ArgumentSerializer<TimeArgumentType, ?> getSerializer() { throw new UnsupportedOperationException(); }
			public Properties() {}
		}
	}
	public TimeArgumentType() {}
}
