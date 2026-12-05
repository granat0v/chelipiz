package net.minecraft.test;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.datafixers.util.Either;
import io.netty.channel.ChannelHandler;
import io.netty.channel.embedded.EmbeddedChannel;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.pathing.Path;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.NetworkSide;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.command.FillBiomeCommand;
import net.minecraft.server.network.ConnectedClientData;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.GameMode;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.Biome;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.*;
import java.util.stream.LongStream;

public class TestContext {
	private GameTestState test;
	private boolean hasFinalClause;
	public TestContext(GameTestState test) { throw new UnsupportedOperationException(); }
	public GameTestException createError(Text message) { throw new UnsupportedOperationException(); }
	public GameTestException createError(String translationKey, Object... args) { throw new UnsupportedOperationException(); }
	public PositionedException createError(BlockPos pos, Text message) { throw new UnsupportedOperationException(); }
	public PositionedException createError(BlockPos pos, String translationKey, Object... args) { throw new UnsupportedOperationException(); }
	public ServerWorld getWorld() { throw new UnsupportedOperationException(); }
	public BlockState getBlockState(BlockPos pos) { throw new UnsupportedOperationException(); }
	public <T extends BlockEntity>T getBlockEntity(BlockPos pos, Class<T> clazz) { throw new UnsupportedOperationException(); }
	public void killAllEntities() { throw new UnsupportedOperationException(); }
	public void killAllEntities(Class<? extends Entity> entityClass) { throw new UnsupportedOperationException(); }
	public ItemEntity spawnItem(Item item, Vec3d pos) { throw new UnsupportedOperationException(); }
	public ItemEntity spawnItem(Item item, float x, float y, float z) { throw new UnsupportedOperationException(); }
	public ItemEntity spawnItem(Item item, BlockPos pos) { throw new UnsupportedOperationException(); }
	public <E extends Entity>E spawnEntity(EntityType<E> type, BlockPos pos) { throw new UnsupportedOperationException(); }
	public <E extends Entity>List<E> spawnEntities(EntityType<E> type, BlockPos pos, int count) { throw new UnsupportedOperationException(); }
	public <E extends Entity>List<E> spawnEntities(EntityType<E> type, Vec3d pos, int count) { throw new UnsupportedOperationException(); }
	public <E extends Entity>E spawnEntity(EntityType<E> type, Vec3d pos) { throw new UnsupportedOperationException(); }
	public <E extends Entity>E spawnEntity(EntityType<E> type, Vec3d pos, SpawnReason reason) { throw new UnsupportedOperationException(); }
	public <E extends MobEntity>E spawnEntity(EntityType<E> type, int x, int y, int z, SpawnReason reason) { throw new UnsupportedOperationException(); }
	public void damage(Entity entity, DamageSource damageSource, float amount) { throw new UnsupportedOperationException(); }
	public void killEntity(Entity entity) { throw new UnsupportedOperationException(); }
	public <E extends Entity>E expectEntityInWorld(EntityType<E> type) { throw new UnsupportedOperationException(); }
	public <E extends Entity>E expectEntity(EntityType<E> type, int x, int y, int z, double margin) { throw new UnsupportedOperationException(); }
	public <E extends Entity>List<E> getEntitiesAround(EntityType<E> type, int x, int y, int z, double margin) { throw new UnsupportedOperationException(); }
	public <E extends Entity>List<E> getEntitiesAround(EntityType<E> type, Vec3d pos, double margin) { throw new UnsupportedOperationException(); }
	public <E extends Entity>E spawnEntity(EntityType<E> type, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public <E extends Entity>E spawnEntity(EntityType<E> type, float x, float y, float z) { throw new UnsupportedOperationException(); }
	public <E extends MobEntity>E spawnMob(EntityType<E> type, BlockPos pos) { throw new UnsupportedOperationException(); }
	public <E extends MobEntity>E spawnMob(EntityType<E> type, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public <E extends MobEntity>E spawnMob(EntityType<E> type, Vec3d pos) { throw new UnsupportedOperationException(); }
	public <E extends MobEntity>E spawnMob(EntityType<E> type, float x, float y, float z) { throw new UnsupportedOperationException(); }
	public void setEntityPos(MobEntity entity, float x, float y, float z) { throw new UnsupportedOperationException(); }
	public TimedTaskRunner startMovingTowards(MobEntity entity, BlockPos pos, float speed) { throw new UnsupportedOperationException(); }
	public void pushButton(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void pushButton(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void useBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void useBlock(BlockPos pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void useBlock(BlockPos pos, PlayerEntity player, BlockHitResult result) { throw new UnsupportedOperationException(); }
	public LivingEntity drown(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public LivingEntity setHealthLow(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public PlayerEntity createMockPlayer(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity createMockCreativeServerPlayerInWorld() { throw new UnsupportedOperationException(); }
	public void toggleLever(int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void toggleLever(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void putAndRemoveRedstoneBlock(BlockPos pos, long delay) { throw new UnsupportedOperationException(); }
	public void removeBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void setBlockState(int x, int y, int z, Block block) { throw new UnsupportedOperationException(); }
	public void setBlockState(int x, int y, int z, BlockState state) { throw new UnsupportedOperationException(); }
	public void setBlockState(BlockPos pos, Block block) { throw new UnsupportedOperationException(); }
	public void setBlockState(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void setBlockFacing(BlockPos pos, Block block, Direction facing) { throw new UnsupportedOperationException(); }
	public void setBlockFacing(BlockPos pos, BlockState block, Direction facing) { throw new UnsupportedOperationException(); }
	public void expectBlock(Block block, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void expectBlock(Block block, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void dontExpectBlock(Block block, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void dontExpectBlock(Block block, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void expectBlockIn(TagKey<Block> tag, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void expectBlockAtEnd(Block block, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void expectBlockAtEnd(Block block, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void checkBlock(BlockPos pos, Predicate<Block> predicate, Function<Block, Text> messageGetter) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>>void expectBlockProperty(BlockPos pos, Property<T> property, T value) { throw new UnsupportedOperationException(); }
	public <T extends Comparable<T>>void checkBlockProperty(BlockPos pos, Property<T> property, Predicate<T> predicate, Text message) { throw new UnsupportedOperationException(); }
	public void expectBlockState(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public void checkBlockState(BlockPos pos, Predicate<BlockState> predicate, Function<BlockState, Text> messageGetter) { throw new UnsupportedOperationException(); }
	public <T extends BlockEntity>void checkBlockEntity(BlockPos pos, Class<T> clazz, Predicate<T> predicate, Supplier<Text> messageGetter) { throw new UnsupportedOperationException(); }
	public void expectRedstonePower(BlockPos pos, Direction direction, IntPredicate powerPredicate, Supplier<Text> messageGetter) { throw new UnsupportedOperationException(); }
	public void expectEntity(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public void expectEntityAt(EntityType<?> type, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void expectEntityAt(EntityType<?> type, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void expectEntityInside(EntityType<?> type, Box box) { throw new UnsupportedOperationException(); }
	public void expectEntityIn(EntityType<?> type, Box box, Text message) { throw new UnsupportedOperationException(); }
	public void expectEntities(EntityType<?> type, int amount) { throw new UnsupportedOperationException(); }
	public void expectEntitiesAround(EntityType<?> type, BlockPos pos, int amount, double radius) { throw new UnsupportedOperationException(); }
	public void expectEntityAround(EntityType<?> type, BlockPos pos, double radius) { throw new UnsupportedOperationException(); }
	public <T extends Entity>List<T> getEntitiesAround(EntityType<T> type, BlockPos pos, double radius) { throw new UnsupportedOperationException(); }
	public <T extends Entity>List<T> getEntities(EntityType<T> type) { throw new UnsupportedOperationException(); }
	public void expectEntityAt(Entity entity, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void expectEntityAt(Entity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void expectItemsAt(Item item, BlockPos pos, double radius, int amount) { throw new UnsupportedOperationException(); }
	public void expectItemAt(Item item, BlockPos pos, double radius) { throw new UnsupportedOperationException(); }
	public void dontExpectItemAt(Item item, BlockPos pos, double radius) { throw new UnsupportedOperationException(); }
	public void expectItem(Item item) { throw new UnsupportedOperationException(); }
	public void dontExpectItem(Item item) { throw new UnsupportedOperationException(); }
	public void dontExpectEntity(EntityType<?> type) { throw new UnsupportedOperationException(); }
	public void dontExpectEntityAt(EntityType<?> type, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void dontExpectEntityAt(EntityType<?> type, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void dontExpectEntityBetween(EntityType<?> type, Box box) { throw new UnsupportedOperationException(); }
	public void expectEntityToTouch(EntityType<?> type, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public void dontExpectEntityToTouch(EntityType<?> type, double x, double y, double z) { throw new UnsupportedOperationException(); }
	public <E extends Entity, T>void expectEntity(BlockPos pos, EntityType<E> type, Predicate<E> predicate) { throw new UnsupportedOperationException(); }
	public <E extends Entity, T>void expectEntityWithData(BlockPos pos, EntityType<E> type, Function<? super E, T> entityDataGetter, T data) { throw new UnsupportedOperationException(); }
	public <E extends Entity, T>void expectEntityWithData(Box box, EntityType<E> type, Function<? super E, T> entityDataGetter, T data) { throw new UnsupportedOperationException(); }
	public <E extends LivingEntity>void expectEntityHoldingItem(BlockPos pos, EntityType<E> entityType, Item item) { throw new UnsupportedOperationException(); }
	public <E extends Entity & InventoryOwner>void expectEntityWithItem(BlockPos pos, EntityType<E> entityType, Item item) { throw new UnsupportedOperationException(); }
	public void expectEmptyContainer(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void expectContainerWithSingle(BlockPos pos, Item item) { throw new UnsupportedOperationException(); }
	public void expectContainerWith(BlockPos pos, Item item) { throw new UnsupportedOperationException(); }
	public void expectSameStates(BlockBox checkedBlockBox, BlockPos correctStatePos) { throw new UnsupportedOperationException(); }
	public void expectSameStates(BlockPos checkedPos, BlockPos correctStatePos) { throw new UnsupportedOperationException(); }
	public void expectContainerWith(long delay, BlockPos pos, Item item) { throw new UnsupportedOperationException(); }
	public void expectEmptyContainer(long delay, BlockPos pos) { throw new UnsupportedOperationException(); }
	public <E extends Entity, T>void expectEntityWithDataEnd(BlockPos pos, EntityType<E> type, Function<E, T> entityDataGetter, T data) { throw new UnsupportedOperationException(); }
	public <E extends Entity>void testEntity(E entity, Predicate<E> predicate, Text message) { throw new UnsupportedOperationException(); }
	public <E extends Entity, T>void testEntityProperty(E entity, Function<E, T> propertyGetter, T value, Text message) { throw new UnsupportedOperationException(); }
	public void expectEntityHasEffect(LivingEntity entity, RegistryEntry<StatusEffect> effect, int amplifier) { throw new UnsupportedOperationException(); }
	public void expectEntityAtEnd(EntityType<?> type, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void expectEntityAtEnd(EntityType<?> type, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void dontExpectEntityAtEnd(EntityType<?> type, int x, int y, int z) { throw new UnsupportedOperationException(); }
	public void dontExpectEntityAtEnd(EntityType<?> type, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void complete() { throw new UnsupportedOperationException(); }
	public void addFinalTask(Runnable runnable) { throw new UnsupportedOperationException(); }
	public void addInstantFinalTask(Runnable runnable) { throw new UnsupportedOperationException(); }
	public void addFinalTaskWithDuration(int duration, Runnable runnable) { throw new UnsupportedOperationException(); }
	public void runAtTick(long tick, Runnable runnable) { throw new UnsupportedOperationException(); }
	public void waitAndRun(long ticks, Runnable runnable) { throw new UnsupportedOperationException(); }
	public void forceRandomTick(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void forceScheduledTick(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void forceTickIceAndSnow(BlockPos pos) { throw new UnsupportedOperationException(); }
	public void forceTickIceAndSnow() { throw new UnsupportedOperationException(); }
	public int getRelativeTopY(Heightmap.Type heightmap, int x, int z) { throw new UnsupportedOperationException(); }
	public void throwPositionedException(Text message, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void throwPositionedException(Text message, Entity entity) { throw new UnsupportedOperationException(); }
	public void throwGameTestException(Text message) { throw new UnsupportedOperationException(); }
	public void throwGameTestException(String message) { throw new UnsupportedOperationException(); }
	public void addTask(Runnable task) { throw new UnsupportedOperationException(); }
	public void runAtEveryTick(Runnable task) { throw new UnsupportedOperationException(); }
	public TimedTaskRunner createTimedTaskRunner() { throw new UnsupportedOperationException(); }
	public BlockPos getAbsolutePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public BlockPos getRelativePos(BlockPos pos) { throw new UnsupportedOperationException(); }
	public Box getAbsolute(Box box) { throw new UnsupportedOperationException(); }
	public Box getRelative(Box box) { throw new UnsupportedOperationException(); }
	public Vec3d getAbsolute(Vec3d pos) { throw new UnsupportedOperationException(); }
	public Vec3d getRelative(Vec3d pos) { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public Direction getDirection() { throw new UnsupportedOperationException(); }
	public Direction rotate(Direction direction) { throw new UnsupportedOperationException(); }
	public void assertTrue(boolean condition, Text message) { throw new UnsupportedOperationException(); }
	public void assertTrue(boolean condition, String message) { throw new UnsupportedOperationException(); }
	public <N>void assertEquals(N expected, N value, String message) { throw new UnsupportedOperationException(); }
	public <N>void assertEquals(N expected, N value, Text message) { throw new UnsupportedOperationException(); }
	public void assertFalse(boolean condition, Text message) { throw new UnsupportedOperationException(); }
	public void assertFalse(boolean condition, String message) { throw new UnsupportedOperationException(); }
	public long getTick() { throw new UnsupportedOperationException(); }
	public Box getTestBox() { throw new UnsupportedOperationException(); }
	public Box getRelativeTestBox() { throw new UnsupportedOperationException(); }
	public void forEachRelativePos(Consumer<BlockPos> posConsumer) { throw new UnsupportedOperationException(); }
	public void forEachRemainingTick(Runnable runnable) { throw new UnsupportedOperationException(); }
	public void useStackOnBlock(PlayerEntity player, ItemStack stack, BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public void setBiome(RegistryKey<Biome> biome) { throw new UnsupportedOperationException(); }
	private void markFinalCause() { throw new UnsupportedOperationException(); }
	public TestContext() {}
}
