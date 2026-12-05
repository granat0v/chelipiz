package net.minecraft.block.entity;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.SharedConstants;
import net.minecraft.block.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;
import java.util.*;

public class SculkSpreadManager {
	public static int MAX_SPREAD_RADIUS;
	public static int MAX_CHARGE;
	public static float EXTRA_BLOCK_CHANCE;
	private static int MAX_CURSORS;
	public static int MIN_SPREAD_CHARGE;
	public static int MAX_CURSOR_DISTANCE;
	public boolean worldGen;
	private TagKey<Block> replaceableTag;
	private int extraBlockChance;
	private int maxDistance;
	private int spreadChance;
	private int decayChance;
	private List<SculkSpreadManager.Cursor> cursors;
	public SculkSpreadManager(boolean worldGen, TagKey<Block> replaceableTag, int extraBlockChance, int maxDistance, int spreadChance, int decayChance) { throw new UnsupportedOperationException(); }
	public static SculkSpreadManager create() { throw new UnsupportedOperationException(); }
	public static SculkSpreadManager createWorldGen() { throw new UnsupportedOperationException(); }
	public TagKey<Block> getReplaceableTag() { throw new UnsupportedOperationException(); }
	public int getExtraBlockChance() { throw new UnsupportedOperationException(); }
	public int getMaxDistance() { throw new UnsupportedOperationException(); }
	public int getSpreadChance() { throw new UnsupportedOperationException(); }
	public int getDecayChance() { throw new UnsupportedOperationException(); }
	public boolean isWorldGen() { throw new UnsupportedOperationException(); }
	public List<SculkSpreadManager.Cursor> getCursors() { throw new UnsupportedOperationException(); }
	public void clearCursors() { throw new UnsupportedOperationException(); }
	public void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public void spread(BlockPos pos, int charge) { throw new UnsupportedOperationException(); }
	private void addCursor(SculkSpreadManager.Cursor cursor) { throw new UnsupportedOperationException(); }
	public void tick(WorldAccess world, BlockPos pos, Random random, boolean shouldConvertToBlock) { throw new UnsupportedOperationException(); }
	public static class Cursor {
		private static ObjectArrayList<Vec3i> OFFSETS;
		public static int MAX_DECAY_DELAY;
		private static Codec<Set<Direction>> DIRECTION_SET_CODEC;
		public static Codec<SculkSpreadManager.Cursor> CODEC;
		private BlockPos pos;
		public int charge;
		private int update;
		private int decay;
		private Set<Direction> faces;
		public Cursor(BlockPos pos, int charge, int decay, int update, Optional<Set<Direction>> faces) { throw new UnsupportedOperationException(); }
		public Cursor(BlockPos pos, int charge) { throw new UnsupportedOperationException(); }
		public BlockPos getPos() { throw new UnsupportedOperationException(); }
		boolean isTooFarFrom(BlockPos pos) { throw new UnsupportedOperationException(); }
		public int getCharge() { throw new UnsupportedOperationException(); }
		public int getDecay() { throw new UnsupportedOperationException(); }
		public Set<Direction> getFaces() { throw new UnsupportedOperationException(); }
		private boolean canSpread(WorldAccess world, BlockPos pos, boolean isWorldGen) { throw new UnsupportedOperationException(); }
		public void spread(WorldAccess world, BlockPos pos, Random random, SculkSpreadManager spreadManager, boolean shouldConvertToBlock) { throw new UnsupportedOperationException(); }
		void merge(SculkSpreadManager.Cursor other) { throw new UnsupportedOperationException(); }
		private static SculkSpreadable getSpreadable(BlockState state) { throw new UnsupportedOperationException(); }
		private static List<Vec3i> shuffleOffsets(Random random) { throw new UnsupportedOperationException(); }
		private static BlockPos getSpreadPos(WorldAccess world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
		private static boolean canSpread(WorldAccess world, BlockPos sourcePos, BlockPos targetPos) { throw new UnsupportedOperationException(); }
		private static boolean canSpread(WorldAccess world, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
		public Cursor() {}
	}
	public SculkSpreadManager() {}
}
