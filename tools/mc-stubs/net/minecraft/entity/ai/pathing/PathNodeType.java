package net.minecraft.entity.ai.pathing;

public enum PathNodeType {
	BLOCKED, OPEN, WALKABLE, WALKABLE_DOOR, TRAPDOOR, POWDER_SNOW, DANGER_POWDER_SNOW, FENCE, LAVA, WATER, WATER_BORDER, RAIL, UNPASSABLE_RAIL, DANGER_FIRE, DAMAGE_FIRE, DANGER_OTHER, DAMAGE_OTHER, DOOR_OPEN, DOOR_WOOD_CLOSED, DOOR_IRON_CLOSED, BREACH, LEAVES, STICKY_HONEY, COCOA, DAMAGE_CAUTIOUS, DANGER_TRAPDOOR;
	PathNodeType() {}
	private float defaultPenalty;
	PathNodeType(float defaultPenalty) { throw new UnsupportedOperationException(); }
	public float getDefaultPenalty() { throw new UnsupportedOperationException(); }
}
