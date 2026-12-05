package net.minecraft.entity.ai.goal;

import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.sound.SoundEvent;

public class AmbientStandGoal extends Goal {
	private static int STAND_CHANCE;
	private static int COOLDOWN_THRESHOLD;
	private AbstractHorseEntity entity;
	private int cooldown;
	public AmbientStandGoal(AbstractHorseEntity entity) { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	private void playAmbientStandSound() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	private void resetCooldown(AbstractHorseEntity horse) { throw new UnsupportedOperationException(); }
	public boolean shouldRunEveryTick() { throw new UnsupportedOperationException(); }
	public AmbientStandGoal() {}
}
