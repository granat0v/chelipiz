package net.minecraft.entity.conversion;

import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.Scoreboard;
import java.util.Set;

public enum EntityConversionType {
	SINGLE, SPLIT_ON_DEATH;
	EntityConversionType() {}
	private static Set<ComponentType<?>> CUSTOM_COMPONENTS;
	private boolean discardOldEntity;
	EntityConversionType(boolean discardOldEntity) { throw new UnsupportedOperationException(); }
	public boolean shouldDiscardOldEntity() { throw new UnsupportedOperationException(); }
	public void setUpNewEntity(MobEntity oldEntity, MobEntity newEntity, EntityConversionContext context) { throw new UnsupportedOperationException(); }
	void copyData(MobEntity oldEntity, MobEntity newEntity, EntityConversionContext context) { throw new UnsupportedOperationException(); }
	private static <T>void copyComponent(MobEntity oldEntity, MobEntity newEntity, ComponentType<T> type) { throw new UnsupportedOperationException(); }
}
