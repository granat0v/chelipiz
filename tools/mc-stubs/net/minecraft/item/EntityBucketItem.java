package net.minecraft.item;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Bucketable;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class EntityBucketItem extends BucketItem {
	private EntityType<? extends MobEntity> entityType;
	private SoundEvent emptyingSound;
	public EntityBucketItem(EntityType<? extends MobEntity> type, Fluid fluid, SoundEvent emptyingSound, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public void onEmptied(LivingEntity user, World world, ItemStack stack, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected void playEmptyingSound(LivingEntity user, WorldAccess world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void spawnEntity(ServerWorld world, ItemStack stack, BlockPos pos) { throw new UnsupportedOperationException(); }
	public EntityBucketItem() {}
}
