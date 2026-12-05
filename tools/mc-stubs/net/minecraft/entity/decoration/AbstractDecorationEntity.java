package net.minecraft.entity.decoration;

import net.minecraft.block.AbstractRedstoneGateBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import org.apache.commons.lang3.Validate;
import java.util.Objects;
import java.util.function.Predicate;

public abstract class AbstractDecorationEntity extends BlockAttachedEntity {
	private static TrackedData<Direction> FACING;
	private static Direction DEFAULT_FACING;
	public AbstractDecorationEntity(EntityType<? extends AbstractDecorationEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public AbstractDecorationEntity(EntityType<? extends AbstractDecorationEntity> type, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public Direction getHorizontalFacing() { throw new UnsupportedOperationException(); }
	protected void setFacingInternal(Direction facing) { throw new UnsupportedOperationException(); }
	protected void setFacing(Direction facing) { throw new UnsupportedOperationException(); }
	protected void updateAttachmentPosition() { throw new UnsupportedOperationException(); }
	protected abstract Box calculateBoundingBox(BlockPos pos, Direction side);
	public boolean canStayAttached() { throw new UnsupportedOperationException(); }
	protected Box getAttachmentBox() { throw new UnsupportedOperationException(); }
	protected boolean hasNoIntersectingDecoration(boolean skipTypeCheck) { throw new UnsupportedOperationException(); }
	protected boolean isSpaceBlocked(Box box) { throw new UnsupportedOperationException(); }
	protected Box getCheckBoundingBox() { throw new UnsupportedOperationException(); }
	public abstract void onPlace();
	public ItemEntity dropStack(ServerWorld world, ItemStack stack, float yOffset) { throw new UnsupportedOperationException(); }
	public float applyRotation(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public float applyMirror(BlockMirror mirror) { throw new UnsupportedOperationException(); }
	public AbstractDecorationEntity() {}
}
