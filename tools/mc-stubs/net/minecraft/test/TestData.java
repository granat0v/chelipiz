package net.minecraft.test;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.Codecs;
import java.util.function.Function;

public record TestData<EnvironmentType>(EnvironmentType environment, Identifier structure, int maxTicks, int setupTicks, boolean required, BlockRotation rotation, boolean manualOnly, int maxAttempts, int requiredSuccesses, boolean skyAccess) {
	public static MapCodec<TestData<RegistryEntry<TestEnvironmentDefinition>>> CODEC;
	public <T>TestData<T> applyToEnvironment(Function<EnvironmentType, T> environmentFunction) { throw new UnsupportedOperationException(); }
}
