package net.minecraft.entity.mob;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.Shearable;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTables;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;

public class BoggedEntity extends AbstractSkeletonEntity implements Shearable {
	private static int POISON_ARROW_DURATION;
	private static int HARD_ATTACK_INTERVAL;
	private static int REGULAR_ATTACK_INTERVAL;
	private static String SHEARED_KEY;
	private static TrackedData<Boolean> SHEARED;
	public static DefaultAttributeContainer.Builder createBoggedAttributes() { throw new UnsupportedOperationException(); }
	public BoggedEntity(EntityType<? extends BoggedEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public boolean isSheared() { throw new UnsupportedOperationException(); }
	public void setSheared(boolean sheared) { throw new UnsupportedOperationException(); }
	protected ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getStepSound() { throw new UnsupportedOperationException(); }
	protected PersistentProjectileEntity createArrowProjectile(ItemStack arrow, float damageModifier, ItemStack shotFrom) { throw new UnsupportedOperationException(); }
	protected int getHardAttackInterval() { throw new UnsupportedOperationException(); }
	protected int getRegularAttackInterval() { throw new UnsupportedOperationException(); }
	public void sheared(ServerWorld world, SoundCategory shearedSoundCategory, ItemStack shears) { throw new UnsupportedOperationException(); }
	private void dropShearedItems(ServerWorld world, ItemStack shears) { throw new UnsupportedOperationException(); }
	public boolean isShearable() { throw new UnsupportedOperationException(); }
	public BoggedEntity() {}
}
