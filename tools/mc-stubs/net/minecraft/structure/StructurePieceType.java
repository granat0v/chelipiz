package net.minecraft.structure;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import java.util.Locale;

public interface StructurePieceType {
	public static final StructurePieceType MINESHAFT_CORRIDOR = null;
	public static final StructurePieceType MINESHAFT_CROSSING = null;
	public static final StructurePieceType MINESHAFT_ROOM = null;
	public static final StructurePieceType MINESHAFT_STAIRS = null;
	public static final StructurePieceType NETHER_FORTRESS_BRIDGE_CROSSING = null;
	public static final StructurePieceType NETHER_FORTRESS_BRIDGE_END = null;
	public static final StructurePieceType NETHER_FORTRESS_BRIDGE = null;
	public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_STAIRS = null;
	public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_BALCONY = null;
	public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_EXIT = null;
	public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_CROSSING = null;
	public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_LEFT_TURN = null;
	public static final StructurePieceType NETHER_FORTRESS_SMALL_CORRIDOR = null;
	public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_RIGHT_TURN = null;
	public static final StructurePieceType NETHER_FORTRESS_CORRIDOR_NETHER_WARTS_ROOM = null;
	public static final StructurePieceType NETHER_FORTRESS_BRIDGE_PLATFORM = null;
	public static final StructurePieceType NETHER_FORTRESS_BRIDGE_SMALL_CROSSING = null;
	public static final StructurePieceType NETHER_FORTRESS_BRIDGE_STAIRS = null;
	public static final StructurePieceType NETHER_FORTRESS_START = null;
	public static final StructurePieceType STRONGHOLD_CHEST_CORRIDOR = null;
	public static final StructurePieceType STRONGHOLD_SMALL_CORRIDOR = null;
	public static final StructurePieceType STRONGHOLD_FIVE_WAY_CROSSING = null;
	public static final StructurePieceType STRONGHOLD_LEFT_TURN = null;
	public static final StructurePieceType STRONGHOLD_LIBRARY = null;
	public static final StructurePieceType STRONGHOLD_PORTAL_ROOM = null;
	public static final StructurePieceType STRONGHOLD_PRISON_HALL = null;
	public static final StructurePieceType STRONGHOLD_RIGHT_TURN = null;
	public static final StructurePieceType STRONGHOLD_SQUARE_ROOM = null;
	public static final StructurePieceType STRONGHOLD_SPIRAL_STAIRCASE = null;
	public static final StructurePieceType STRONGHOLD_START = null;
	public static final StructurePieceType STRONGHOLD_CORRIDOR = null;
	public static final StructurePieceType STRONGHOLD_STAIRS = null;
	public static final StructurePieceType JUNGLE_TEMPLE = null;
	public static final StructurePieceType OCEAN_TEMPLE = null;
	public static final StructurePieceType IGLOO = null;
	public static final StructurePieceType RUINED_PORTAL = null;
	public static final StructurePieceType SWAMP_HUT = null;
	public static final StructurePieceType DESERT_TEMPLE = null;
	public static final StructurePieceType OCEAN_MONUMENT_BASE = null;
	public static final StructurePieceType OCEAN_MONUMENT_CORE_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_X_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_X_Y_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_Y_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_Y_Z_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_DOUBLE_Z_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_ENTRY_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_PENTHOUSE = null;
	public static final StructurePieceType OCEAN_MONUMENT_SIMPLE_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_SIMPLE_TOP_ROOM = null;
	public static final StructurePieceType OCEAN_MONUMENT_WING_ROOM = null;
	public static final StructurePieceType END_CITY = null;
	public static final StructurePieceType WOODLAND_MANSION = null;
	public static final StructurePieceType BURIED_TREASURE = null;
	public static final StructurePieceType SHIPWRECK = null;
	public static final StructurePieceType NETHER_FOSSIL = null;
	public static final StructurePieceType JIGSAW = null;
	StructurePiece load(StructureContext context, NbtCompound nbt);
	private static StructurePieceType register(StructurePieceType type, String id) { throw new UnsupportedOperationException(); }
	private static StructurePieceType register(StructurePieceType.Simple type, String id) { throw new UnsupportedOperationException(); }
	private static StructurePieceType register(StructurePieceType.ManagerAware type, String id) { throw new UnsupportedOperationException(); }
	public interface ManagerAware extends StructurePieceType {
		StructurePiece load(StructureTemplateManager structureTemplateManager, NbtCompound nbt);
		default StructurePiece load(StructureContext structureContext, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
	}
	public interface Simple extends StructurePieceType {
		StructurePiece load(NbtCompound nbt);
		default StructurePiece load(StructureContext structureContext, NbtCompound nbtCompound) { throw new UnsupportedOperationException(); }
	}
}
