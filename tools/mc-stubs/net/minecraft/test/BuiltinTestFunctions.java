package net.minecraft.test;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class BuiltinTestFunctions extends TestFunctionProvider {
	public static RegistryKey<Consumer<TestContext>> ALWAYS_PASS;
	public static Consumer<TestContext> ALWAYS_PASS_FUNCTION;
	public static Consumer<TestContext> registerAndGetDefault(Registry<Consumer<TestContext>> registry) { throw new UnsupportedOperationException(); }
	public void register(BiConsumer<RegistryKey<Consumer<TestContext>>, Consumer<TestContext>> registry) { throw new UnsupportedOperationException(); }
	private static RegistryKey<Consumer<TestContext>> of(String id) { throw new UnsupportedOperationException(); }
}
