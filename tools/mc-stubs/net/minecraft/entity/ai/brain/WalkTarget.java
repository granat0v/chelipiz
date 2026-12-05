package net.minecraft.entity.ai.brain;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class WalkTarget {
	private LookTarget lookTarget;
	private float speed;
	private int completionRange;
	public WalkTarget(BlockPos pos, float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public WalkTarget(Vec3d pos, float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public WalkTarget(Entity entity, float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public WalkTarget(LookTarget lookTarget, float speed, int completionRange) { throw new UnsupportedOperationException(); }
	public LookTarget getLookTarget() { throw new UnsupportedOperationException(); }
	public float getSpeed() { throw new UnsupportedOperationException(); }
	public int getCompletionRange() { throw new UnsupportedOperationException(); }
	public WalkTarget() {}
}
