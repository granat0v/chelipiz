package net.minecraft.entity.ai.goal;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.FluidTags;
import java.util.EnumSet;

public class SwimGoal extends Goal {
	private static float JUMP_CHANCE;
	private MobEntity mob;
	public SwimGoal(MobEntity mob) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public SwimGoal() {}
}
