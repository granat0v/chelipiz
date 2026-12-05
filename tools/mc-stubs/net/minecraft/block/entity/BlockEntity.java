package net.minecraft.block.entity;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.fabricmc.fabric.api.blockview.v2.RenderDataBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.component.*;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.World;
import net.minecraft.world.debug.DebugTrackable;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.HashSet;
import java.util.Set;

public abstract class BlockEntity implements DebugTrackable, RenderDataBlockEntity, AttachmentTarget {
	private static Codec<BlockEntityType<?>> TYPE_CODEC;
	private static Logger LOGGER;
	private BlockEntityType<?> type;
	protected World world;
	protected BlockPos pos;
	protected boolean removed;
	private BlockState cachedState;
	private ComponentMap components;
	public BlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private void validateSupports(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean supports(BlockState state) { throw new UnsupportedOperationException(); }
	public static BlockPos posFromNbt(ChunkPos chunkPos, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	public World getWorld() { throw new UnsupportedOperationException(); }
	public void setWorld(World world) { throw new UnsupportedOperationException(); }
	public boolean hasWorld() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public final void read(ReadView view) { throw new UnsupportedOperationException(); }
	public final void readComponentlessData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public final NbtCompound createNbtWithIdentifyingData(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void writeFullData(WriteView view) { throw new UnsupportedOperationException(); }
	public void writeDataWithId(WriteView view) { throw new UnsupportedOperationException(); }
	public final NbtCompound createNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void writeDataWithoutId(WriteView data) { throw new UnsupportedOperationException(); }
	public final NbtCompound createComponentlessNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void writeComponentlessData(WriteView view) { throw new UnsupportedOperationException(); }
	private void writeId(WriteView view) { throw new UnsupportedOperationException(); }
	public static void writeId(WriteView view, BlockEntityType<?> type) { throw new UnsupportedOperationException(); }
	private void writeIdentifyingData(WriteView view) { throw new UnsupportedOperationException(); }
	public static BlockEntity createFromNbt(BlockPos pos, BlockState state, NbtCompound nbt, RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	protected static void markDirty(World world, BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public BlockState getCachedState() { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public boolean isRemoved() { throw new UnsupportedOperationException(); }
	public void markRemoved() { throw new UnsupportedOperationException(); }
	public void cancelRemoval() { throw new UnsupportedOperationException(); }
	public void onBlockReplaced(BlockPos pos, BlockState oldState) { throw new UnsupportedOperationException(); }
	public boolean onSyncedBlockEvent(int type, int data) { throw new UnsupportedOperationException(); }
	public void populateCrashReport(CrashReportSection crashReportSection) { throw new UnsupportedOperationException(); }
	public String getNameForReport() { throw new UnsupportedOperationException(); }
	public BlockEntityType<?> getType() { throw new UnsupportedOperationException(); }
	public void setCachedState(BlockState state) { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	public final void readComponents(ItemStack stack) { throw new UnsupportedOperationException(); }
	public final void readComponents(ComponentMap defaultComponents, ComponentChanges components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public final ComponentMap createComponentMap() { throw new UnsupportedOperationException(); }
	public ComponentMap getComponents() { throw new UnsupportedOperationException(); }
	public void setComponents(ComponentMap components) { throw new UnsupportedOperationException(); }
	public static Text tryParseCustomName(ReadView view, String key) { throw new UnsupportedOperationException(); }
	public ErrorReporter.Context getReporterContext() { throw new UnsupportedOperationException(); }
	public void registerTracking(ServerWorld world, DebugTrackable.Tracker tracker) { throw new UnsupportedOperationException(); }
	record ReporterContext(BlockEntity blockEntity) implements ErrorReporter.Context {
		public String getName() { throw new UnsupportedOperationException(); }
	}
	public BlockEntity() {}
}
