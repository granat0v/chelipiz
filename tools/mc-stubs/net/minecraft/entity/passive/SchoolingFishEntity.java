package net.minecraft.entity.passive;

import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.FollowGroupLeaderGoal;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.stream.Stream;

public abstract class SchoolingFishEntity extends FishEntity {
	private SchoolingFishEntity leader;
	private int groupSize;
	public SchoolingFishEntity(EntityType<? extends SchoolingFishEntity> entityType, World world) { throw new UnsupportedOperationException(); }
	protected void initGoals() { throw new UnsupportedOperationException(); }
	public int getLimitPerChunk() { throw new UnsupportedOperationException(); }
	public int getMaxGroupSize() { throw new UnsupportedOperationException(); }
	protected boolean hasSelfControl() { throw new UnsupportedOperationException(); }
	public boolean hasLeader() { throw new UnsupportedOperationException(); }
	public SchoolingFishEntity joinGroupOf(SchoolingFishEntity groupLeader) { throw new UnsupportedOperationException(); }
	public void leaveGroup() { throw new UnsupportedOperationException(); }
	private void increaseGroupSize() { throw new UnsupportedOperationException(); }
	private void decreaseGroupSize() { throw new UnsupportedOperationException(); }
	public boolean canHaveMoreFishInGroup() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean hasOtherFishInGroup() { throw new UnsupportedOperationException(); }
	public boolean isCloseEnoughToLeader() { throw new UnsupportedOperationException(); }
	public void moveTowardLeader() { throw new UnsupportedOperationException(); }
	public void pullInOtherFish(Stream<? extends SchoolingFishEntity> fish) { throw new UnsupportedOperationException(); }
	public EntityData initialize(ServerWorldAccess world, LocalDifficulty difficulty, SpawnReason spawnReason, EntityData entityData) { throw new UnsupportedOperationException(); }
	public static class FishData implements EntityData {
		public SchoolingFishEntity leader;
		public FishData(SchoolingFishEntity leader) { throw new UnsupportedOperationException(); }
		public FishData() {}
	}
	public SchoolingFishEntity() {}
}
