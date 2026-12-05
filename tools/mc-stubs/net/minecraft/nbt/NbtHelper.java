package net.minecraft.nbt;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.common.collect.Comparators;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.fluid.FluidState;
import net.minecraft.nbt.visitor.NbtOrderedStringFormatter;
import net.minecraft.nbt.visitor.NbtTextFormatter;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.state.State;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public final class NbtHelper {
	private static Comparator<NbtList> BLOCK_POS_COMPARATOR;
	private static Comparator<NbtList> ENTITY_POS_COMPARATOR;
	private static Codec<RegistryKey<Block>> BLOCK_KEY_CODEC;
	private static Splitter COMMA_SPLITTER;
	private static Splitter COLON_SPLITTER;
	private static Logger LOGGER;
	private static int PALETTE_VERSION;
	private static int INVALID_PALETTE_VERSION;
	private static int UNKNOWN_DATA_VERSION;
	private static char OPEN_BRACE;
	private static char CLOSE_BRACE;
	public static String DATA_KEY;
	public static String COMMA;
	public static char COLON;
	public NbtHelper() { throw new UnsupportedOperationException(); }
	public static boolean matches(NbtElement standard, NbtElement subject, boolean ignoreListOrder) { throw new UnsupportedOperationException(); }
	public static BlockState toBlockState(RegistryEntryLookup<Block> blockLookup, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	private static <S extends State<?, S>, T extends Comparable<T>>S withProperty(S state, Property<T> property, String key, NbtCompound properties, NbtCompound root) { throw new UnsupportedOperationException(); }
	public static NbtCompound fromBlockState(BlockState state) { throw new UnsupportedOperationException(); }
	public static NbtCompound fromFluidState(FluidState state) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>String nameValue(Property<T> property, Comparable<?> value) { throw new UnsupportedOperationException(); }
	public static String toFormattedString(NbtElement nbt) { throw new UnsupportedOperationException(); }
	public static String toFormattedString(NbtElement nbt, boolean withArrayContents) { throw new UnsupportedOperationException(); }
	public static StringBuilder appendFormattedString(StringBuilder builder, NbtElement nbt, int depth, boolean withArrayContents) { throw new UnsupportedOperationException(); }
	private static StringBuilder appendIndent(int depth, StringBuilder builder) { throw new UnsupportedOperationException(); }
	public static Text toPrettyPrintedText(NbtElement element) { throw new UnsupportedOperationException(); }
	public static String toNbtProviderString(NbtCompound compound) { throw new UnsupportedOperationException(); }
	public static NbtCompound fromNbtProviderString(String string) throws CommandSyntaxException { throw new UnsupportedOperationException(); }
	static NbtCompound toNbtProviderFormat(NbtCompound compound) { throw new UnsupportedOperationException(); }
	static NbtCompound fromNbtProviderFormat(NbtCompound compound) { throw new UnsupportedOperationException(); }
	static String toNbtProviderFormattedPalette(NbtCompound compound) { throw new UnsupportedOperationException(); }
	static NbtCompound fromNbtProviderFormattedPalette(String formatted) { throw new UnsupportedOperationException(); }
	public static NbtCompound putDataVersion(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static NbtCompound putDataVersion(NbtCompound nbt, int dataVersion) { throw new UnsupportedOperationException(); }
	public static Dynamic<NbtElement> putDataVersion(Dynamic<NbtElement> dynamic) { throw new UnsupportedOperationException(); }
	public static Dynamic<NbtElement> putDataVersion(Dynamic<NbtElement> dynamic, int dataVersion) { throw new UnsupportedOperationException(); }
	public static void writeDataVersion(WriteView view) { throw new UnsupportedOperationException(); }
	public static void writeDataVersion(WriteView view, int dataVersion) { throw new UnsupportedOperationException(); }
	public static int getDataVersion(NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public static int getDataVersion(NbtCompound nbt, int fallback) { throw new UnsupportedOperationException(); }
	public static int getDataVersion(Dynamic<?> dynamic, int fallback) { throw new UnsupportedOperationException(); }
}
