package net.minecraft.entity.ai.goal;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.provider.EnchantmentProviders;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.mob.SkeletonHorseEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.LocalDifficulty;
import org.jspecify.annotations.Nullable;

public class SkeletonHorseTrapTriggerGoal extends Goal {
	private static double TRIGGER_RADIUS;
	private static int EXTRA_RIDERS;
	private static int REGEN_DELAY;
	private static double SCATTER_SPREAD;
	private SkeletonHorseEntity skeletonHorse;
	public SkeletonHorseTrapTriggerGoal(SkeletonHorseEntity skeletonHorse) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private AbstractHorseEntity getHorse(LocalDifficulty difficulty) { throw new UnsupportedOperationException(); }
	private SkeletonEntity getSkeleton(LocalDifficulty difficulty, AbstractHorseEntity vehicle) { throw new UnsupportedOperationException(); }
	private void enchantEquipment(SkeletonEntity rider, EquipmentSlot slot, LocalDifficulty difficulty) { throw new UnsupportedOperationException(); }
	public SkeletonHorseTrapTriggerGoal() {}
}
