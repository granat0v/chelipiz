package net.minecraft.block.entity;

import net.minecraft.SharedConstants;
import net.minecraft.block.BlockState;
import net.minecraft.block.TrialSpawnerBlock;
import net.minecraft.block.enums.TrialSpawnerState;
import net.minecraft.block.spawner.EntityDetector;
import net.minecraft.block.spawner.TrialSpawnerLogic;
import net.minecraft.entity.EntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.state.property.Properties;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class TrialSpawnerBlockEntity extends BlockEntity implements Spawner, TrialSpawnerLogic.TrialSpawner {
	private TrialSpawnerLogic logic;
	public TrialSpawnerBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	private TrialSpawnerLogic createDefaultLogic() { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	public void setEntityType(EntityType<?> type, Random random) { throw new UnsupportedOperationException(); }
	public TrialSpawnerLogic getSpawner() { throw new UnsupportedOperationException(); }
	public TrialSpawnerState getSpawnerState() { throw new UnsupportedOperationException(); }
	public void setSpawnerState(World world, TrialSpawnerState spawnerState) { throw new UnsupportedOperationException(); }
	public void updateListeners() { throw new UnsupportedOperationException(); }
	public TrialSpawnerBlockEntity() {}
}
