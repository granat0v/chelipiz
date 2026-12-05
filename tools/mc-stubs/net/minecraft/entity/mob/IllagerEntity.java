package net.minecraft.entity.mob;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.world.World;

public abstract class IllagerEntity extends RaiderEntity {
	public IllagerEntity(EntityType<? extends IllagerEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	public IllagerEntity.State getState() { throw new UnsupportedOperationException(); }
	public boolean canTarget(LivingEntity target) { throw new UnsupportedOperationException(); }
	public boolean isInSameTeam(Entity other) { throw new UnsupportedOperationException(); }
	protected class LongDoorInteractGoal extends net.minecraft.entity.ai.goal.LongDoorInteractGoal {
		public LongDoorInteractGoal(RaiderEntity raider) { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public LongDoorInteractGoal() {}
	}
	public enum State {
		CROSSED, ATTACKING, SPELLCASTING, BOW_AND_ARROW, CROSSBOW_HOLD, CROSSBOW_CHARGE, CELEBRATING, NEUTRAL;
	}
	public IllagerEntity() {}
}
