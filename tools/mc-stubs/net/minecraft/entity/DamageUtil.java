package net.minecraft.entity;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;

public class DamageUtil {
	public static float MAX_ARMOR_VALUE;
	public static float ARMOR_PROTECTION_DIVISOR;
	public static float ARMOR_TOUGHNESS_BASE;
	public static float MIN_ARMOR_FACTOR;
	private static int ARMOR_TOUGHNESS_DIVISOR;
	public static float getDamageLeft(LivingEntity armorWearer, float damageAmount, DamageSource damageSource, float armor, float armorToughness) { throw new UnsupportedOperationException(); }
	public static float getInflictedDamage(float damageDealt, float protection) { throw new UnsupportedOperationException(); }
}
