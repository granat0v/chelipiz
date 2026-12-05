package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.FlyingItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public abstract class AbstractFireballEntity extends ExplosiveProjectileEntity implements FlyingItemEntity {
	private static float MIN_RENDER_DISTANCE_SQUARED_NEW;
	private static TrackedData<ItemStack> ITEM;
	public AbstractFireballEntity(EntityType<? extends AbstractFireballEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public AbstractFireballEntity(EntityType<? extends AbstractFireballEntity> entityType, double x, double y, double z, Vec3d velocity, World world) { throw new UnsupportedOperationException(); }
	public AbstractFireballEntity(EntityType<? extends AbstractFireballEntity> entityType, LivingEntity owner, Vec3d velocity, World world) { throw new UnsupportedOperationException(); }
	public void setItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void playExtinguishSound() { throw new UnsupportedOperationException(); }
	public ItemStack getStack() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	private ItemStack getDefaultFireballItem() { throw new UnsupportedOperationException(); }
	public StackReference getStackReference(int slot) { throw new UnsupportedOperationException(); }
	public boolean shouldRender(double distance) { throw new UnsupportedOperationException(); }
	public AbstractFireballEntity() {}
}
