package net.minecraft.entity;

public enum SpawnReason {
	NATURAL, CHUNK_GENERATION, SPAWNER, STRUCTURE, BREEDING, MOB_SUMMONED, JOCKEY, EVENT, CONVERSION, REINFORCEMENT, TRIGGERED, BUCKET, SPAWN_ITEM_USE, COMMAND, DISPENSER, PATROL, TRIAL_SPAWNER, LOAD, DIMENSION_TRAVEL;
	public static boolean isAnySpawner(SpawnReason reason) { throw new UnsupportedOperationException(); }
	public static boolean isTrialSpawner(SpawnReason reason) { throw new UnsupportedOperationException(); }
}
