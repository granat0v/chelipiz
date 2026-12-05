package net.minecraft.structure;

import com.google.common.collect.Lists;
import net.minecraft.structure.processor.StructureProcessor;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import org.jspecify.annotations.Nullable;
import java.util.Collections;
import java.util.List;

public class StructurePlacementData {
	private BlockMirror mirror;
	private BlockRotation rotation;
	private BlockPos position;
	private boolean ignoreEntities;
	private BlockBox boundingBox;
	private StructureLiquidSettings liquidSettings;
	private Random random;
	private int boundingBoxMode;
	private List<StructureProcessor> processors;
	private boolean updateNeighbors;
	private boolean initializeMobs;
	public StructurePlacementData copy() { throw new UnsupportedOperationException(); }
	public StructurePlacementData setMirror(BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public StructurePlacementData setRotation(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public StructurePlacementData setPosition(BlockPos position) { throw new UnsupportedOperationException(); }
	public StructurePlacementData setIgnoreEntities(boolean ignoreEntities) { throw new UnsupportedOperationException(); }
	public StructurePlacementData setBoundingBox(BlockBox boundingBox) { throw new UnsupportedOperationException(); }
	public StructurePlacementData setRandom(Random random) { throw new UnsupportedOperationException(); }
	public StructurePlacementData setLiquidSettings(StructureLiquidSettings liquidSettings) { throw new UnsupportedOperationException(); }
	public StructurePlacementData setUpdateNeighbors(boolean updateNeighbors) { throw new UnsupportedOperationException(); }
	public StructurePlacementData clearProcessors() { throw new UnsupportedOperationException(); }
	public StructurePlacementData addProcessor(StructureProcessor processor) { throw new UnsupportedOperationException(); }
	public StructurePlacementData removeProcessor(StructureProcessor processor) { throw new UnsupportedOperationException(); }
	public BlockMirror getMirror() { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public BlockPos getPosition() { throw new UnsupportedOperationException(); }
	public Random getRandom(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean shouldIgnoreEntities() { throw new UnsupportedOperationException(); }
	public BlockBox getBoundingBox() { throw new UnsupportedOperationException(); }
	public boolean shouldUpdateNeighbors() { throw new UnsupportedOperationException(); }
	public List<StructureProcessor> getProcessors() { throw new UnsupportedOperationException(); }
	public boolean shouldApplyWaterlogging() { throw new UnsupportedOperationException(); }
	public StructureTemplate.PalettedBlockInfoList getRandomBlockInfos(List<StructureTemplate.PalettedBlockInfoList> infoLists, BlockPos pos) { throw new UnsupportedOperationException(); }
	public StructurePlacementData setInitializeMobs(boolean initializeMobs) { throw new UnsupportedOperationException(); }
	public boolean shouldInitializeMobs() { throw new UnsupportedOperationException(); }
}
