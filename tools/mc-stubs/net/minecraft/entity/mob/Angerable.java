package net.minecraft.entity.mob;

import net.minecraft.entity.LazyEntityReference;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public interface Angerable {
	public static final String ANGER_END_TIME_KEY = null;
	public static final String ANGRY_AT_KEY = null;
	public static final long NO_ANGER_END_TIME = 0L;
	long getAngerEndTime();
	default void setAngerDuration(long durationInTicks) { throw new UnsupportedOperationException(); }
	void setAngerEndTime(long angerEndTime);
	LazyEntityReference<LivingEntity> getAngryAt();
	void setAngryAt(LazyEntityReference<LivingEntity> angryAt);
	void chooseRandomAngerTime();
	World getEntityWorld();
	default void writeAngerToData(WriteView view) { throw new UnsupportedOperationException(); }
	default void readAngerFromData(World world, ReadView view) { throw new UnsupportedOperationException(); }
	default void tickAngerLogic(ServerWorld world, boolean angerPersistent) { throw new UnsupportedOperationException(); }
	private static boolean canAngerAt(LivingEntity target) { throw new UnsupportedOperationException(); }
	default boolean shouldAngerAt(LivingEntity target, ServerWorld world) { throw new UnsupportedOperationException(); }
	default boolean isUniversallyAngry(ServerWorld world) { throw new UnsupportedOperationException(); }
	default boolean hasAngerTime() { throw new UnsupportedOperationException(); }
	default void forgive(ServerWorld world, PlayerEntity player) { throw new UnsupportedOperationException(); }
	default void universallyAnger() { throw new UnsupportedOperationException(); }
	default void stopAnger() { throw new UnsupportedOperationException(); }
	LivingEntity getAttacker();
	void setAttacker(LivingEntity attacker);
	void setTarget(LivingEntity target);
	boolean canTarget(LivingEntity target);
	LivingEntity getTarget();
}
