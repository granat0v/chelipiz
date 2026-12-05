package net.minecraft.test;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.TestBlock;
import net.minecraft.block.entity.TestBlockEntity;
import net.minecraft.block.enums.TestBlockMode;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class BlockBasedTestInstance extends TestInstance {
	public static MapCodec<BlockBasedTestInstance> CODEC;
	public BlockBasedTestInstance(TestData<RegistryEntry<TestEnvironmentDefinition>> testData) { throw new UnsupportedOperationException(); }
	public void start(TestContext context) { throw new UnsupportedOperationException(); }
	public MapCodec<BlockBasedTestInstance> getCodec() { throw new UnsupportedOperationException(); }
	protected MutableText getTypeDescription() { throw new UnsupportedOperationException(); }
	private void handleTrigger(TestContext context, TestBlockMode mode, Consumer<TestBlockEntity> callback) { throw new UnsupportedOperationException(); }
	private BlockPos findStartBlockPos(TestContext context) { throw new UnsupportedOperationException(); }
	private List<BlockPos> findTestBlocks(TestContext context, TestBlockMode mode) { throw new UnsupportedOperationException(); }
	public BlockBasedTestInstance() {}
}
