package net.minecraft.text;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Language;
import net.minecraft.util.dynamic.Codecs;
import org.jspecify.annotations.Nullable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TranslatableTextContent implements TextContent {
	public static Object[] EMPTY_ARGUMENTS;
	private static Pattern ARG_FORMAT;
	private static StringVisitable LITERAL_PERCENT_SIGN;
	private static StringVisitable NULL_ARGUMENT;
	private static Codec<Object> OBJECT_ARGUMENT_CODEC;
	private static Codec<Object> ARGUMENT_CODEC;
	public static MapCodec<TranslatableTextContent> CODEC;
	private String key;
	private String fallback;
	private Object[] args;
	private Language languageCache;
	private List<StringVisitable> translations;
	private static DataResult<Object> validateArgument(Object object) { throw new UnsupportedOperationException(); }
	public static boolean isPrimitive(Object argument) { throw new UnsupportedOperationException(); }
	private static Optional<List<Object>> toOptionalList(Object[] args) { throw new UnsupportedOperationException(); }
	private static Object[] toArray(Optional<List<Object>> args) { throw new UnsupportedOperationException(); }
	private static TranslatableTextContent of(String key, Optional<String> fallback, Optional<List<Object>> args) { throw new UnsupportedOperationException(); }
	public TranslatableTextContent(String key, String fallback, Object[] args) { throw new UnsupportedOperationException(); }
	public MapCodec<TranslatableTextContent> getCodec() { throw new UnsupportedOperationException(); }
	private void updateTranslations() { throw new UnsupportedOperationException(); }
	private void forEachPart(String translation, Consumer<StringVisitable> partsConsumer) { throw new UnsupportedOperationException(); }
	public final StringVisitable getArg(int index) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> visit(StringVisitable.StyledVisitor<T> visitor, Style style) { throw new UnsupportedOperationException(); }
	public <T>Optional<T> visit(StringVisitable.Visitor<T> visitor) { throw new UnsupportedOperationException(); }
	public MutableText parse(ServerCommandSource source, Entity sender, int depth) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public String getKey() { throw new UnsupportedOperationException(); }
	public String getFallback() { throw new UnsupportedOperationException(); }
	public Object[] getArgs() { throw new UnsupportedOperationException(); }
	public TranslatableTextContent() {}
}
