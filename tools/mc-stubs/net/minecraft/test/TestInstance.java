package net.minecraft.test;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

public abstract class TestInstance {
	public static Codec<TestInstance> CODEC;
	private TestData<RegistryEntry<TestEnvironmentDefinition>> data;
	public static MapCodec<? extends TestInstance> registerAndGetDefault(Registry<MapCodec<? extends TestInstance>> registry) { throw new UnsupportedOperationException(); }
	private static MapCodec<? extends TestInstance> register(Registry<MapCodec<? extends TestInstance>> registry, String id, MapCodec<? extends TestInstance> codec) { throw new UnsupportedOperationException(); }
	public TestInstance(TestData<RegistryEntry<TestEnvironmentDefinition>> data) { throw new UnsupportedOperationException(); }
	public abstract void start(TestContext context);
	public abstract MapCodec<? extends TestInstance> getCodec();
	public RegistryEntry<TestEnvironmentDefinition> getEnvironment() { throw new UnsupportedOperationException(); }
	public Identifier getStructure() { throw new UnsupportedOperationException(); }
	public int getMaxTicks() { throw new UnsupportedOperationException(); }
	public int getSetupTicks() { throw new UnsupportedOperationException(); }
	public boolean isRequired() { throw new UnsupportedOperationException(); }
	public boolean isManualOnly() { throw new UnsupportedOperationException(); }
	public int getMaxAttempts() { throw new UnsupportedOperationException(); }
	public int getRequiredSuccesses() { throw new UnsupportedOperationException(); }
	public boolean requiresSkyAccess() { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	protected TestData<RegistryEntry<TestEnvironmentDefinition>> getData() { throw new UnsupportedOperationException(); }
	protected abstract MutableText getTypeDescription();
	public Text getDescription() { throw new UnsupportedOperationException(); }
	protected MutableText getFormattedTypeDescription() { throw new UnsupportedOperationException(); }
	protected Text getStructureAndBatchDescription() { throw new UnsupportedOperationException(); }
	protected MutableText getFormattedDescription(String key, String description) { throw new UnsupportedOperationException(); }
	protected MutableText getFormattedDescription(String key, MutableText description) { throw new UnsupportedOperationException(); }
	public TestInstance() {}
}
