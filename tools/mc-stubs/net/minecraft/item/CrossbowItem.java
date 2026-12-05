package net.minecraft.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.consume.UseAction;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class CrossbowItem extends RangedWeaponItem {
	private static float DEFAULT_PULL_TIME;
	public static int RANGE;
	public static float ARROW_SPEED;
	private static float CHARGE_PROGRESS;
	private static float LOAD_PROGRESS;
	private static float DEFAULT_SPEED;
	private static float FIREWORK_ROCKET_SPEED;
	private static int MAX_USE_TICKS;
	private static float FIREWORK_EYE_OFFSET_Y;
	private static float FIREWORK_BODY_FRACTION;
	private static float FIREWORK_DISTANCE_FACTOR;
	private static CrossbowItem.LoadingSounds DEFAULT_LOADING_SOUNDS;
	private boolean charged;
	private boolean loaded;
	public CrossbowItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public Predicate<ItemStack> getHeldProjectiles() { throw new UnsupportedOperationException(); }
	public Predicate<ItemStack> getProjectiles() { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	private static float getSpeed(ChargedProjectilesComponent chargedProjectiles) { throw new UnsupportedOperationException(); }
	public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	private static boolean loadProjectiles(LivingEntity shooter, ItemStack crossbow) { throw new UnsupportedOperationException(); }
	public static boolean isCharged(ItemStack stack) { throw new UnsupportedOperationException(); }
	protected void shoot(LivingEntity shooter, ProjectileEntity projectile, int index, float speed, float divergence, float yaw, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static Vector3f calcVelocity(LivingEntity shooter, Vec3d direction, float yaw) { throw new UnsupportedOperationException(); }
	protected ProjectileEntity createArrowEntity(World world, LivingEntity shooter, ItemStack weaponStack, ItemStack projectileStack, boolean critical) { throw new UnsupportedOperationException(); }
	protected int getWeaponStackDamage(ItemStack projectile) { throw new UnsupportedOperationException(); }
	public void shootAll(World world, LivingEntity shooter, Hand hand, ItemStack stack, float speed, float divergence, LivingEntity target) { throw new UnsupportedOperationException(); }
	private static float getSoundPitch(Random random, int index) { throw new UnsupportedOperationException(); }
	private static float getSoundPitch(boolean flag, Random random) { throw new UnsupportedOperationException(); }
	public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	public int getMaxUseTime(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public static int getPullTime(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public UseAction getUseAction(ItemStack stack) { throw new UnsupportedOperationException(); }
	CrossbowItem.LoadingSounds getLoadingSounds(ItemStack stack) { throw new UnsupportedOperationException(); }
	private static float getPullProgress(int useTicks, ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public boolean isUsedOnRelease(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getRange() { throw new UnsupportedOperationException(); }
	public enum ChargeType implements StringIdentifiable {
		NONE, ARROW, ROCKET;
		ChargeType() {}
		public static Codec<CrossbowItem.ChargeType> CODEC;
		private String name;
		ChargeType(String name) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
	}
	public record LoadingSounds(Optional<RegistryEntry<SoundEvent>> start, Optional<RegistryEntry<SoundEvent>> mid, Optional<RegistryEntry<SoundEvent>> end) {
		public static Codec<CrossbowItem.LoadingSounds> CODEC;
	}
	public CrossbowItem() {}
}
