package net.minecraft.entity.passive;

import io.netty.buffer.ByteBuf;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.function.ValueLists;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.function.IntFunction;

public class SalmonEntity extends SchoolingFishEntity {
	private static String TYPE_KEY;
	private static TrackedData<Integer> VARIANT;
	public SalmonEntity(EntityType<? extends SalmonEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public int getMaxGroupSize() { throw new UnsupportedOperationException(); }
	public ItemStack getBucketItem() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getFlopSound() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void copyDataToStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	private void setVariant(SalmonEntity.Variant variant) { throw new UnsupportedOperationException(); }
	public SalmonEntity.Variant getVariant() { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public float getVariantScale() { throw new UnsupportedOperationException(); }
	protected EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public static enum Variant implements StringIdentifiable {
		SMALL, MEDIUM, LARGE;
		Variant() {}
		public static SalmonEntity.Variant DEFAULT;
		public static StringIdentifiable.EnumCodec<SalmonEntity.Variant> CODEC;
		static IntFunction<SalmonEntity.Variant> FROM_INDEX;
		public static PacketCodec<ByteBuf, SalmonEntity.Variant> PACKET_CODEC;
		private String id;
		public int index;
		public float scale;
		Variant(String id, int index, float scale) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		int getIndex() { throw new UnsupportedOperationException(); }
	}
	public SalmonEntity() {}
}
