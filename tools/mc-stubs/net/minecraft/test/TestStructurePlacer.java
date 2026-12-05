package net.minecraft.test;

import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

public class TestStructurePlacer implements TestRunContext.TestStructureSpawner {
	private static int MARGIN_X;
	private static int MARGIN_Z;
	private int testsPerRow;
	private int testsInCurrentRow;
	private Box currentRowBox;
	private BlockPos.Mutable mutablePos;
	private BlockPos origin;
	private boolean clearBeforeBatch;
	private float maxX;
	private Collection<GameTestState> statesToClear;
	public TestStructurePlacer(BlockPos origin, int testsPerRow, boolean clearBeforeBatch) { throw new UnsupportedOperationException(); }
	public void onBatch(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Optional<GameTestState> spawnStructure(GameTestState gameTestState) { throw new UnsupportedOperationException(); }
	public TestStructurePlacer() {}
}
