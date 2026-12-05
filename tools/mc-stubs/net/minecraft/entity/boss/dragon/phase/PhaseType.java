package net.minecraft.entity.boss.dragon.phase;

import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import java.lang.reflect.Constructor;
import java.util.Arrays;

public class PhaseType<T> {
	private static PhaseType<?>[] types;
	public static PhaseType<HoldingPatternPhase> HOLDING_PATTERN;
	public static PhaseType<StrafePlayerPhase> STRAFE_PLAYER;
	public static PhaseType<LandingApproachPhase> LANDING_APPROACH;
	public static PhaseType<LandingPhase> LANDING;
	public static PhaseType<TakeoffPhase> TAKEOFF;
	public static PhaseType<SittingFlamingPhase> SITTING_FLAMING;
	public static PhaseType<SittingScanningPhase> SITTING_SCANNING;
	public static PhaseType<SittingAttackingPhase> SITTING_ATTACKING;
	public static PhaseType<ChargingPlayerPhase> CHARGING_PLAYER;
	public static PhaseType<DyingPhase> DYING;
	public static PhaseType<HoverPhase> HOVER;
	private Class<? extends Phase> phaseClass;
	private int id;
	private String name;
	public PhaseType(int id, Class<? extends Phase> phaseClass, String name) { throw new UnsupportedOperationException(); }
	public Phase create(EnderDragonEntity dragon) { throw new UnsupportedOperationException(); }
	protected Constructor<? extends Phase> getConstructor() throws NoSuchMethodException { throw new UnsupportedOperationException(); }
	public int getTypeId() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public static PhaseType<?> getFromId(int id) { throw new UnsupportedOperationException(); }
	public static int count() { throw new UnsupportedOperationException(); }
	private static <T extends Phase>PhaseType<T> register(Class<T> phaseClass, String name) { throw new UnsupportedOperationException(); }
	public PhaseType() {}
}
