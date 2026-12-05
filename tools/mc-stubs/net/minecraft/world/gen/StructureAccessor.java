package net.minecraft.world.gen;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryEntryList;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.structure.StructurePiece;
import net.minecraft.structure.StructureStart;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.*;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.gen.chunk.placement.StructurePlacement;
import net.minecraft.world.gen.structure.Structure;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class StructureAccessor {
	private WorldAccess world;
	private GeneratorOptions options;
	private StructureLocator locator;
	public StructureAccessor(WorldAccess world, GeneratorOptions options, StructureLocator locator) { throw new UnsupportedOperationException(); }
	public StructureAccessor forRegion(ChunkRegion region) { throw new UnsupportedOperationException(); }
	public List<StructureStart> getStructureStarts(ChunkPos pos, Predicate<Structure> predicate) { throw new UnsupportedOperationException(); }
	public List<StructureStart> getStructureStarts(ChunkSectionPos sectionPos, Structure structure) { throw new UnsupportedOperationException(); }
	public void acceptStructureStarts(Structure structure, LongSet structureStartPositions, Consumer<StructureStart> consumer) { throw new UnsupportedOperationException(); }
	public StructureStart getStructureStart(ChunkSectionPos pos, Structure structure, StructureHolder holder) { throw new UnsupportedOperationException(); }
	public void setStructureStart(ChunkSectionPos pos, Structure structure, StructureStart structureStart, StructureHolder holder) { throw new UnsupportedOperationException(); }
	public void addStructureReference(ChunkSectionPos pos, Structure structure, long reference, StructureHolder holder) { throw new UnsupportedOperationException(); }
	public boolean shouldGenerateStructures() { throw new UnsupportedOperationException(); }
	public StructureStart getStructureAt(BlockPos pos, Structure structure) { throw new UnsupportedOperationException(); }
	public StructureStart getStructureContaining(BlockPos pos, TagKey<Structure> tag) { throw new UnsupportedOperationException(); }
	public StructureStart getStructureContaining(BlockPos pos, RegistryEntryList<Structure> structures) { throw new UnsupportedOperationException(); }
	public StructureStart getStructureContaining(BlockPos pos, Predicate<RegistryEntry<Structure>> predicate) { throw new UnsupportedOperationException(); }
	public StructureStart getStructureContaining(BlockPos pos, Structure structure) { throw new UnsupportedOperationException(); }
	public boolean structureContains(BlockPos pos, StructureStart structureStart) { throw new UnsupportedOperationException(); }
	public boolean hasStructureReferences(BlockPos pos) { throw new UnsupportedOperationException(); }
	public Map<Structure, LongSet> getStructureReferences(BlockPos pos) { throw new UnsupportedOperationException(); }
	public StructurePresence getStructurePresence(ChunkPos chunkPos, Structure structure, StructurePlacement placement, boolean skipReferencedStructures) { throw new UnsupportedOperationException(); }
	public void incrementReferences(StructureStart structureStart) { throw new UnsupportedOperationException(); }
	public DynamicRegistryManager getRegistryManager() { throw new UnsupportedOperationException(); }
	public StructureAccessor() {}
}
