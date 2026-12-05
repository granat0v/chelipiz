package net.minecraft.test;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import java.util.function.Consumer;

public class FunctionTestInstance extends TestInstance {
	public static MapCodec<FunctionTestInstance> CODEC;
	private RegistryKey<Consumer<TestContext>> function;
	public FunctionTestInstance(RegistryKey<Consumer<TestContext>> function, TestData<RegistryEntry<TestEnvironmentDefinition>> data) { throw new UnsupportedOperationException(); }
	public void start(TestContext context) { throw new UnsupportedOperationException(); }
	public MapCodec<FunctionTestInstance> getCodec() { throw new UnsupportedOperationException(); }
	protected MutableText getTypeDescription() { throw new UnsupportedOperationException(); }
	public Text getDescription() { throw new UnsupportedOperationException(); }
	private RegistryKey<Consumer<TestContext>> getFunction() { throw new UnsupportedOperationException(); }
	public FunctionTestInstance() {}
}
