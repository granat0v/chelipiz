package net.minecraft.entity.decoration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.UUID;

public class InteractionEntity extends Entity implements Attackable, Targeter {
	private static TrackedData<Float> WIDTH;
	private static TrackedData<Float> HEIGHT;
	private static TrackedData<Boolean> RESPONSE;
	private static float DEFAULT_WIDTH;
	private static float DEFAULT_HEIGHT;
	private Interaction attack;
	private Interaction interaction;
	public InteractionEntity(EntityType<?> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public boolean canBeHitByProjectile() { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public PistonBehavior getPistonBehavior() { throw new UnsupportedOperationException(); }
	public boolean canAvoidTraps() { throw new UnsupportedOperationException(); }
	public boolean handleAttack(Entity attacker) { throw new UnsupportedOperationException(); }
	public final boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public LivingEntity getLastAttacker() { throw new UnsupportedOperationException(); }
	public LivingEntity getTarget() { throw new UnsupportedOperationException(); }
	public final void setInteractionWidth(float width) { throw new UnsupportedOperationException(); }
	public final float getInteractionWidth() { throw new UnsupportedOperationException(); }
	public final void setInteractionHeight(float height) { throw new UnsupportedOperationException(); }
	public final float getInteractionHeight() { throw new UnsupportedOperationException(); }
	public final void setResponse(boolean response) { throw new UnsupportedOperationException(); }
	public final boolean shouldRespond() { throw new UnsupportedOperationException(); }
	private EntityDimensions getDimensions() { throw new UnsupportedOperationException(); }
	public EntityDimensions getDimensions(EntityPose pose) { throw new UnsupportedOperationException(); }
	protected Box calculateDefaultBoundingBox(Vec3d pos) { throw new UnsupportedOperationException(); }
	record Interaction(UUID player, long timestamp) {
		public static Codec<Interaction> CODEC;
	}
	public InteractionEntity() {}
}
