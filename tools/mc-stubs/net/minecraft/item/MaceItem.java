package net.minecraft.item;

import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.ToolComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Predicate;

public class MaceItem extends Item {
	private static int ATTACK_DAMAGE_MODIFIER_VALUE;
	private static float ATTACK_SPEED_MODIFIER_VALUE;
	public static float MINING_SPEED_MULTIPLIER;
	private static float HEAVY_SMASH_SOUND_FALL_DISTANCE_THRESHOLD;
	public static float KNOCKBACK_RANGE;
	private static float KNOCKBACK_POWER;
	private static double FALL_TIER_1_MAX;
	private static double FALL_TIER_2_MAX;
	private static double FALL_TIER_1_MULTIPLIER;
	private static double FALL_TIER_2_BASE;
	private static double FALL_TIER_2_MULTIPLIER;
	private static double FALL_TIER_3_BASE;
	public MaceItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public static AttributeModifiersComponent createAttributeModifiers() { throw new UnsupportedOperationException(); }
	public static ToolComponent createToolComponent() { throw new UnsupportedOperationException(); }
	public void postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	private Vec3d getCurrentExplosionImpactPos(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void postDamageEntity(ItemStack stack, LivingEntity target, LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public float getBonusAttackDamage(Entity target, float baseAttackDamage, DamageSource damageSource) { throw new UnsupportedOperationException(); }
	private static void knockbackNearbyEntities(World world, Entity attacker, Entity attacked) { throw new UnsupportedOperationException(); }
	private static Predicate<LivingEntity> getKnockbackPredicate(Entity attacker, Entity attacked) { throw new UnsupportedOperationException(); }
	private static double getKnockback(Entity attacker, LivingEntity attacked, Vec3d distance) { throw new UnsupportedOperationException(); }
	public static boolean shouldDealAdditionalDamage(LivingEntity attacker) { throw new UnsupportedOperationException(); }
	public DamageSource getDamageSource(LivingEntity user) { throw new UnsupportedOperationException(); }
	public MaceItem() {}
}
