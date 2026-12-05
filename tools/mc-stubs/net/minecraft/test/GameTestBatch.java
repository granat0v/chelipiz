package net.minecraft.test;

import net.minecraft.registry.entry.RegistryEntry;
import java.util.Collection;

public record GameTestBatch(int index, Collection<GameTestState> states, RegistryEntry<TestEnvironmentDefinition> environment) {
}
