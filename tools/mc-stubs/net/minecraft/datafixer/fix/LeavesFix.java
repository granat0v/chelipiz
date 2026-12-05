package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.*;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.math.WordPackedArray;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.stream.Collectors;

public class LeavesFix extends DataFix {
	private static int SIDE_FLAG_NORTH_WEST;
	private static int SIDE_FLAG_WEST;
	private static int SIDE_FLAG_SOUTH_WEST;
	private static int SIDE_FLAG_SOUTH;
	private static int SIDE_FLAG_SOUTH_EAST;
	private static int SIDE_FLAG_EAST;
	private static int SIDE_FLAG_NORTH_EAST;
	private static int SIDE_FLAG_NORTH;
	private static int[][] AXIAL_OFFSETS;
	private static int DISTANCE_MASK;
	private static int BITS_PER_BLOCK;
	private static int BLOCKS_PER_SECTION;
	static Object2IntMap<String> LEAVES_MAP;
	static Set<String> LOGS_MAP;
	public LeavesFix(Schema schema, boolean outputChanges) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public static int packLocalPos(int localX, int localY, int localZ) { throw new UnsupportedOperationException(); }
	private int getX(int packedLocalPos) { throw new UnsupportedOperationException(); }
	private int getY(int packedLocalPos) { throw new UnsupportedOperationException(); }
	private int getZ(int packedLocalPos) { throw new UnsupportedOperationException(); }
	public static int getBoundaryClassBit(boolean westernmost, boolean easternmost, boolean northernmost, boolean southernmost) { throw new UnsupportedOperationException(); }
	public static final class LeavesLogFixer extends LeavesFix.ListFixer {
		private static String PERSISTENT;
		private static String DECAYABLE;
		private static String DISTANCE;
		private IntSet leafIndices;
		private IntSet logIndices;
		private Int2IntMap leafStates;
		public LeavesLogFixer(Typed<?> typed, Schema schema) { throw new UnsupportedOperationException(); }
		protected boolean computeIsFixed() { throw new UnsupportedOperationException(); }
		private Dynamic<?> createLeafProperties(Dynamic<?> tag, String name, boolean persistent, int distance) { throw new UnsupportedOperationException(); }
		public boolean isLog(int index) { throw new UnsupportedOperationException(); }
		public boolean isLeaf(int index) { throw new UnsupportedOperationException(); }
		int getDistanceToLog(int index) { throw new UnsupportedOperationException(); }
		void computeLeafStates(int packedLocalPos, int propertyIndex, int distance) { throw new UnsupportedOperationException(); }
		public LeavesLogFixer() {}
	}
	public abstract static class ListFixer {
		protected static String BLOCK_STATES_KEY;
		protected static String NAME_KEY;
		protected static String PROPERTIES_KEY;
		private Type<Pair<String, Dynamic<?>>> blockStateType;
		protected OpticFinder<List<Pair<String, Dynamic<?>>>> paletteFinder;
		protected List<Dynamic<?>> properties;
		protected int y;
		protected WordPackedArray blockStateMap;
		public ListFixer(Typed<?> sectionTyped, Schema inputSchema) { throw new UnsupportedOperationException(); }
		protected void computeFixableBlockStates(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
		public Typed<?> finalizeFix(Typed<?> typed) { throw new UnsupportedOperationException(); }
		public boolean isFixed() { throw new UnsupportedOperationException(); }
		public int blockStateAt(int index) { throw new UnsupportedOperationException(); }
		protected int computeFlags(String leafBlockName, boolean persistent, int distance) { throw new UnsupportedOperationException(); }
		int getY() { throw new UnsupportedOperationException(); }
		protected abstract boolean computeIsFixed();
		public ListFixer() {}
	}
	private static Object2IntMap<String> buildLeavesMap() { throw new UnsupportedOperationException(); }
	public LeavesFix() {}
}
