package net.minecraft.structure;

import com.google.common.collect.Lists;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.mob.ShulkerEntity;
import net.minecraft.inventory.LootableInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.Pair;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import java.util.List;

public class EndCityGenerator {
	private static int MAX_DEPTH;
	static EndCityGenerator.Part BUILDING;
	static List<Pair<BlockRotation, BlockPos>> SMALL_TOWER_BRIDGE_ATTACHMENTS;
	static EndCityGenerator.Part SMALL_TOWER;
	static EndCityGenerator.Part BRIDGE_PIECE;
	static List<Pair<BlockRotation, BlockPos>> FAT_TOWER_BRIDGE_ATTACHMENTS;
	static EndCityGenerator.Part FAT_TOWER;
	static EndCityGenerator.Piece createPiece(StructureTemplateManager structureTemplateManager, EndCityGenerator.Piece lastPiece, BlockPos relativePosition, String template, BlockRotation rotation, boolean ignoreAir) { throw new UnsupportedOperationException(); }
	public static void addPieces(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, List<StructurePiece> pieces, Random random) { throw new UnsupportedOperationException(); }
	static EndCityGenerator.Piece addPiece(List<StructurePiece> pieces, EndCityGenerator.Piece piece) { throw new UnsupportedOperationException(); }
	static boolean createPart(StructureTemplateManager manager, EndCityGenerator.Part part, int depth, EndCityGenerator.Piece parent, BlockPos pos, List<StructurePiece> pieces, Random random) { throw new UnsupportedOperationException(); }
	interface Part {
		void init();
		boolean create(StructureTemplateManager manager, int depth, EndCityGenerator.Piece root, BlockPos pos, List<StructurePiece> pieces, Random random);
	}
	public static class Piece extends SimpleStructurePiece {
		public Piece(StructureTemplateManager manager, String template, BlockPos pos, BlockRotation rotation, boolean includeAir) { throw new UnsupportedOperationException(); }
		public Piece(StructureTemplateManager manager, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		private static StructurePlacementData createPlacementData(boolean includeAir, BlockRotation rotation) { throw new UnsupportedOperationException(); }
		protected Identifier getId() { throw new UnsupportedOperationException(); }
		private static Identifier getId(String template) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
}
