package net.minecraft.entity.passive;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SuspiciousStewIngredient;
import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTables;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.EffectParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.UUID;
import java.util.function.IntFunction;

public class MooshroomEntity extends AbstractCowEntity implements Shearable {
	private static TrackedData<Integer> VARIANT;
	private static int MUTATION_CHANCE;
	private static String STEW_EFFECTS_NBT_KEY;
	private static int SMOKE_PARTICLE_COUNT;
	private static int EFFECT_PARTICLE_COUNT;
	private SuspiciousStewEffectsComponent stewEffects;
	private UUID lightningId;
	public MooshroomEntity(EntityType<? extends MooshroomEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<MooshroomEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	public void onStruckByLightning(ServerWorld world, LightningEntity lightning) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	private ActionResult handleBowlInteraction(PlayerEntity player, Hand hand, ItemStack bowl) { throw new UnsupportedOperationException(); }
	private ActionResult handleFlowerInteraction(PlayerEntity player, Hand hand, ItemStack flower) { throw new UnsupportedOperationException(); }
	public void sheared(ServerWorld world, SoundCategory shearedSoundCategory, ItemStack shears) { throw new UnsupportedOperationException(); }
	public boolean isShearable() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	private Optional<SuspiciousStewEffectsComponent> getStewEffectFrom(ItemStack flower) { throw new UnsupportedOperationException(); }
	private void setVariant(Variant variant) { throw new UnsupportedOperationException(); }
	public Variant getVariant() { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	public MooshroomEntity createChild(ServerWorld serverWorld, PassiveEntity passiveEntity) { throw new UnsupportedOperationException(); }
	private Variant chooseBabyVariant(MooshroomEntity otherParent) { throw new UnsupportedOperationException(); }
	public enum Variant implements StringIdentifiable {
		RED, BROWN, DEFAULT;
		Variant() {}
		public static Codec<Variant> CODEC;
		private static IntFunction<Variant> INDEX_MAPPER;
		public static PacketCodec<ByteBuf, Variant> PACKET_CODEC;
		private String name;
		public int index;
		private BlockState mushroom;
		Variant(String name, int index, BlockState mushroom) { throw new UnsupportedOperationException(); }
		public BlockState getMushroomState() { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		private int getIndex() { throw new UnsupportedOperationException(); }
		static Variant fromIndex(int index) { throw new UnsupportedOperationException(); }
	}
	public MooshroomEntity() {}
}
