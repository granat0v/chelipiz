package net.minecraft.entity;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import net.minecraft.entity.decoration.LeashKnotEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityAttachS2CPacket;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.*;
import java.util.function.Predicate;

public interface Leashable {
	public static final String LEASH_NBT_KEY = null;
	public static final double DEFAULT_SNAPPING_DISTANCE = 0d;
	public static final double DEFAULT_ELASTIC_DISTANCE = 0d;
	public static final double MAX_LEASH_DISTANCE = 0d;
	public static final Vec3d ELASTICITY_MULTIPLIER = null;
	public static final float ELASTICITY_FACTOR = 0f;
	public static final double ELASTIC_START_DISTANCE = 0d;
	public static final double ELASTIC_FORCE = 0d;
	public static final List<Vec3d> HELD_ENTITY_ATTACHMENT_POINT = null;
	public static final List<Vec3d> LEASH_HOLDER_ATTACHMENT_POINT = null;
	public static final List<Vec3d> QUAD_LEASH_ATTACHMENT_POINTS = null;
	Leashable.LeashData getLeashData();
	void setLeashData(Leashable.LeashData leashData);
	default boolean isLeashed() { throw new UnsupportedOperationException(); }
	default boolean mightBeLeashed() { throw new UnsupportedOperationException(); }
	default boolean canBeLeashedTo(Entity entity) { throw new UnsupportedOperationException(); }
	default double getDistanceToCenter(Entity entity) { throw new UnsupportedOperationException(); }
	default boolean canBeLeashed() { throw new UnsupportedOperationException(); }
	default void setUnresolvedLeashHolderId(int unresolvedLeashHolderId) { throw new UnsupportedOperationException(); }
	default void readLeashData(ReadView view) { throw new UnsupportedOperationException(); }
	default void writeLeashData(WriteView view, Leashable.LeashData leashData) { throw new UnsupportedOperationException(); }
	private static <E extends Entity & Leashable>void resolveLeashData(E entity, Leashable.LeashData leashData) { throw new UnsupportedOperationException(); }
	default void detachLeash() { throw new UnsupportedOperationException(); }
	default void detachLeashWithoutDrop() { throw new UnsupportedOperationException(); }
	default void onLeashRemoved() { throw new UnsupportedOperationException(); }
	private static <E extends Entity & Leashable>void detachLeash(E entity, boolean sendPacket, boolean dropItem) { throw new UnsupportedOperationException(); }
	static <E extends Entity & Leashable>void tickLeash(ServerWorld world, E entity) { throw new UnsupportedOperationException(); }
	default void onLongLeashTick() { throw new UnsupportedOperationException(); }
	default double getLeashSnappingDistance() { throw new UnsupportedOperationException(); }
	default double getElasticLeashDistance() { throw new UnsupportedOperationException(); }
	static <E extends Entity & Leashable>float getSlipperiness(E entity) { throw new UnsupportedOperationException(); }
	default void beforeLeashTick(Entity leashHolder) { throw new UnsupportedOperationException(); }
	default void snapLongLeash() { throw new UnsupportedOperationException(); }
	default void onShortLeashTick(Entity entity) { throw new UnsupportedOperationException(); }
	default boolean applyElasticity(Entity leashHolder, Leashable.LeashData leashData) { throw new UnsupportedOperationException(); }
	private static Vec3d getLeashHolderMovement(Entity leashHolder) { throw new UnsupportedOperationException(); }
	private static <E extends Entity & Leashable>List<Leashable.Elasticity> calculateLeashElasticities(E heldEntity, Entity leashHolder, List<Vec3d> heldEntityAttachmentPoints, List<Vec3d> leashHolderAttachmentPoints) { throw new UnsupportedOperationException(); }
	private static Optional<Leashable.Elasticity> calculateLeashElasticity(Vec3d leashHolderAttachmentPos, Vec3d heldEntityAttachmentPos, double elasticDistance, Vec3d heldEntityMovement, Vec3d heldEntityAttachmentPoint) { throw new UnsupportedOperationException(); }
	default boolean canUseQuadLeashAttachmentPoint() { throw new UnsupportedOperationException(); }
	default Vec3d[] getQuadLeashOffsets() { throw new UnsupportedOperationException(); }
	static Vec3d[] createQuadLeashOffsets(Entity leashedEntity, double addedZOffset, double zOffset, double xOffset, double yOffset) { throw new UnsupportedOperationException(); }
	default Vec3d getLeashOffset(float tickProgress) { throw new UnsupportedOperationException(); }
	default Vec3d getLeashOffset() { throw new UnsupportedOperationException(); }
	default void attachLeash(Entity leashHolder, boolean sendPacket) { throw new UnsupportedOperationException(); }
	private static <E extends Entity & Leashable>void attachLeash(E entity, Entity leashHolder, boolean sendPacket) { throw new UnsupportedOperationException(); }
	default Entity getLeashHolder() { throw new UnsupportedOperationException(); }
	private static <E extends Entity & Leashable>Entity getLeashHolder(E entity) { throw new UnsupportedOperationException(); }
	static List<Leashable> collectLeashablesHeldBy(Entity leashHolder) { throw new UnsupportedOperationException(); }
	static List<Leashable> collectLeashablesAround(Entity entity, Predicate<Leashable> leashablePredicate) { throw new UnsupportedOperationException(); }
	static List<Leashable> collectLeashablesAround(World world, Vec3d pos, Predicate<Leashable> leashablePredicate) { throw new UnsupportedOperationException(); }
	public record Elasticity(Vec3d force, double torque) {
		static Leashable.Elasticity ZERO;
		static double calculateTorque(Vec3d attachmentPoint, Vec3d force) { throw new UnsupportedOperationException(); }
		static Leashable.Elasticity sumOf(List<Leashable.Elasticity> elasticities) { throw new UnsupportedOperationException(); }
		public Leashable.Elasticity multiply(double value) { throw new UnsupportedOperationException(); }
	}
	public static final class LeashData {
		public static Codec<Leashable.LeashData> CODEC;
		public int unresolvedLeashHolderId;
		public Entity leashHolder;
		public Either<UUID, BlockPos> unresolvedLeashData;
		public double momentum;
		public LeashData(Either<UUID, BlockPos> unresolvedLeashData) { throw new UnsupportedOperationException(); }
		public LeashData(Entity leashHolder) { throw new UnsupportedOperationException(); }
		public LeashData(int unresolvedLeashHolderId) { throw new UnsupportedOperationException(); }
		public void setLeashHolder(Entity leashHolder) { throw new UnsupportedOperationException(); }
		public LeashData() {}
	}
}
