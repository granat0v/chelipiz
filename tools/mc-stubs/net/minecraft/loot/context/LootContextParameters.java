package net.minecraft.loot.context;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.context.ContextParameter;
import net.minecraft.util.math.Vec3d;

public class LootContextParameters {
	public static ContextParameter<Entity> THIS_ENTITY;
	public static ContextParameter<Entity> INTERACTING_ENTITY;
	public static ContextParameter<Entity> TARGET_ENTITY;
	public static ContextParameter<PlayerEntity> LAST_DAMAGE_PLAYER;
	public static ContextParameter<DamageSource> DAMAGE_SOURCE;
	public static ContextParameter<Entity> ATTACKING_ENTITY;
	public static ContextParameter<Entity> DIRECT_ATTACKING_ENTITY;
	public static ContextParameter<Vec3d> ORIGIN;
	public static ContextParameter<BlockState> BLOCK_STATE;
	public static ContextParameter<BlockEntity> BLOCK_ENTITY;
	public static ContextParameter<ItemStack> TOOL;
	public static ContextParameter<Float> EXPLOSION_RADIUS;
	public static ContextParameter<Integer> ENCHANTMENT_LEVEL;
	public static ContextParameter<Boolean> ENCHANTMENT_ACTIVE;
}
