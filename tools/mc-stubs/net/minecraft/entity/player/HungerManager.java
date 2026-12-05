package net.minecraft.entity.player;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.Difficulty;
import net.minecraft.world.rule.GameRules;

public class HungerManager {
	private static float MAX_EXHAUSTION;
	private static float SATURATION_DRAIN_PER_EXHAUSTION;
	private static float FOOD_DRAIN_PER_EXHAUSTION;
	private static float FAST_HEAL_AMOUNT;
	private static float STARVE_DAMAGE;
	private static float STARVE_SAFE_HEALTH_HARD;
	private static float STARVE_SAFE_HEALTH_NORMAL;
	private int foodLevel;
	private float saturationLevel;
	private float exhaustion;
	private int foodTickTimer;
	private void addInternal(int nutrition, float saturation) { throw new UnsupportedOperationException(); }
	public void add(int food, float saturationModifier) { throw new UnsupportedOperationException(); }
	public void eat(FoodComponent foodComponent) { throw new UnsupportedOperationException(); }
	public void update(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	public int getFoodLevel() { throw new UnsupportedOperationException(); }
	public boolean canSprint() { throw new UnsupportedOperationException(); }
	public boolean isNotFull() { throw new UnsupportedOperationException(); }
	public void addExhaustion(float amount) { throw new UnsupportedOperationException(); }
	public float getSaturationLevel() { throw new UnsupportedOperationException(); }
	public void setFoodLevel(int foodLevel) { throw new UnsupportedOperationException(); }
	public void setSaturationLevel(float saturationLevel) { throw new UnsupportedOperationException(); }
}
