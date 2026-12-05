package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.LootTables;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.VillagerProfession;
import java.util.Map;
import java.util.Optional;

public class GiveGiftsToHeroTask extends MultiTickTask<VillagerEntity> {
	private static int MAX_DISTANCE;
	private static int DEFAULT_DURATION;
	private static int MAX_EXTRA_GIFT_DELAY;
	private static int RUN_TIME;
	private static float WALK_SPEED;
	private static Map<RegistryKey<VillagerProfession>, RegistryKey<LootTable>> GIFTS;
	private int ticksLeft;
	private boolean done;
	private long startTime;
	public GiveGiftsToHeroTask(int delay) { throw new UnsupportedOperationException(); }
	protected boolean shouldRun(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	protected void run(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected boolean shouldKeepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void keepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	protected void finishRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void giveGifts(ServerWorld world, VillagerEntity villager, LivingEntity recipient) { throw new UnsupportedOperationException(); }
	private static RegistryKey<LootTable> getGiftLootTable(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private boolean isNearestPlayerHero(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private Optional<PlayerEntity> getNearestPlayerIfHero(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private boolean isHero(PlayerEntity player) { throw new UnsupportedOperationException(); }
	private boolean isCloseEnough(VillagerEntity villager, PlayerEntity player) { throw new UnsupportedOperationException(); }
	private static int getNextGiftDelay(ServerWorld world) { throw new UnsupportedOperationException(); }
	public GiveGiftsToHeroTask() {}
}
