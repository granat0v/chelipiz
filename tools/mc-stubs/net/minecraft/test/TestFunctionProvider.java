package net.minecraft.test;

import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public abstract class TestFunctionProvider {
	private static List<TestFunctionProvider> PROVIDERS;
	public static void addProvider(TestFunctionProvider provider) { throw new UnsupportedOperationException(); }
	public static void registerAll(Registry<Consumer<TestContext>> registry) { throw new UnsupportedOperationException(); }
	public abstract void register(BiConsumer<RegistryKey<Consumer<TestContext>>, Consumer<TestContext>> registry);
}
