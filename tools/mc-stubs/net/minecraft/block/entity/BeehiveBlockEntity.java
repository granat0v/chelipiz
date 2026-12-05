package net.minecraft.block.entity;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BeehiveBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.FireBlock;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BeesComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.passive.BeeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.debug.DebugSubscriptionTypes;
import net.minecraft.world.debug.DebugTrackable;
import net.minecraft.world.debug.data.BeeHiveDebugData;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class BeehiveBlockEntity extends BlockEntity {
	static Logger LOGGER;
	private static String FLOWER_POS_KEY;
	private static String BEES_KEY;
	static List<String> IRRELEVANT_BEE_NBT_KEYS;
	public static int MAX_BEE_COUNT;
	private static int ANGERED_CANNOT_ENTER_HIVE_TICKS;
	private static int MIN_OCCUPATION_TICKS_WITH_NECTAR;
	public static int MIN_OCCUPATION_TICKS_WITHOUT_NECTAR;
	private List<BeehiveBlockEntity.Bee> bees;
	private BlockPos flowerPos;
	public BeehiveBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void markDirty() { throw new UnsupportedOperationException(); }
	public boolean isNearFire() { throw new UnsupportedOperationException(); }
	public boolean hasNoBees() { throw new UnsupportedOperationException(); }
	public boolean isFullOfBees() { throw new UnsupportedOperationException(); }
	public void angerBees(PlayerEntity player, BlockState state, BeehiveBlockEntity.BeeState beeState) { throw new UnsupportedOperationException(); }
	private List<Entity> tryReleaseBee(BlockState state, BeehiveBlockEntity.BeeState beeState) { throw new UnsupportedOperationException(); }
	public int getBeeCount() { throw new UnsupportedOperationException(); }
	public static int getHoneyLevel(BlockState state) { throw new UnsupportedOperationException(); }
	public boolean isSmoked() { throw new UnsupportedOperationException(); }
	public void tryEnterHive(BeeEntity entity) { throw new UnsupportedOperationException(); }
	public void addBee(BeehiveBlockEntity.BeeData bee) { throw new UnsupportedOperationException(); }
	private static boolean releaseBee(World world, BlockPos pos, BlockState state, BeehiveBlockEntity.BeeData bee, List<Entity> entities, BeehiveBlockEntity.BeeState beeState, BlockPos flowerPos) { throw new UnsupportedOperationException(); }
	private boolean hasFlowerPos() { throw new UnsupportedOperationException(); }
	private static void tickBees(World world, BlockPos pos, BlockState state, List<BeehiveBlockEntity.Bee> bees, BlockPos flowerPos) { throw new UnsupportedOperationException(); }
	public static void serverTick(World world, BlockPos pos, BlockState state, BeehiveBlockEntity blockEntity) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readComponents(ComponentsAccess components) { throw new UnsupportedOperationException(); }
	protected void addComponents(ComponentMap.Builder builder) { throw new UnsupportedOperationException(); }
	public void removeFromCopiedStackData(WriteView view) { throw new UnsupportedOperationException(); }
	private List<BeehiveBlockEntity.BeeData> createBeesData() { throw new UnsupportedOperationException(); }
	public void registerTracking(ServerWorld world, DebugTrackable.Tracker tracker) { throw new UnsupportedOperationException(); }
	static class Bee {
		private BeehiveBlockEntity.BeeData data;
		private int ticksInHive;
		public Bee(BeehiveBlockEntity.BeeData data) { throw new UnsupportedOperationException(); }
		public boolean canExitHive() { throw new UnsupportedOperationException(); }
		public BeehiveBlockEntity.BeeData createData() { throw new UnsupportedOperationException(); }
		public boolean hasNectar() { throw new UnsupportedOperationException(); }
		public Bee() {}
	}
	public record BeeData(TypedEntityData<EntityType<?>> entityData, int ticksInHive, int minTicksInHive) {
		public static Codec<BeehiveBlockEntity.BeeData> CODEC;
		public static Codec<List<BeehiveBlockEntity.BeeData>> LIST_CODEC;
		public static PacketCodec<RegistryByteBuf, BeehiveBlockEntity.BeeData> PACKET_CODEC;
		public static BeehiveBlockEntity.BeeData of(Entity entity) { throw new UnsupportedOperationException(); }
		public static BeehiveBlockEntity.BeeData create(int ticksInHive) { throw new UnsupportedOperationException(); }
		public Entity loadEntity(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
		private static void tickEntity(int ticksInHive, BeeEntity beeEntity) { throw new UnsupportedOperationException(); }
	}
	public enum BeeState {
		HONEY_DELIVERED, BEE_RELEASED, EMERGENCY;
	}
	public BeehiveBlockEntity() {}
}
