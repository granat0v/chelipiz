package net.minecraft.world;

import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.Unmodifiable;

public class LocalDifficulty {
	private static float TIME_OFFSET_TICKS;
	private static float MAX_TIME_DIFFICULTY_TICKS;
	private static float MAX_INHABITED_TIME_TICKS;
	private static float HARD_DIFFICULTY_LOWER_BOUND;
	private static float HARD_DIFFICULTY_UPPER_BOUND;
	private Difficulty globalDifficulty;
	private float localDifficulty;
	public LocalDifficulty(Difficulty difficulty, long timeOfDay, long inhabitedTime, float moonSize) { throw new UnsupportedOperationException(); }
	public Difficulty getGlobalDifficulty() { throw new UnsupportedOperationException(); }
	public float getLocalDifficulty() { throw new UnsupportedOperationException(); }
	public boolean isAtLeastHard() { throw new UnsupportedOperationException(); }
	public boolean isHarderThan(float difficulty) { throw new UnsupportedOperationException(); }
	public float getClampedLocalDifficulty() { throw new UnsupportedOperationException(); }
	private static float calculateLocalDifficulty(Difficulty difficulty, long timeOfDay, long inhabitedTime, float moonSize) { throw new UnsupportedOperationException(); }
	public LocalDifficulty() {}
}
