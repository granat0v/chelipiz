package net.minecraft.entity.ai.goal;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Hand;
import org.jspecify.annotations.Nullable;
import java.util.function.Predicate;

public class HoldInHandsGoal<T> extends Goal {
	private T actor;
	private ItemStack item;
	private Predicate<? super T> condition;
	private SoundEvent sound;
	public HoldInHandsGoal(T actor, ItemStack item, SoundEvent sound, Predicate<? super T> condition) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public HoldInHandsGoal() {}
}
