package net.minecraft.entity.mob;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;

public class SkeletonEntity extends AbstractSkeletonEntity {
	private static int TOTAL_CONVERSION_TIME;
	private static TrackedData<Boolean> CONVERTING;
	public static String STRAY_CONVERSION_TIME_KEY;
	private static int DEFAULT_STRAY_CONVERSION_TIME;
	private int inPowderSnowTime;
	private int conversionTime;
	public SkeletonEntity(EntityType<? extends SkeletonEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean isConverting() { throw new UnsupportedOperationException(); }
	public void setConverting(boolean converting) { throw new UnsupportedOperationException(); }
	public boolean isShaking() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public void setConversionTime(int time) { throw new UnsupportedOperationException(); }
	protected void convertToStray() { throw new UnsupportedOperationException(); }
	public boolean canFreeze() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	SoundEvent getStepSound() { throw new UnsupportedOperationException(); }
	public SkeletonEntity() {}
}
