package net.minecraft.structure;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class WoodlandMansionGenerator {
	public static void addPieces(StructureTemplateManager manager, BlockPos pos, BlockRotation rotation, List<WoodlandMansionGenerator.Piece> pieces, Random random) { throw new UnsupportedOperationException(); }
	static class FirstFloorRoomPool extends WoodlandMansionGenerator.RoomPool {
		public String getSmallRoom(Random random) { throw new UnsupportedOperationException(); }
		public String getSmallSecretRoom(Random random) { throw new UnsupportedOperationException(); }
		public String getMediumFunctionalRoom(Random random, boolean staircase) { throw new UnsupportedOperationException(); }
		public String getMediumGenericRoom(Random random, boolean staircase) { throw new UnsupportedOperationException(); }
		public String getMediumSecretRoom(Random random) { throw new UnsupportedOperationException(); }
		public String getBigRoom(Random random) { throw new UnsupportedOperationException(); }
		public String getBigSecretRoom(Random random) { throw new UnsupportedOperationException(); }
	}
	static class FlagMatrix {
		private int[][] array;
		public int n;
		public int m;
		private int fallback;
		public FlagMatrix(int n, int m, int fallback) { throw new UnsupportedOperationException(); }
		public void set(int i, int j, int value) { throw new UnsupportedOperationException(); }
		public void fill(int i0, int j0, int i1, int j1, int value) { throw new UnsupportedOperationException(); }
		public int get(int i, int j) { throw new UnsupportedOperationException(); }
		public void update(int i, int j, int expected, int newValue) { throw new UnsupportedOperationException(); }
		public boolean anyMatchAround(int i, int j, int value) { throw new UnsupportedOperationException(); }
		public FlagMatrix() {}
	}
	static class GenerationPiece {
		public BlockRotation rotation;
		public BlockPos position;
		public String template;
	}
	static class LayoutGenerator {
		private StructureTemplateManager manager;
		private Random random;
		private int entranceI;
		private int entranceJ;
		public LayoutGenerator(StructureTemplateManager templateManager, Random rng) { throw new UnsupportedOperationException(); }
		public void generate(BlockPos pos, BlockRotation rotation, List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.MansionParameters parameters) { throw new UnsupportedOperationException(); }
		private void addOuterWall(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece, WoodlandMansionGenerator.FlagMatrix layout, Direction direction, int startI, int startJ, int endI, int endJ) { throw new UnsupportedOperationException(); }
		private void addRoof(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, WoodlandMansionGenerator.FlagMatrix layout, WoodlandMansionGenerator.FlagMatrix nextFloorLayout) { throw new UnsupportedOperationException(); }
		private void addEntrance(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) { throw new UnsupportedOperationException(); }
		private void addWallPiece(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) { throw new UnsupportedOperationException(); }
		private void turnLeft(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) { throw new UnsupportedOperationException(); }
		private void turnRight(List<WoodlandMansionGenerator.Piece> pieces, WoodlandMansionGenerator.GenerationPiece wallPiece) { throw new UnsupportedOperationException(); }
		private void addSmallRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction direction, WoodlandMansionGenerator.RoomPool pool) { throw new UnsupportedOperationException(); }
		private void addMediumRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction connectedRoomDirection, Direction entranceDirection, WoodlandMansionGenerator.RoomPool pool, boolean staircase) { throw new UnsupportedOperationException(); }
		private void addBigRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, Direction connectedRoomDirection, Direction entranceDirection, WoodlandMansionGenerator.RoomPool pool) { throw new UnsupportedOperationException(); }
		private void addBigSecretRoom(List<WoodlandMansionGenerator.Piece> pieces, BlockPos pos, BlockRotation rotation, WoodlandMansionGenerator.RoomPool pool) { throw new UnsupportedOperationException(); }
		public LayoutGenerator() {}
	}
	static class MansionParameters {
		private static int SIZE;
		private static int UNSET;
		private static int CORRIDOR;
		private static int ROOM;
		private static int STAIRCASE;
		private static int UNUSED;
		private static int OUTSIDE;
		private static int SMALL_ROOM_FLAG;
		private static int MEDIUM_ROOM_FLAG;
		private static int BIG_ROOM_FLAG;
		private static int ORIGIN_CELL_FLAG;
		private static int ENTRANCE_CELL_FLAG;
		private static int STAIRCASE_CELL_FLAG;
		private static int CARPET_CELL_FLAG;
		private static int ROOM_SIZE_MASK;
		private static int ROOM_ID_MASK;
		private Random random;
		public WoodlandMansionGenerator.FlagMatrix baseLayout;
		public WoodlandMansionGenerator.FlagMatrix thirdFloorLayout;
		public WoodlandMansionGenerator.FlagMatrix[] roomFlagsByFloor;
		public int entranceI;
		public int entranceJ;
		public MansionParameters(Random rng) { throw new UnsupportedOperationException(); }
		public static boolean isInsideMansion(WoodlandMansionGenerator.FlagMatrix layout, int i, int j) { throw new UnsupportedOperationException(); }
		public boolean isRoomId(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, int floor, int roomId) { throw new UnsupportedOperationException(); }
		public Direction findConnectedRoomDirection(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, int floor, int roomId) { throw new UnsupportedOperationException(); }
		private void layoutCorridor(WoodlandMansionGenerator.FlagMatrix layout, int i, int j, Direction direction, int length) { throw new UnsupportedOperationException(); }
		private boolean adjustLayoutWithRooms(WoodlandMansionGenerator.FlagMatrix layout) { throw new UnsupportedOperationException(); }
		private void layoutThirdFloor() { throw new UnsupportedOperationException(); }
		private void updateRoomFlags(WoodlandMansionGenerator.FlagMatrix layout, WoodlandMansionGenerator.FlagMatrix roomFlags) { throw new UnsupportedOperationException(); }
		public MansionParameters() {}
	}
	public static class Piece extends SimpleStructurePiece {
		public Piece(StructureTemplateManager manager, String template, BlockPos pos, BlockRotation rotation) { throw new UnsupportedOperationException(); }
		public Piece(StructureTemplateManager manager, String template, BlockPos pos, BlockRotation rotation, BlockMirror mirror) { throw new UnsupportedOperationException(); }
		public Piece(StructureTemplateManager manager, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected Identifier getId() { throw new UnsupportedOperationException(); }
		private static Identifier getId(String identifier) { throw new UnsupportedOperationException(); }
		private static StructurePlacementData createPlacementData(BlockMirror mirror, BlockRotation rotation) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
	abstract static class RoomPool {
		public abstract String getSmallRoom(Random random);
		public abstract String getSmallSecretRoom(Random random);
		public abstract String getMediumFunctionalRoom(Random random, boolean staircase);
		public abstract String getMediumGenericRoom(Random random, boolean staircase);
		public abstract String getMediumSecretRoom(Random random);
		public abstract String getBigRoom(Random random);
		public abstract String getBigSecretRoom(Random random);
	}
	static class SecondFloorRoomPool extends WoodlandMansionGenerator.RoomPool {
		public String getSmallRoom(Random random) { throw new UnsupportedOperationException(); }
		public String getSmallSecretRoom(Random random) { throw new UnsupportedOperationException(); }
		public String getMediumFunctionalRoom(Random random, boolean staircase) { throw new UnsupportedOperationException(); }
		public String getMediumGenericRoom(Random random, boolean staircase) { throw new UnsupportedOperationException(); }
		public String getMediumSecretRoom(Random random) { throw new UnsupportedOperationException(); }
		public String getBigRoom(Random random) { throw new UnsupportedOperationException(); }
		public String getBigSecretRoom(Random random) { throw new UnsupportedOperationException(); }
	}
	static class ThirdFloorRoomPool extends WoodlandMansionGenerator.SecondFloorRoomPool {
	}
}
