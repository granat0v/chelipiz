package net.minecraft.test;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import java.util.List;

public interface TestEnvironments {
	public static final String DEFAULT_ID = null;
	public static final RegistryKey<TestEnvironmentDefinition> DEFAULT = null;
	static void bootstrap(Registerable<TestEnvironmentDefinition> registry) { throw new UnsupportedOperationException(); }
	private static RegistryKey<TestEnvironmentDefinition> of(String id) { throw new UnsupportedOperationException(); }
}
