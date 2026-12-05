package net.minecraft.item;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.Unit;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public abstract class RangedWeaponItem extends Item {
	public static Predicate<ItemStack> BOW_PROJECTILES;
	public static Predicate<ItemStack> CROSSBOW_HELD_PROJECTILES;
	public RangedWeaponItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public Predicate<ItemStack> getHeldProjectiles() { throw new UnsupportedOperationException(); }
	public abstract Predicate<ItemStack> getProjectiles();
	public static ItemStack getHeldProjectile(LivingEntity entity, Predicate<ItemStack> predicate) { throw new UnsupportedOperationException(); }
	public abstract int getRange();
	protected void shootAll(ServerWorld world, LivingEntity shooter, Hand hand, ItemStack stack, List<ItemStack> projectiles, float speed, float divergence, boolean critical, LivingEntity target) { throw new UnsupportedOperationException(); }
	protected int getWeaponStackDamage(ItemStack projectile) { throw new UnsupportedOperationException(); }
	protected abstract void shoot(LivingEntity shooter, ProjectileEntity projectile, int index, float speed, float divergence, float yaw, LivingEntity target);
	protected ProjectileEntity createArrowEntity(World world, LivingEntity shooter, ItemStack weaponStack, ItemStack projectileStack, boolean critical) { throw new UnsupportedOperationException(); }
	protected static List<ItemStack> load(ItemStack stack, ItemStack projectileStack, LivingEntity shooter) { throw new UnsupportedOperationException(); }
	protected static ItemStack getProjectile(ItemStack stack, ItemStack projectileStack, LivingEntity shooter, boolean multishot) { throw new UnsupportedOperationException(); }
	public RangedWeaponItem() {}
}
