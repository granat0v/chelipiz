package net.minecraft.entity.mob;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.NavigationConditions;
import net.minecraft.entity.ai.pathing.PathNodeType;
import net.minecraft.entity.conversion.EntityConversionContext;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.jspecify.annotations.Nullable;

public abstract class AbstractPiglinEntity extends HostileEntity {
	protected static TrackedData<Boolean> IMMUNE_TO_ZOMBIFICATION;
	public static int TIME_TO_ZOMBIFY;
	private static int ZOMBIFICATION_NAUSEA_DURATION;
	protected int timeInOverworld;
	public AbstractPiglinEntity(EntityType<? extends AbstractPiglinEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	private void setCanPathThroughDoors() { throw new UnsupportedOperationException(); }
	protected abstract boolean canHunt();
	public void setImmuneToZombification(boolean immuneToZombification) { throw new UnsupportedOperationException(); }
	protected boolean isImmuneToZombification() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void mobTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void setTimeInOverworld(int timeInOverworld) { throw new UnsupportedOperationException(); }
	public boolean shouldZombify() { throw new UnsupportedOperationException(); }
	protected void zombify(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean isAdult() { throw new UnsupportedOperationException(); }
	public abstract PiglinActivity getActivity();
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	protected boolean isHoldingTool() { throw new UnsupportedOperationException(); }
	public void playAmbientSound() { throw new UnsupportedOperationException(); }
	protected abstract void playZombificationSound();
	public AbstractPiglinEntity() {}
}
