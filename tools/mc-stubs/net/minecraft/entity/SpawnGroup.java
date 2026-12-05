package net.minecraft.entity;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;

public enum SpawnGroup implements StringIdentifiable {
	MONSTER, CREATURE, AMBIENT, AXOLOTLS, UNDERGROUND_WATER_CREATURE, WATER_CREATURE, WATER_AMBIENT, MISC;
	SpawnGroup() {}
	public static Codec<SpawnGroup> CODEC;
	private static int DESPAWN_START_RANGE;
	private int capacity;
	private boolean peaceful;
	private boolean rare;
	private String name;
	private int immediateDespawnRange;
	SpawnGroup(String name, int spawnCap, boolean peaceful, boolean rare, int immediateDespawnRange) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public int getDespawnStartRange() { throw new UnsupportedOperationException(); }
	public boolean isPeaceful() { throw new UnsupportedOperationException(); }
	public int getImmediateDespawnRange() { throw new UnsupportedOperationException(); }
	public int getCapacity() { throw new UnsupportedOperationException(); }
	public boolean isRare() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
}
