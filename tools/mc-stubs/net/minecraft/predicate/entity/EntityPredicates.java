package net.minecraft.predicate.entity;

import com.google.common.base.Predicates;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.scoreboard.AbstractTeam;
import java.util.function.Predicate;

public final class EntityPredicates {
	public static Predicate<Entity> VALID_ENTITY;
	public static Predicate<Entity> VALID_LIVING_ENTITY;
	public static Predicate<Entity> NOT_MOUNTED;
	public static Predicate<Entity> VALID_INVENTORIES;
	public static Predicate<Entity> EXCEPT_CREATIVE_OR_SPECTATOR;
	public static Predicate<Entity> EXCEPT_SPECTATOR;
	public static Predicate<Entity> CAN_COLLIDE;
	public static Predicate<Entity> CAN_HIT;
	public EntityPredicates() { throw new UnsupportedOperationException(); }
	public static Predicate<Entity> maxDistance(double x, double y, double z, double max) { throw new UnsupportedOperationException(); }
	public static Predicate<Entity> canBePushedBy(Entity pusher) { throw new UnsupportedOperationException(); }
	public static Predicate<Entity> rides(Entity entity) { throw new UnsupportedOperationException(); }
}
