package net.minecraft.command.argument;

import com.google.common.collect.Maps;
import com.mojang.brigadier.arguments.*;
import net.minecraft.command.argument.serialize.*;
import net.minecraft.registry.Registry;
import java.util.Locale;
import java.util.Map;

public class ArgumentTypes {
	private static Map<Class<?>, ArgumentSerializer<?, ?>> CLASS_MAP;
	private static <A extends ArgumentType<?>, T extends ArgumentSerializer.ArgumentTypeProperties<A>>ArgumentSerializer<A, T> register(Registry<ArgumentSerializer<?, ?>> registry, String id, Class<? extends A> clazz, ArgumentSerializer<A, T> serializer) { throw new UnsupportedOperationException(); }
	public static ArgumentSerializer<?, ?> register(Registry<ArgumentSerializer<?, ?>> registry) { throw new UnsupportedOperationException(); }
	private static <T extends ArgumentType<?>>Class<T> upcast(Class<? super T> clazz) { throw new UnsupportedOperationException(); }
	public static boolean has(Class<?> clazz) { throw new UnsupportedOperationException(); }
	public static <A extends ArgumentType<?>>ArgumentSerializer<A, ?> get(A argumentType) { throw new UnsupportedOperationException(); }
	public static <A extends ArgumentType<?>>ArgumentSerializer.ArgumentTypeProperties<A> getArgumentTypeProperties(A argumentType) { throw new UnsupportedOperationException(); }
}
