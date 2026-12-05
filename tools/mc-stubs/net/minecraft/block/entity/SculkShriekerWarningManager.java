package net.minecraft.block.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class SculkShriekerWarningManager {
	public static Codec<SculkShriekerWarningManager> CODEC;
	public static int MAX_WARNING_LEVEL;
	private static double WARN_RANGE;
	private static int WARN_WARDEN_RANGE;
	private static int WARN_DECREASE_COOLDOWN;
	private static int WARN_INCREASE_COOLDOWN;
	private int ticksSinceLastWarning;
	private int warningLevel;
	private int cooldownTicks;
	public SculkShriekerWarningManager(int ticksSinceLastWarning, int warningLevel, int cooldownTicks) { throw new UnsupportedOperationException(); }
	public SculkShriekerWarningManager() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void reset() { throw new UnsupportedOperationException(); }
	public static OptionalInt warnNearbyPlayers(ServerWorld world, BlockPos pos, ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	private boolean isInCooldown() { throw new UnsupportedOperationException(); }
	private static boolean isWardenNearby(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private static List<ServerPlayerEntity> getPlayersInRange(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	private void increaseWarningLevel() { throw new UnsupportedOperationException(); }
	private void decreaseWarningLevel() { throw new UnsupportedOperationException(); }
	public void setWarningLevel(int warningLevel) { throw new UnsupportedOperationException(); }
	public int getWarningLevel() { throw new UnsupportedOperationException(); }
	private void copy(SculkShriekerWarningManager other) { throw new UnsupportedOperationException(); }
}
