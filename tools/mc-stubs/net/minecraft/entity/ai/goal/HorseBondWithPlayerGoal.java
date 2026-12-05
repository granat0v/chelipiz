package net.minecraft.entity.ai.goal;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import java.util.EnumSet;

public class HorseBondWithPlayerGoal extends Goal {
	private static int TAMING_CHECK_INTERVAL;
	private static int TEMPER_INCREASE;
	private static byte ANGRY_STATUS;
	private AbstractHorseEntity horse;
	private double speed;
	private double targetX;
	private double targetY;
	private double targetZ;
	public HorseBondWithPlayerGoal(AbstractHorseEntity horse, double speed) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public HorseBondWithPlayerGoal() {}
}
