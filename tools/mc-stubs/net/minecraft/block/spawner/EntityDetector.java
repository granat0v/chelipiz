package net.minecraft.block.spawner;

import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.TypeFilter;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Predicate;

public interface EntityDetector {
	public static final EntityDetector SURVIVAL_PLAYERS = null;
	public static final EntityDetector NON_SPECTATOR_PLAYERS = null;
	public static final EntityDetector SHEEP = null;
	List<UUID> detect(ServerWorld world, EntityDetector.Selector selector, BlockPos center, double radius, boolean spawner);
	private static boolean hasLineOfSight(World world, Vec3d pos, Vec3d entityEyePos) { throw new UnsupportedOperationException(); }
	public interface Selector {
		public static final EntityDetector.Selector IN_WORLD = null;
		List<? extends PlayerEntity> getPlayers(ServerWorld world, Predicate<? super PlayerEntity> predicate);
		<T extends Entity>List<T> getEntities(ServerWorld world, TypeFilter<Entity, T> typeFilter, Box box, Predicate<? super T> predicate);
		static EntityDetector.Selector ofPlayer(PlayerEntity player) { throw new UnsupportedOperationException(); }
		static EntityDetector.Selector ofPlayers(List<PlayerEntity> players) { throw new UnsupportedOperationException(); }
	}
}
