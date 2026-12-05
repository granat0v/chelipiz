package net.minecraft.entity.mob;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.InfestedBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class SilverfishEntity extends HostileEntity {
	private SilverfishEntity.CallForHelpGoal callForHelpGoal;
	public SilverfishEntity(EntityType<? extends SilverfishEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public static DefaultAttributeContainer.Builder createSilverfishAttributes() { throw new UnsupportedOperationException(); }
	protected Entity.MoveEffect getMoveEffect() { throw new UnsupportedOperationException(); }
	protected SoundEvent getAmbientSound() { throw new UnsupportedOperationException(); }
	protected SoundEvent getHurtSound(DamageSource source) { throw new UnsupportedOperationException(); }
	protected SoundEvent getDeathSound() { throw new UnsupportedOperationException(); }
	protected void playStepSound(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public boolean damage(ServerWorld world, DamageSource source, float amount) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public void setBodyYaw(float bodyYaw) { throw new UnsupportedOperationException(); }
	public float getPathfindingFavor(BlockPos pos, WorldView world) { throw new UnsupportedOperationException(); }
	public static boolean canSpawn(EntityType<SilverfishEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	static class CallForHelpGoal extends Goal {
		private SilverfishEntity silverfish;
		private int delay;
		public CallForHelpGoal(SilverfishEntity silverfish) { throw new UnsupportedOperationException(); }
		private static int CALL_DELAY_TICKS;
		private static int SEARCH_RADIUS_Y;
		private static int SEARCH_RADIUS_XZ;
		private static int BLOCK_UPDATE_FLAGS;
		public void onHurt() { throw new UnsupportedOperationException(); }
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public void tick() { throw new UnsupportedOperationException(); }
		public CallForHelpGoal() {}
	}
	static class WanderAndInfestGoal extends WanderAroundGoal {
		private Direction direction;
		private boolean canInfest;
		public WanderAndInfestGoal(SilverfishEntity silverfish) { throw new UnsupportedOperationException(); }
		private static int INFEST_CHANCE_TICKS;
		private static int BLOCK_UPDATE_FLAGS;
		public boolean canStart() { throw new UnsupportedOperationException(); }
		public boolean shouldContinue() { throw new UnsupportedOperationException(); }
		public void start() { throw new UnsupportedOperationException(); }
		public WanderAndInfestGoal() {}
	}
	public SilverfishEntity() {}
}
