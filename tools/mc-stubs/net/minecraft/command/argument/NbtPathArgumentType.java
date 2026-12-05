package net.minecraft.command.argument;

import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.nbt.*;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import org.apache.commons.lang3.mutable.MutableBoolean;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class NbtPathArgumentType implements ArgumentType<NbtPathArgumentType.NbtPath> {
	private static Collection<String> EXAMPLES;
	public static SimpleCommandExceptionType INVALID_PATH_NODE_EXCEPTION;
	public static SimpleCommandExceptionType TOO_DEEP_EXCEPTION;
	public static DynamicCommandExceptionType NOTHING_FOUND_EXCEPTION;
	static DynamicCommandExceptionType EXPECTED_LIST_EXCEPTION;
	static DynamicCommandExceptionType INVALID_INDEX_EXCEPTION;
	private static char LEFT_SQUARE_BRACKET;
	private static char RIGHT_SQUARE_BRACKET;
	private static char LEFT_CURLY_BRACKET;
	private static char RIGHT_CURLY_BRACKET;
	private static char DOUBLE_QUOTE;
	private static char SINGLE_QUOTE;
	public static NbtPathArgumentType nbtPath() { throw new UnsupportedOperationException(); }
	public static NbtPathArgumentType.NbtPath getNbtPath(CommandContext<ServerCommandSource> context, String name) { throw new UnsupportedOperationException(); }
	public NbtPathArgumentType.NbtPath parse(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static NbtPathArgumentType.PathNode parseNode(StringReader reader, boolean root) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static NbtPathArgumentType.PathNode readCompoundChildNode(StringReader reader, String name) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	private static String readName(StringReader reader) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	public Collection<String> getExamples() { throw new UnsupportedOperationException(); }
	private static boolean isNameCharacter(char c) { throw new UnsupportedOperationException(); }
	static Predicate<NbtElement> getPredicate(NbtCompound filter) { throw new UnsupportedOperationException(); }
	static class AllListElementNode implements NbtPathArgumentType.PathNode {
		public static NbtPathArgumentType.AllListElementNode INSTANCE;
		public AllListElementNode() { throw new UnsupportedOperationException(); }
		public void get(NbtElement current, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public NbtElement init() { throw new UnsupportedOperationException(); }
		public int set(NbtElement current, Supplier<NbtElement> source) { throw new UnsupportedOperationException(); }
		public int clear(NbtElement current) { throw new UnsupportedOperationException(); }
	}
	static class FilteredListElementNode implements NbtPathArgumentType.PathNode {
		private NbtCompound filter;
		private Predicate<NbtElement> predicate;
		public FilteredListElementNode(NbtCompound filter) { throw new UnsupportedOperationException(); }
		public void get(NbtElement current, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public NbtElement init() { throw new UnsupportedOperationException(); }
		public int set(NbtElement current, Supplier<NbtElement> source) { throw new UnsupportedOperationException(); }
		public int clear(NbtElement current) { throw new UnsupportedOperationException(); }
		public FilteredListElementNode() {}
	}
	static class FilteredNamedNode implements NbtPathArgumentType.PathNode {
		private String name;
		private NbtCompound filter;
		private Predicate<NbtElement> predicate;
		public FilteredNamedNode(String name, NbtCompound filter) { throw new UnsupportedOperationException(); }
		public void get(NbtElement current, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public NbtElement init() { throw new UnsupportedOperationException(); }
		public int set(NbtElement current, Supplier<NbtElement> source) { throw new UnsupportedOperationException(); }
		public int clear(NbtElement current) { throw new UnsupportedOperationException(); }
		public FilteredNamedNode() {}
	}
	static class FilteredRootNode implements NbtPathArgumentType.PathNode {
		private Predicate<NbtElement> matcher;
		public FilteredRootNode(NbtCompound filter) { throw new UnsupportedOperationException(); }
		public void get(NbtElement current, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public NbtElement init() { throw new UnsupportedOperationException(); }
		public int set(NbtElement current, Supplier<NbtElement> source) { throw new UnsupportedOperationException(); }
		public int clear(NbtElement current) { throw new UnsupportedOperationException(); }
		public FilteredRootNode() {}
	}
	static class IndexedListElementNode implements NbtPathArgumentType.PathNode {
		private int index;
		public IndexedListElementNode(int index) { throw new UnsupportedOperationException(); }
		public void get(NbtElement current, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public NbtElement init() { throw new UnsupportedOperationException(); }
		public int set(NbtElement current, Supplier<NbtElement> source) { throw new UnsupportedOperationException(); }
		public int clear(NbtElement current) { throw new UnsupportedOperationException(); }
		public IndexedListElementNode() {}
	}
	static class NamedNode implements NbtPathArgumentType.PathNode {
		private String name;
		public NamedNode(String name) { throw new UnsupportedOperationException(); }
		public void get(NbtElement current, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results) { throw new UnsupportedOperationException(); }
		public NbtElement init() { throw new UnsupportedOperationException(); }
		public int set(NbtElement current, Supplier<NbtElement> source) { throw new UnsupportedOperationException(); }
		public int clear(NbtElement current) { throw new UnsupportedOperationException(); }
		public NamedNode() {}
	}
	public static class NbtPath {
		private String string;
		private Object2IntMap<NbtPathArgumentType.PathNode> nodeEndIndices;
		private NbtPathArgumentType.PathNode[] nodes;
		public static Codec<NbtPathArgumentType.NbtPath> CODEC;
		public static NbtPathArgumentType.NbtPath parse(String path) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public NbtPath(String string, NbtPathArgumentType.PathNode[] nodes, Object2IntMap<NbtPathArgumentType.PathNode> nodeEndIndices) { throw new UnsupportedOperationException(); }
		public List<NbtElement> get(NbtElement element) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public int count(NbtElement element) { throw new UnsupportedOperationException(); }
		private List<NbtElement> getTerminals(NbtElement start) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public List<NbtElement> getOrInit(NbtElement element, Supplier<NbtElement> source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		private static int forEach(List<NbtElement> elements, Function<NbtElement, Integer> operation) { throw new UnsupportedOperationException(); }
		public static boolean isTooDeep(NbtElement element, int depth) { throw new UnsupportedOperationException(); }
		public int put(NbtElement element, NbtElement source) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		private int getDepth() { throw new UnsupportedOperationException(); }
		public int insert(int index, NbtCompound compound, List<NbtElement> elements) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
		public int remove(NbtElement element) { throw new UnsupportedOperationException(); }
		private CommandSyntaxException createNothingFoundException(NbtPathArgumentType.PathNode node) { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
		public String getString() { throw new UnsupportedOperationException(); }
		public NbtPath() {}
	}
	interface PathNode {
		void get(NbtElement current, List<NbtElement> results);
		void getOrInit(NbtElement current, Supplier<NbtElement> source, List<NbtElement> results);
		NbtElement init();
		int set(NbtElement current, Supplier<NbtElement> source);
		int clear(NbtElement current);
		default List<NbtElement> get(List<NbtElement> elements) { throw new UnsupportedOperationException(); }
		default List<NbtElement> getOrInit(List<NbtElement> elements, Supplier<NbtElement> supplier) { throw new UnsupportedOperationException(); }
		default List<NbtElement> process(List<NbtElement> elements, BiConsumer<NbtElement, List<NbtElement>> action) { throw new UnsupportedOperationException(); }
	}
}
