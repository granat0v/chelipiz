package net.minecraft.entity.decoration;

import net.minecraft.block.AbstractRedstoneGateBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.map.MapState;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class ItemFrameEntity extends AbstractDecorationEntity {
	private static TrackedData<ItemStack> ITEM_STACK;
	private static TrackedData<Integer> ROTATION;
	public static int ROTATION_COUNT;
	private static float FRAME_THICKNESS;
	private static float FRAME_WIDTH;
	private static float FRAME_OFFSET;
	private float itemDropChance;
	private boolean fixed;
	public ItemFrameEntity(EntityType<? extends ItemFrameEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public ItemFrameEntity(World world, BlockPos pos, Direction facing) { throw new UnsupportedOperationException(); }
	public ItemFrameEntity(EntityType<? extends ItemFrameEntity> type, World world, BlockPos pos, Direction facing) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void setFacing(Direction facing) { throw new UnsupportedOperationException(); }
	protected final void updateAttachmentPosition() { throw new UnsupportedOperationException(); }
	protected Box calculateBoundingBox(BlockPos pos, Direction side) { throw new UnsupportedOperationException(); }
	protected Box getCheckBoundingBox() { throw new UnsupportedOperationException(); }
	private Box computeBoundingBox(BlockPos blockPos, Direction direction, boolean containsMap) { throw new UnsupportedOperationException(); }
	public boolean canStayAttached() { throw new UnsupportedOperationException(); }
	public void move(MovementType type, Vec3d movement) { throw new UnsupportedOperationException(); }
	public void addVelocity(double deltaX, double deltaY, double deltaZ) { throw new UnsupportedOperationException(); }
	public void kill(ServerWorld world) { throw new UnsupportedOperationException(); }
	private boolean shouldDropHeldStackWhenDamaged(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private static boolean canDamageWhenFixed(DamageSource damageSource) { throw new UnsupportedOperationException(); }
	public boolean clientDamage(DamageSource source) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public SoundEvent getRemoveItemSound() { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public void onBreak(ServerWorld world, Entity breaker) { throw new UnsupportedOperationException(); }
	public SoundEvent getBreakSound() { throw new UnsupportedOperationException(); }
	public void onPlace() { throw new UnsupportedOperationException(); }
	public SoundEvent getPlaceSound() { throw new UnsupportedOperationException(); }
	private void dropHeldStack(ServerWorld world, Entity entity, boolean dropSelf) { throw new UnsupportedOperationException(); }
	private void removeFromFrame(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack getHeldItemStack() { throw new UnsupportedOperationException(); }
	public MapIdComponent getMapId(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean containsMap() { throw new UnsupportedOperationException(); }
	public void setHeldItemStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void setHeldItemStack(ItemStack value, boolean update) { throw new UnsupportedOperationException(); }
	public SoundEvent getAddItemSound() { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	private void setAsStackHolder(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getRotation() { throw new UnsupportedOperationException(); }
	public void setRotation(int value) { throw new UnsupportedOperationException(); }
	private void setRotation(int value, boolean updateComparators) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public SoundEvent getRotateItemSound() { throw new UnsupportedOperationException(); }
	public int getComparatorPower() { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) { throw new UnsupportedOperationException(); }
	public void onSpawnPacket(EntitySpawnS2CPacket packet) { throw new UnsupportedOperationException(); }
	public ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	protected ItemStack getAsItemStack() { throw new UnsupportedOperationException(); }
	public float getBodyYaw() { throw new UnsupportedOperationException(); }
	public ItemFrameEntity() {}
}
