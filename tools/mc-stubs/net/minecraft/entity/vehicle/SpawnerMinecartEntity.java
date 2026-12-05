package net.minecraft.entity.vehicle;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.spawner.MobSpawnerLogic;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class SpawnerMinecartEntity extends AbstractMinecartEntity {
	private MobSpawnerLogic logic;
	private Runnable ticker;
	public SpawnerMinecartEntity(EntityType<? extends SpawnerMinecartEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected Item asItem() { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	public BlockState getDefaultContainedBlock() { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public MobSpawnerLogic getLogic() { throw new UnsupportedOperationException(); }
	private Runnable buildTicker(World world) { throw new UnsupportedOperationException(); }
	public SpawnerMinecartEntity() {}
}
