package net.minecraft.world.chunk;

import com.google.common.base.Suppliers;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.border.WorldBorder;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Supplier;

public class ChunkCache implements CollisionView {
	protected int minX;
	protected int minZ;
	protected Chunk[][] chunks;
	protected boolean empty;
	protected World world;
	private Supplier<RegistryEntry<Biome>> plainsEntryGetter;
	public ChunkCache(World world, BlockPos minPos, BlockPos maxPos) { throw new UnsupportedOperationException(); }
	private Chunk getChunk(BlockPos pos) { throw new UnsupportedOperationException(); }
	private Chunk getChunk(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public WorldBorder getWorldBorder() { throw new UnsupportedOperationException(); }
	public BlockView getChunkAsView(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
	public List<VoxelShape> getEntityCollisions(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public FluidState getFluidState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public int getBottomY() { throw new UnsupportedOperationException(); }
	public int getHeight() { throw new UnsupportedOperationException(); }
	public ChunkCache() {}
}
