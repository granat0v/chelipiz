package net.minecraft.item;

import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.ToolComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.consume.UseAction;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.List;

public class TridentItem extends Item implements ProjectileItem {
	public static int MIN_DRAW_DURATION;
	public static float ATTACK_DAMAGE;
	public static float THROW_SPEED;
	private static float ATTACK_SPEED_MODIFIER;
	private static float RIPTIDE_JUMP_HEIGHT;
	private static int RIPTIDE_SPIN_TICKS;
	private static float RIPTIDE_SPIN_DAMAGE;
	private static int MAX_USE_TICKS;
	public TridentItem(Item.Settings settings) { throw new UnsupportedOperationException(); }
	public static AttributeModifiersComponent createAttributeModifiers() { throw new UnsupportedOperationException(); }
	public static ToolComponent createToolComponent() { throw new UnsupportedOperationException(); }
	public UseAction getUseAction(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getMaxUseTime(ItemStack stack, LivingEntity user) { throw new UnsupportedOperationException(); }
	public boolean onStoppedUsing(ItemStack stack, World world, LivingEntity user, int remainingUseTicks) { throw new UnsupportedOperationException(); }
	public ActionResult use(World world, PlayerEntity user, Hand hand) { throw new UnsupportedOperationException(); }
	public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) { throw new UnsupportedOperationException(); }
	public TridentItem() {}
}
