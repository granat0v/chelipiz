package net.minecraft.client.world;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.s2c.play.ChunkData;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.BlockView;
import net.minecraft.world.Heightmap;
import net.minecraft.world.LightType;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.chunk.*;
import net.minecraft.world.chunk.light.LightingProvider;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public class ClientChunkManager extends ChunkManager {
	static Logger LOGGER;
	private WorldChunk emptyChunk;
	private LightingProvider lightingProvider;
	public ClientChunkManager.ClientChunkMap chunks;
	public ClientWorld world;
	public ClientChunkManager(ClientWorld world, int loadDistance) { throw new UnsupportedOperationException(); }
	public LightingProvider getLightingProvider() { throw new UnsupportedOperationException(); }
	private static boolean positionEquals(WorldChunk chunk, int x, int z) { throw new UnsupportedOperationException(); }
	public void unload(ChunkPos pos) { throw new UnsupportedOperationException(); }
	public WorldChunk getChunk(int i, int j, ChunkStatus chunkStatus, boolean bl) { throw new UnsupportedOperationException(); }
	public BlockView getWorld() { throw new UnsupportedOperationException(); }
	public void onChunkBiomeData(int x, int z, PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public WorldChunk loadChunkFromPacket(int x, int z, PacketByteBuf buf, Map<Heightmap.Type, long[]> heightmaps, Consumer<ChunkData.BlockEntityVisitor> consumer) { throw new UnsupportedOperationException(); }
	public void tick(BooleanSupplier shouldKeepTicking, boolean tickChunks) { throw new UnsupportedOperationException(); }
	public void setChunkMapCenter(int x, int z) { throw new UnsupportedOperationException(); }
	public void updateLoadDistance(int loadDistance) { throw new UnsupportedOperationException(); }
	private static int getChunkMapRadius(int loadDistance) { throw new UnsupportedOperationException(); }
	public String getDebugString() { throw new UnsupportedOperationException(); }
	public int getLoadedChunkCount() { throw new UnsupportedOperationException(); }
	public void onLightUpdate(LightType type, ChunkSectionPos pos) { throw new UnsupportedOperationException(); }
	public LongOpenHashSet getActiveSections() { throw new UnsupportedOperationException(); }
	public void onSectionStatusChanged(int x, int sectionY, int z, boolean previouslyEmpty) { throw new UnsupportedOperationException(); }
	final class ClientChunkMap {
		public AtomicReferenceArray< WorldChunk> chunks;
		public LongOpenHashSet activeSections;
		public int radius;
		private int diameter;
		public int centerChunkX;
		public int centerChunkZ;
		public int loadedChunkCount;
		public ClientChunkMap(int radius) { throw new UnsupportedOperationException(); }
		int getIndex(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
		void set(int index, WorldChunk chunk) { throw new UnsupportedOperationException(); }
		void unloadChunk(int index, WorldChunk chunk) { throw new UnsupportedOperationException(); }
		public void onSectionStatusChanged(int x, int sectionY, int z, boolean previouslyEmpty) { throw new UnsupportedOperationException(); }
		private void unloadChunkSections(WorldChunk chunk) { throw new UnsupportedOperationException(); }
		private void loadChunkSections(WorldChunk chunk) { throw new UnsupportedOperationException(); }
		void refreshSections(WorldChunk chunk) { throw new UnsupportedOperationException(); }
		boolean isInRadius(int chunkX, int chunkZ) { throw new UnsupportedOperationException(); }
		protected WorldChunk getChunk(int index) { throw new UnsupportedOperationException(); }
		private void writePositions(String fileName) { throw new UnsupportedOperationException(); }
		public ClientChunkMap() {}
	}
	public ClientChunkManager() {}
}
