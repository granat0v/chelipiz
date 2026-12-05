package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.spawner.MobSpawnerEntry;
import net.minecraft.block.spawner.MobSpawnerLogic;
import net.minecraft.entity.EntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class MobSpawnerBlockEntity extends BlockEntity implements Spawner {
	private MobSpawnerLogic logic;
	public MobSpawnerBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public static void clientTick(World world, BlockPos pos, BlockState state, MobSpawnerBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public static void serverTick(World world, BlockPos pos, BlockState state, MobSpawnerBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public boolean onSyncedBlockEvent(int type, int data) { throw new UnsupportedOperationException(); }
	public void setEntityType(EntityType<?> type, Random random) { throw new UnsupportedOperationException(); }
	public MobSpawnerLogic getLogic() { throw new UnsupportedOperationException(); }
	public MobSpawnerBlockEntity() {}
}
