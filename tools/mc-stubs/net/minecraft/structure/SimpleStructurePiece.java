package net.minecraft.structure;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.StructureBlockMode;
import net.minecraft.command.argument.BlockArgumentParser;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.slf4j.Logger;
import java.util.function.Function;

public abstract class SimpleStructurePiece extends StructurePiece {
	private static Logger LOGGER;
	protected String templateIdString;
	protected StructureTemplate template;
	protected StructurePlacementData placementData;
	protected BlockPos pos;
	public SimpleStructurePiece(StructurePieceType type, int length, StructureTemplateManager structureTemplateManager, Identifier id, String templateId, StructurePlacementData placementData, BlockPos pos) { throw new UnsupportedOperationException(); }
	public SimpleStructurePiece(StructurePieceType type, NbtCompound nbt, StructureTemplateManager structureTemplateManager, Function<Identifier, StructurePlacementData> placementDataGetter) { throw new UnsupportedOperationException(); }
	protected Identifier getId() { throw new UnsupportedOperationException(); }
	protected void writeNbt(StructureContext context, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public void generate(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos, BlockPos pivot) { throw new UnsupportedOperationException(); }
	protected abstract void handleMetadata(String metadata, BlockPos pos, ServerWorldAccess world, Random random, BlockBox boundingBox);
	public void translate(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public StructureTemplate getTemplate() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public StructurePlacementData getPlacementData() { throw new UnsupportedOperationException(); }
	public SimpleStructurePiece() {}
}
