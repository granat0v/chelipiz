package net.minecraft.client.render.chunk;

import com.google.common.collect.ImmutableMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.crash.CrashReport;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.EmptyChunk;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.gen.chunk.DebugChunkGenerator;
import org.jspecify.annotations.Nullable;
import java.util.Map;

class RenderedChunk {
	private Map<BlockPos, BlockEntity> blockEntities;
	private PalettedContainer<BlockState> blockPalette;
	private boolean debugWorld;
	private HeightLimitView heightLimitView;
	public RenderedChunk(WorldChunk chunk, int sectionIndex) { throw new UnsupportedOperationException(); }
	public BlockEntity getBlockEntity(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public RenderedChunk() {}
}
