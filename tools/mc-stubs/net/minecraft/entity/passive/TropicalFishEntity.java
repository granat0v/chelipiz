package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.Blocks;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipAppender;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.Util;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntFunction;

public class TropicalFishEntity extends SchoolingFishEntity {
	public static TropicalFishEntity.Variant DEFAULT_VARIANT;
	private static TrackedData<Integer> VARIANT;
	public static List<TropicalFishEntity.Variant> COMMON_VARIANTS;
	private boolean commonSpawn;
	public TropicalFishEntity(EntityType<? extends TropicalFishEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public static String getToolTipForVariant(int variant) { throw new UnsupportedOperationException(); }
	static int getVariantId(TropicalFishEntity.Pattern variety, DyeColor baseColor, DyeColor patternColor) { throw new UnsupportedOperationException(); }
	public static DyeColor getBaseColor(int variant) { throw new UnsupportedOperationException(); }
	public static DyeColor getPatternColor(int variant) { throw new UnsupportedOperationException(); }
	public static TropicalFishEntity.Pattern getVariety(int variant) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	private void setTropicalFishVariant(int variant) { throw new UnsupportedOperationException(); }
	public boolean spawnsTooManyForEachTry(int count) { throw new UnsupportedOperationException(); }
	private int getTropicalFishVariant() { throw new UnsupportedOperationException(); }
	public DyeColor getBaseColor() { throw new UnsupportedOperationException(); }
	public DyeColor getPatternColor() { throw new UnsupportedOperationException(); }
	public TropicalFishEntity.Pattern getVariety() { throw new UnsupportedOperationException(); }
	private void setVariety(TropicalFishEntity.Pattern variety) { throw new UnsupportedOperationException(); }
	private void setBaseColor(DyeColor baseColor) { throw new UnsupportedOperationException(); }
	private void setPatternColor(DyeColor patternColor) { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public void copyDataToStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public ItemStack getBucketItem() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getFlopSound() { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public static boolean canTropicalFishSpawn(EntityType<TropicalFishEntity> type, WorldAccess world, SpawnReason reason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public static enum Pattern implements StringIdentifiable, TooltipAppender {
		KOB, SUNSTREAK, SNOOPER, DASHER, BRINELY, SPOTTY, FLOPPER, STRIPEY, GLITTER, BLOCKFISH, BETTY, CLAYFISH;
		Pattern() {}
		public static Codec<TropicalFishEntity.Pattern> CODEC;
		private static IntFunction<TropicalFishEntity.Pattern> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, TropicalFishEntity.Pattern> PACKET_CODEC;
		private String id;
		private Text text;
		private TropicalFishEntity.Size size;
		private int index;
		Pattern(String id, TropicalFishEntity.Size size, int index) { throw new UnsupportedOperationException(); }
		public static TropicalFishEntity.Pattern byIndex(int index) { throw new UnsupportedOperationException(); }
		public TropicalFishEntity.Size getSize() { throw new UnsupportedOperationException(); }
		public int getIndex() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		public Text getText() { throw new UnsupportedOperationException(); }
		public void appendTooltip(Item.TooltipContext context, Consumer<Text> textConsumer, TooltipType type, ComponentsAccess components) { throw new UnsupportedOperationException(); }
	}
	public static enum Size {
		SMALL, LARGE;
		Size() {}
		public int index;
		Size(int index) { throw new UnsupportedOperationException(); }
	}
	static class TropicalFishData extends SchoolingFishEntity.FishData {
		public TropicalFishEntity.Variant variant;
		public TropicalFishData(TropicalFishEntity leader, TropicalFishEntity.Variant variant) { throw new UnsupportedOperationException(); }
		public TropicalFishData() {}
	}
	public record Variant(TropicalFishEntity.Pattern pattern, DyeColor baseColor, DyeColor patternColor) {
		public static Codec<TropicalFishEntity.Variant> CODEC;
		public int getId() { throw new UnsupportedOperationException(); }
	}
	public TropicalFishEntity() {}
}
