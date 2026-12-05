package net.minecraft.datafixer;

import com.mojang.datafixers.*;
import com.mojang.datafixers.functions.PointFreeRule;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtOps;
import net.minecraft.util.Util;
import java.util.BitSet;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FixUtil {
	public static Dynamic<?> fixBlockPos(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public static Dynamic<?> consolidateBlockPos(Dynamic<?> dynamic, String xKey, String yKey, String zKey, String newPosKey) { throw new UnsupportedOperationException(); }
	public static Dynamic<?> createBlockPos(Dynamic<?> dynamic, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public static <T, R>Typed<R> withType(Type<R> type, Typed<T> typed) { throw new UnsupportedOperationException(); }
	public static <T>Typed<T> withType(Type<T> type, Object value, DynamicOps<?> ops) { throw new UnsupportedOperationException(); }
	public static Type<?> withTypeChanged(Type<?> type, Type<?> oldType, Type<?> newType) { throw new UnsupportedOperationException(); }
	private static <A, B>TypeRewriteRule typeChangingRule(Type<A> oldType, Type<B> newType) { throw new UnsupportedOperationException(); }
	public static <T>Function<Typed<?>, Typed<?>> compose(Function<Typed<?>, Typed<?>>... fixes) { throw new UnsupportedOperationException(); }
	public static Dynamic<?> createBlockState(String id, Map<String, String> properties) { throw new UnsupportedOperationException(); }
	public static Dynamic<?> createBlockState(String id) { throw new UnsupportedOperationException(); }
	public static Dynamic<?> apply(Dynamic<?> dynamic, String fieldName, UnaryOperator<String> applier) { throw new UnsupportedOperationException(); }
	public static String getColorName(int index) { throw new UnsupportedOperationException(); }
	public static <T>Typed<?> setTypedFromDynamic(Typed<?> typed, OpticFinder<T> opticFinder, Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
}
