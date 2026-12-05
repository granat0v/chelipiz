package net.minecraft.test;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryEntryLookup;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.util.function.Consumer;

public interface TestInstances {
	public static final RegistryKey<TestInstance> ALWAYS_PASS = null;
	static void bootstrap(Registerable<TestInstance> registry) { throw new UnsupportedOperationException(); }
	private static RegistryKey<TestInstance> of(String id) { throw new UnsupportedOperationException(); }
}
