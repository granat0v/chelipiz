package net.minecraft.entity.ai.pathing;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public class SpiderNavigation extends MobNavigation {
	private BlockPos targetPos;
	public SpiderNavigation(MobEntity mobEntity, World world) { throw new UnsupportedOperationException(); }
	public Path findPathTo(BlockPos target, int distance) { throw new UnsupportedOperationException(); }
	public Path findPathTo(Entity entity, int distance) { throw new UnsupportedOperationException(); }
	public boolean startMovingTo(Entity entity, double speed) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public SpiderNavigation() {}
}
