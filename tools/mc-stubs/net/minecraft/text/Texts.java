package net.minecraft.text;

import com.google.common.collect.Lists;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.DataFixUtils;
import net.minecraft.entity.Entity;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.util.Formatting;
import net.minecraft.util.Language;
import org.jspecify.annotations.Nullable;
import javax.annotation.CheckReturnValue;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class Texts {
	public static String DEFAULT_SEPARATOR;
	public static Text GRAY_DEFAULT_SEPARATOR_TEXT;
	public static Text DEFAULT_SEPARATOR_TEXT;
	public static MutableText setStyleIfAbsent(MutableText text, Style style) { throw new UnsupportedOperationException(); }
	public static Text withStyle(Text text, Style style) { throw new UnsupportedOperationException(); }
	public static Optional<MutableText> parse(ServerCommandSource source, Optional<Text> text, Entity sender, int depth) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static MutableText parse(ServerCommandSource source, Text text, Entity sender, int depth) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static Style parseStyle(ServerCommandSource source, Style style, Entity sender, int depth) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public static Text joinOrdered(Collection<String> strings) { throw new UnsupportedOperationException(); }
	public static <T extends Comparable<T>>Text joinOrdered(Collection<T> elements, Function<T, Text> transformer) { throw new UnsupportedOperationException(); }
	public static <T>Text join(Collection<? extends T> elements, Function<T, Text> transformer) { throw new UnsupportedOperationException(); }
	public static <T>MutableText join(Collection<? extends T> elements, Optional<? extends Text> separator, Function<T, Text> transformer) { throw new UnsupportedOperationException(); }
	public static Text join(Collection<? extends Text> texts, Text separator) { throw new UnsupportedOperationException(); }
	public static <T>MutableText join(Collection<? extends T> elements, Text separator, Function<T, Text> transformer) { throw new UnsupportedOperationException(); }
	public static MutableText bracketed(Text text) { throw new UnsupportedOperationException(); }
	public static Text toText(Message message) { throw new UnsupportedOperationException(); }
	public static boolean hasTranslation(Text text) { throw new UnsupportedOperationException(); }
	public static MutableText bracketedCopyable(String string) { throw new UnsupportedOperationException(); }
}
