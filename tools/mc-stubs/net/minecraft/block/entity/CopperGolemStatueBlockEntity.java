package net.minecraft.block.entity;

import net.minecraft.block.BlockState;
import net.minecraft.block.CopperGolemStatueBlock;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlockStateComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.passive.CopperGolemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;

public class CopperGolemStatueBlockEntity extends BlockEntity {
	public CopperGolemStatueBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void copyDataFrom(CopperGolemEntity copperGolemEntity) { throw new UnsupportedOperationException(); }
	public CopperGolemEntity createCopperGolem(BlockState state) { throw new UnsupportedOperationException(); }
	private CopperGolemEntity setupEntity(BlockState state, CopperGolemEntity entity) { throw new UnsupportedOperationException(); }
	public BlockEntityUpdateS2CPacket toUpdatePacket() { throw new UnsupportedOperationException(); }
	public ItemStack withComponents(ItemStack stack, CopperGolemStatueBlock.Pose pose) { throw new UnsupportedOperationException(); }
	public CopperGolemStatueBlockEntity() {}
}
