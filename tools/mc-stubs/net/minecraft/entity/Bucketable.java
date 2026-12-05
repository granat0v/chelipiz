package net.minecraft.entity;

import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import java.util.Optional;

public interface Bucketable {
	boolean isFromBucket();
	void setFromBucket(boolean fromBucket);
	void copyDataToStack(ItemStack stack);
	void copyDataFromNbt(NbtCompound nbt);
	ItemStack getBucketItem();
	SoundEvent getBucketFillSound();
	static void copyDataToStack(MobEntity entity, ItemStack stack) { throw new UnsupportedOperationException(); }
	static void copyDataFromNbt(MobEntity entity, NbtCompound nbt) { throw new UnsupportedOperationException(); }
	static <T extends LivingEntity & Bucketable>Optional<ActionResult> tryBucket(PlayerEntity player, Hand hand, T entity) { throw new UnsupportedOperationException(); }
}
