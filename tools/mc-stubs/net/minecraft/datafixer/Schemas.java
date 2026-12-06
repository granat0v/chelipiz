package net.minecraft.datafixer;

import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.datafixers.*;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFixerBuilder.Result;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.SharedConstants;
import net.minecraft.datafixer.fix.*;
import net.minecraft.datafixer.mapping.*;
import net.minecraft.datafixer.schema.*;
import net.minecraft.util.Util;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Schemas {
	private static BiFunction<Integer, Schema, Schema> EMPTY;
	private static BiFunction<Integer, Schema, Schema> EMPTY_IDENTIFIER_NORMALIZE;
	private static Result FIXER;
	public static int LATEST_SCHEMA_VERSION;
	public Schemas() { throw new UnsupportedOperationException(); }
	public static DataFixer getFixer() { throw new UnsupportedOperationException(); }
	private static Result create() { throw new UnsupportedOperationException(); }
	public static CompletableFuture<?> optimize(Set<TypeReference> requiredTypes) { throw new UnsupportedOperationException(); }
	private static void build(DataFixerBuilder builder) { throw new UnsupportedOperationException(); }
	private static UnaryOperator<String> replacingRaw(Map<String, String> replacements) { throw new UnsupportedOperationException(); }
	private static UnaryOperator<String> replacing(Map<String, String> replacements) { throw new UnsupportedOperationException(); }
	private static UnaryOperator<String> replacing(String old, String current) { throw new UnsupportedOperationException(); }
}
