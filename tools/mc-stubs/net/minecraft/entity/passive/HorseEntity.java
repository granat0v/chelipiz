package net.minecraft.entity.passive;

import net.minecraft.component.ComponentType;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Util;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class HorseEntity extends AbstractHorseEntity {
	private static int COLOR_MASK;
	private static int MARKING_MASK;
	private static int MARKING_SHIFT;
	private static int COLOR_ROLL_PARENT_A_MAX;
	private static int COLOR_ROLL_PARENT_B_MAX;
	private static int COLOR_ROLL_TOTAL;
	private static int MARKING_ROLL_PARENT_A_MAX;
	private static int MARKING_ROLL_PARENT_B_MAX;
	private static int MARKING_ROLL_TOTAL;
	private static TrackedData<Integer> VARIANT;
	private static EntityDimensions BABY_BASE_DIMENSIONS;
	public HorseEntity(EntityType<? extends HorseEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initAttributes(Random random) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	private void setHorseVariant(int variant) { throw new UnsupportedOperationException(); }
	private int getHorseVariant() { throw new UnsupportedOperationException(); }
	private void setHorseVariant(HorseColor color, HorseMarking marking) { throw new UnsupportedOperationException(); }
	public HorseColor getHorseColor() { throw new UnsupportedOperationException(); }
	private void setHorseColor(HorseColor color) { throw new UnsupportedOperationException(); }
	public HorseMarking getMarking() { throw new UnsupportedOperationException(); }
	public <T>T get(ComponentType<? extends T> type) { throw new UnsupportedOperationException(); }
	protected void copyComponentsFrom(ComponentsAccess from) { throw new UnsupportedOperationException(); }
	protected <T>boolean setApplicableComponent(ComponentType<T> type, T value) { throw new UnsupportedOperationException(); }
	protected void playWalkSound(BlockSoundGroup group) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getEatSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getAngrySound() { throw new UnsupportedOperationException(); }
	public ActionResult interactMob(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public boolean canBreedWith(AnimalEntity other) { throw new UnsupportedOperationException(); }
	public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) { throw new UnsupportedOperationException(); }
	public boolean canUseSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public void damageArmor(DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public EntityDimensions getBaseDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	public static class HorseData extends PassiveEntity.PassiveData {
		public HorseColor color;
		public HorseData(HorseColor color) { throw new UnsupportedOperationException(); }
		public HorseData() {}
	}
	public HorseEntity() {}
}
