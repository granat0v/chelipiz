package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;

public class SittingAttackingPhase extends AbstractSittingPhase {
	private static int DURATION;
	private int ticks;
	public SittingAttackingPhase(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	public void clientTick() { throw new UnsupportedOperationException(); }
	public void serverTick(ServerWorld world) { throw new UnsupportedOperationException(); }
	public void beginPhase() { throw new UnsupportedOperationException(); }
	public PhaseType<SittingAttackingPhase> getType() { throw new UnsupportedOperationException(); }
	public SittingAttackingPhase() {}
}
