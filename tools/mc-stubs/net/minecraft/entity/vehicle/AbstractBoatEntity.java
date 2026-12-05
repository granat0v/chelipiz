package net.minecraft.entity.vehicle;

import com.google.common.collect.Lists;
import net.minecraft.block.BlockState;
import net.minecraft.block.LilyPadBlock;
import net.minecraft.entity.*;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.BoatPaddleStateC2SPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockLocating;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.function.Supplier;

public abstract class AbstractBoatEntity extends VehicleEntity implements Leashable {
	private static TrackedData<Boolean> LEFT_PADDLE_MOVING;
	private static TrackedData<Boolean> RIGHT_PADDLE_MOVING;
	private static TrackedData<Integer> BUBBLE_WOBBLE_TICKS;
	public static int LEFT_PADDLE_INDEX;
	public static int RIGHT_PADDLE_INDEX;
	private static int BUBBLE_WOBBLE_TICKS_MAX;
	private static int UNDERWATER_TICKS_MAX;
	private static float NEXT_PADDLE_PHASE;
	public static double EMIT_SOUND_EVENT_PADDLE_ROTATION;
	private static float PASSENGER_FRONT_OFFSET;
	private static float PASSENGER_BACK_OFFSET;
	private static float ANIMAL_PASSENGER_EXTRA_OFFSET;
	private static float DAMAGE_WOBBLE_ANIMATE_MULTIPLIER;
	private static int DAMAGE_WOBBLE_ANIMATE_TICKS;
	private static float PADDLE_TURN_SPEED;
	private static float PADDLE_FORWARD_SPEED;
	private static float PADDLE_BACK_SPEED;
	private static double GRAVITY_IN_WATER;
	private static double GRAVITY_UNDER_FLOWING_WATER;
	private static double BUOYANCY_UNDER_WATER;
	private static float DRAG_IN_WATER;
	private static float DRAG_UNDER_WATER;
	private static float DRAG_IN_AIR;
	private static float DRAG_BASE;
	private static double BUOYANCY_SCALE;
	private static double BUOYANCY_DAMPING;
	private static double BUBBLE_COLUMN_DRAG_VELOCITY;
	private static double BUBBLE_COLUMN_LAUNCH_VELOCITY_PLAYER;
	private static double BUBBLE_COLUMN_LAUNCH_VELOCITY_NO_PLAYER;
	private static float BUBBLE_WOBBLE_STRENGTH_INCREASE;
	private static float BUBBLE_WOBBLE_STRENGTH_DECREASE;
	private static float BUBBLE_WOBBLE_AMPLITUDE;
	private static double BUBBLE_WOBBLE_FREQUENCY;
	private static float PASSENGER_YAW_CLAMP;
	private static int ANIMAL_PASSENGER_YAW_EVEN;
	private static int ANIMAL_PASSENGER_YAW_ODD;
	private static double LEASH_HEIGHT_FACTOR;
	private static double LEASH_WIDTH_FACTOR;
	private static double QUAD_LEASH_HEIGHT;
	private static double QUAD_LEASH_WIDTH;
	private static double ENTITY_PUSH_EXPAND_H;
	private static double ENTITY_PUSH_EXPAND_V;
	private static float SPLASH_SOUND_VOLUME;
	private static float SPLASH_SOUND_PITCH_BASE;
	private static float SPLASH_SOUND_PITCH_RANGE;
	private static double SPLASH_PARTICLE_Y_OFFSET;
	private static int SPLASH_SOUND_CHANCE;
	private float[] paddlePhases;
	private float ticksUnderwater;
	private float yawVelocity;
	private PositionInterpolator interpolator;
	private boolean pressingLeft;
	private boolean pressingRight;
	private boolean pressingForward;
	private boolean pressingBack;
	private double waterLevel;
	private float nearbySlipperiness;
	private Location location;
	private Location lastLocation;
	private double fallVelocity;
	private boolean onBubbleColumnSurface;
	private boolean bubbleColumnIsDrag;
	private float bubbleWobbleStrength;
	private float bubbleWobble;
	private float lastBubbleWobble;
	private Leashable.LeashData leashData;
	private Supplier<Item> itemSupplier;
	public AbstractBoatEntity(EntityType<? extends AbstractBoatEntity> type, World world, Supplier<Item> itemSupplier) { throw new UnsupportedOperationException(); }
	public void initPosition(double x, double y, double z) { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	protected void initDataTracker(DataTracker.Builder builder) { throw new UnsupportedOperationException(); }
	public boolean collidesWith(Entity other) { throw new UnsupportedOperationException(); }
	public static boolean canCollide(Entity entity, Entity other) { throw new UnsupportedOperationException(); }
	public boolean isCollidable(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean isPushable() { throw new UnsupportedOperationException(); }
	public Vec3d positionInPortal(Direction.Axis portalAxis, BlockLocating.Rectangle portalRect) { throw new UnsupportedOperationException(); }
	protected abstract double getPassengerAttachmentY(EntityDimensions dimensions);
	protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) { throw new UnsupportedOperationException(); }
	public void onBubbleColumnSurfaceCollision(boolean drag, BlockPos pos) { throw new UnsupportedOperationException(); }
	public void pushAwayFrom(Entity entity) { throw new UnsupportedOperationException(); }
	public void animateDamage(float yaw) { throw new UnsupportedOperationException(); }
	public boolean canHit() { throw new UnsupportedOperationException(); }
	public PositionInterpolator getInterpolator() { throw new UnsupportedOperationException(); }
	public Direction getMovementDirection() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void tickPaddleSounds() { throw new UnsupportedOperationException(); }
	private void pushNearbyEntities() { throw new UnsupportedOperationException(); }
	private void handleBubbleColumn() { throw new UnsupportedOperationException(); }
	protected SoundEvent getPaddleSound() { throw new UnsupportedOperationException(); }
	public void setPaddlesMoving(boolean left, boolean right) { throw new UnsupportedOperationException(); }
	public float lerpPaddlePhase(int paddle, float tickProgress) { throw new UnsupportedOperationException(); }
	public Leashable.LeashData getLeashData() { throw new UnsupportedOperationException(); }
	public void setLeashData(Leashable.LeashData leashData) { throw new UnsupportedOperationException(); }
	public Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	public boolean canUseQuadLeashAttachmentPoint() { throw new UnsupportedOperationException(); }
	public Vec3d[] getQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	private Location checkLocation() { throw new UnsupportedOperationException(); }
	public float getWaterHeightBelow() { throw new UnsupportedOperationException(); }
	public float getNearbySlipperiness() { throw new UnsupportedOperationException(); }
	private boolean checkBoatInWater() { throw new UnsupportedOperationException(); }
	private Location getUnderWaterLocation() { throw new UnsupportedOperationException(); }
	protected double getGravity() { throw new UnsupportedOperationException(); }
	private void updateVelocity() { throw new UnsupportedOperationException(); }
	private void updatePaddles() { throw new UnsupportedOperationException(); }
	protected float getPassengerHorizontalOffset() { throw new UnsupportedOperationException(); }
	public boolean isSmallerThanBoat(Entity entity) { throw new UnsupportedOperationException(); }
	protected void updatePassengerPosition(Entity passenger, Entity.PositionUpdater positionUpdater) { throw new UnsupportedOperationException(); }
	public Vec3d updatePassengerForDismount(LivingEntity passenger) { throw new UnsupportedOperationException(); }
	protected void clampPassengerYaw(Entity passenger) { throw new UnsupportedOperationException(); }
	public void onPassengerLookAround(Entity passenger) { throw new UnsupportedOperationException(); }
	protected void writeCustomData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readCustomData(ReadView view) { throw new UnsupportedOperationException(); }
	public ActionResult interact(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public void remove(Entity.RemovalReason reason) { throw new UnsupportedOperationException(); }
	protected void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) { throw new UnsupportedOperationException(); }
	public boolean isPaddleMoving(int paddle) { throw new UnsupportedOperationException(); }
	private void setBubbleWobbleTicks(int ticks) { throw new UnsupportedOperationException(); }
	private int getBubbleWobbleTicks() { throw new UnsupportedOperationException(); }
	public float lerpBubbleWobble(float tickProgress) { throw new UnsupportedOperationException(); }
	protected boolean canAddPassenger(Entity passenger) { throw new UnsupportedOperationException(); }
	protected int getMaxPassengers() { throw new UnsupportedOperationException(); }
	public LivingEntity getControllingPassenger() { throw new UnsupportedOperationException(); }
	public void setInputs(boolean pressingLeft, boolean pressingRight, boolean pressingForward, boolean pressingBack) { throw new UnsupportedOperationException(); }
	public boolean isSubmergedInWater() { throw new UnsupportedOperationException(); }
	protected final Item asItem() { throw new UnsupportedOperationException(); }
	public final ItemStack getPickBlockStack() { throw new UnsupportedOperationException(); }
	public enum Location {
		IN_WATER, UNDER_WATER, UNDER_FLOWING_WATER, ON_LAND, IN_AIR;
	}
	public AbstractBoatEntity() {}
}
