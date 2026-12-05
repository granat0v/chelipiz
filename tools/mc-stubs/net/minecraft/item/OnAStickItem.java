package net.minecraft.item;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemSteerable;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;

public class OnAStickItem<T> extends Item {
	private EntityType<T> target;
	private int damagePerUse;
	public OnAStickItem(EntityType<T> target, int damagePerUse, Item.Settings settings) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public OnAStickItem() {}
}
