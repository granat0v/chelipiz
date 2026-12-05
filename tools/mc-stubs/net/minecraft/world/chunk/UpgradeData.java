package net.minecraft.world.chunk;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.ints.IntArrays;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.enums.ChestType;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.*;
import net.minecraft.world.EmptyBlockView;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.tick.Tick;
import org.slf4j.Logger;
import java.util.*;

public class UpgradeData {
	private static int BLOCK_UPDATE_FLAGS;
	private static Logger LOGGER;
	public static UpgradeData NO_UPGRADE_DATA;
	private static String INDICES_KEY;
	private static EightWayDirection[] EIGHT_WAYS;
	private static Codec<List<Tick<Block>>> BLOCK_TICKS_CODEC;
	private static Codec<List<Tick<Fluid>>> FLUID_TICKS_CODEC;
	private EnumSet<EightWayDirection> sidesToUpgrade;
	private List<Tick<Block>> blockTicks;
	private List<Tick<Fluid>> fluidTicks;
	private int[][] centerIndicesToUpgrade;
	static Map<Block, UpgradeData.Logic> BLOCK_TO_LOGIC;
	static Set<UpgradeData.Logic> CALLBACK_LOGICS;
	public UpgradeData(HeightLimitView world) { throw new UnsupportedOperationException(); }
	public UpgradeData(NbtCompound nbt, HeightLimitView world) { throw new UnsupportedOperationException(); }
	public UpgradeData(UpgradeData data) { throw new UnsupportedOperationException(); }
	public void upgrade(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	private static void upgradeSide(WorldChunk chunk, EightWayDirection side) { throw new UnsupportedOperationException(); }
	private static BlockState applyAdjacentBlock(BlockState oldState, Direction dir, WorldAccess world, BlockPos currentPos, BlockPos otherPos) { throw new UnsupportedOperationException(); }
	private void upgradeCenter(WorldChunk chunk) { throw new UnsupportedOperationException(); }
	public boolean isDone() { throw new UnsupportedOperationException(); }
	public NbtCompound toNbt() { throw new UnsupportedOperationException(); }
	public UpgradeData copy() { throw new UnsupportedOperationException(); }
	static enum BuiltinLogic implements UpgradeData.Logic {
		BLACKLIST, DEFAULT, CHEST, LEAVES, STEM_BLOCK;
		public BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos) { throw new UnsupportedOperationException(); }
		BuiltinLogic() {}
		public static Direction[] DIRECTIONS;
		BuiltinLogic(Block... blocks) { throw new UnsupportedOperationException(); }
		BuiltinLogic(boolean addCallback, Block... blocks) { throw new UnsupportedOperationException(); }
	}
	public interface Logic {
		BlockState getUpdatedState(BlockState oldState, Direction direction, BlockState otherState, WorldAccess world, BlockPos currentPos, BlockPos otherPos);
		default void postUpdate(WorldAccess world) { throw new UnsupportedOperationException(); }
	}
	public UpgradeData() {}
}
