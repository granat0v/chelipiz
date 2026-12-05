package net.minecraft.world.gen.structure;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public interface StructureType<S> {
	public static final StructureType<BuriedTreasureStructure> BURIED_TREASURE = null;
	public static final StructureType<DesertPyramidStructure> DESERT_PYRAMID = null;
	public static final StructureType<EndCityStructure> END_CITY = null;
	public static final StructureType<NetherFortressStructure> FORTRESS = null;
	public static final StructureType<IglooStructure> IGLOO = null;
	public static final StructureType<JigsawStructure> JIGSAW = null;
	public static final StructureType<JungleTempleStructure> JUNGLE_TEMPLE = null;
	public static final StructureType<MineshaftStructure> MINESHAFT = null;
	public static final StructureType<NetherFossilStructure> NETHER_FOSSIL = null;
	public static final StructureType<OceanMonumentStructure> OCEAN_MONUMENT = null;
	public static final StructureType<OceanRuinStructure> OCEAN_RUIN = null;
	public static final StructureType<RuinedPortalStructure> RUINED_PORTAL = null;
	public static final StructureType<ShipwreckStructure> SHIPWRECK = null;
	public static final StructureType<StrongholdStructure> STRONGHOLD = null;
	public static final StructureType<SwampHutStructure> SWAMP_HUT = null;
	public static final StructureType<WoodlandMansionStructure> WOODLAND_MANSION = null;
	MapCodec<S> codec();
	private static <S extends Structure>StructureType<S> register(String id, MapCodec<S> codec) { throw new UnsupportedOperationException(); }
}
