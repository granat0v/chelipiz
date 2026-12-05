package net.minecraft.entity.ai.goal;

import net.minecraft.entity.passive.TameableShoulderEntity;
import net.minecraft.server.network.ServerPlayerEntity;

public class SitOnOwnerShoulderGoal extends Goal {
	private TameableShoulderEntity tameable;
	private boolean mounted;
	public SitOnOwnerShoulderGoal(TameableShoulderEntity tameable) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean canStop() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public SitOnOwnerShoulderGoal() {}
}
