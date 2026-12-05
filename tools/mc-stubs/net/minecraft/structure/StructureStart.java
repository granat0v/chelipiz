package net.minecraft.structure;

import com.mojang.logging.LogUtils;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.structure.OceanMonumentStructure;
import net.minecraft.world.gen.structure.Structure;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;

public final class StructureStart {
	public static String INVALID;
	public static StructureStart DEFAULT;
	private static Logger LOGGER;
	private static int MIN_REFERENCES;
	private Structure structure;
	private StructurePiecesList children;
	private ChunkPos pos;
	private int references;
	private BlockBox boundingBox;
	public StructureStart(Structure structure, ChunkPos pos, int references, StructurePiecesList children) { throw new UnsupportedOperationException(); }
	public static StructureStart fromNbt(StructureContext context, NbtCompound nbt, long seed) { throw new UnsupportedOperationException(); }
	public BlockBox getBoundingBox() { throw new UnsupportedOperationException(); }
	public void place(StructureWorldAccess world, StructureAccessor structureAccessor, ChunkGenerator chunkGenerator, Random random, BlockBox chunkBox, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public NbtCompound toNbt(StructureContext context, ChunkPos chunkPos) { throw new UnsupportedOperationException(); }
	public boolean hasChildren() { throw new UnsupportedOperationException(); }
	public ChunkPos getPos() { throw new UnsupportedOperationException(); }
	public boolean isNeverReferenced() { throw new UnsupportedOperationException(); }
	public void incrementReferences() { throw new UnsupportedOperationException(); }
	public int getReferences() { throw new UnsupportedOperationException(); }
	public Structure getStructure() { throw new UnsupportedOperationException(); }
	public List<StructurePiece> getChildren() { throw new UnsupportedOperationException(); }
	public StructureStart() {}
}
