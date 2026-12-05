package net.minecraft.entity;

import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class SaddledComponent {
	private static int MIN_BOOST_TIME;
	private static int MAX_BOOST_TIME;
	private static int BOOST_TIME_RANDOM_RANGE;
	private DataTracker dataTracker;
	private TrackedData<Integer> boostTime;
	private boolean boosted;
	private int boostedTime;
	public SaddledComponent(DataTracker dataTracker, TrackedData<Integer> boostTime) { throw new UnsupportedOperationException(); }
	public void boost() { throw new UnsupportedOperationException(); }
	public boolean boost(Random random) { throw new UnsupportedOperationException(); }
	public void tickBoost() { throw new UnsupportedOperationException(); }
	public float getMovementSpeedMultiplier() { throw new UnsupportedOperationException(); }
	private int getBoostTime() { throw new UnsupportedOperationException(); }
	public SaddledComponent() {}
}
