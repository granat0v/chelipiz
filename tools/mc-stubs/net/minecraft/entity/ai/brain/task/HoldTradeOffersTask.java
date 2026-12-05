package net.minecraft.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.EntityLookTarget;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.village.TradeOffer;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class HoldTradeOffersTask extends MultiTickTask<VillagerEntity> {
	private static int RUN_INTERVAL;
	private static int OFFER_SHOWING_INTERVAL;
	private static double MAX_TRADE_DISTANCE_SQ;
	private static float HELD_ITEM_DROP_CHANCE;
	private static float NO_DROP_CHANCE;
	private ItemStack customerHeldStack;
	private List<ItemStack> offers;
	private int offerShownTicks;
	private int offerIndex;
	private int ticksLeft;
	public HoldTradeOffersTask(int minRunTime, int maxRunTime) { throw new UnsupportedOperationException(); }
	public boolean shouldRun(ServerWorld world, VillagerEntity entity) { throw new UnsupportedOperationException(); }
	public boolean shouldKeepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	public void run(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	public void keepRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	public void finishRunning(ServerWorld world, VillagerEntity entity, long time) { throw new UnsupportedOperationException(); }
	private void setupOffers(LivingEntity customer, VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private void holdFirstOffer(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private void loadPossibleOffers(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private boolean isPossible(TradeOffer offer) { throw new UnsupportedOperationException(); }
	private static void holdNothing(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private static void holdOffer(VillagerEntity villager, ItemStack stack) { throw new UnsupportedOperationException(); }
	private LivingEntity findPotentialCustomer(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	private void refreshShownOffer(VillagerEntity villager) { throw new UnsupportedOperationException(); }
	public HoldTradeOffersTask() {}
}
