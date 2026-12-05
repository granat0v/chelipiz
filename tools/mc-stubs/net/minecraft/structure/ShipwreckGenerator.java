package net.minecraft.structure;

import net.minecraft.inventory.LootableInventory;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKey;
import net.minecraft.structure.processor.BlockIgnoreStructureProcessor;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import java.util.Map;

public class ShipwreckGenerator {
	private static int LARGE_SIZE_LIMIT;
	static BlockPos DEFAULT_POSITION;
	private static Identifier[] BEACHED_TEMPLATES;
	private static Identifier[] REGULAR_TEMPLATES;
	static Map<String, RegistryKey<LootTable>> LOOT_TABLES;
	public static ShipwreckGenerator.Piece addParts(StructureTemplateManager structureTemplateManager, BlockPos pos, BlockRotation rotation, StructurePiecesHolder holder, Random random, boolean beached) { throw new UnsupportedOperationException(); }
	public static class Piece extends SimpleStructurePiece {
		private boolean grounded;
		public Piece(StructureTemplateManager manager, Identifier identifier, BlockPos pos, BlockRotation rotation, boolean grounded) { throw new UnsupportedOperationException(); }
		public Piece(StructureTemplateManager manager, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
		private static StructurePlacementData createPlacementData(BlockRotation rotation) { throw new UnsupportedOperationException(); }
		protected void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox) { throw new UnsupportedOperationException(); }
		public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
		public boolean isTooLargeForNormalGeneration() { throw new UnsupportedOperationException(); }
		public int findGroundedY(int y, Random random) { throw new UnsupportedOperationException(); }
		public void setY(int y) { throw new UnsupportedOperationException(); }
		public Piece() {}
	}
}
