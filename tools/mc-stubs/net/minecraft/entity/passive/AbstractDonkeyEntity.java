package net.minecraft.entity.passive;

import net.minecraft.block.Blocks;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.inventory.StackWithSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public abstract class AbstractDonkeyEntity extends AbstractHorseEntity {
	private static int CHEST_SLOT_ID;
	private static int INVENTORY_COLUMNS_WITH_CHEST;
	private static TrackedData<Boolean> CHEST;
	private EntityDimensions babyBaseDimensions;
	public AbstractDonkeyEntity(EntityType<? extends AbstractDonkeyEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initAttributes(Random random) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createAbstractDonkeyAttributes() { throw new UnsupportedOperationException(); }
	public boolean hasChest() { throw new UnsupportedOperationException(); }
	public void setHasChest(boolean hasChest) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected void dropInventory(ServerWorld world) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private void addChest(PlayerEntity player, ItemStack chest) { throw new UnsupportedOperationException(); }
	public Vec3d[] getQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	protected void playAddChestSound() { throw new UnsupportedOperationException(); }
	public int getInventoryColumns() { throw new UnsupportedOperationException(); }
	public AbstractDonkeyEntity() {}
}
