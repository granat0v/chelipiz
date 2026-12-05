package net.minecraft.block.entity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CommandBlock;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.server.command.CommandOutput;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.CommandBlockExecutor;

public class CommandBlockBlockEntity extends BlockEntity {
	private boolean powered;
	private boolean auto;
	private boolean conditionMet;
	private CommandBlockExecutor commandExecutor;
	public CommandBlockBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public CommandBlockExecutor getCommandExecutor() { throw new UnsupportedOperationException(); }
	public void setPowered(boolean powered) { throw new UnsupportedOperationException(); }
	public boolean isPowered() { throw new UnsupportedOperationException(); }
	public boolean isAuto() { throw new UnsupportedOperationException(); }
	public void setAuto(boolean auto) { throw new UnsupportedOperationException(); }
	public void updateCommandBlock() { throw new UnsupportedOperationException(); }
	private void scheduleAutoTick() { throw new UnsupportedOperationException(); }
	public boolean isConditionMet() { throw new UnsupportedOperationException(); }
	public boolean updateConditionMet() { throw new UnsupportedOperationException(); }
	public Type getCommandBlockType() { throw new UnsupportedOperationException(); }
	public boolean isConditionalCommandBlock() { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	public enum Type {
		SEQUENCE, AUTO, REDSTONE;
	}
	public CommandBlockBlockEntity() {}
}
