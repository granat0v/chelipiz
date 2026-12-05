package net.minecraft.world.gen.feature;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.inventory.LootableInventory;
import net.minecraft.loot.LootTables;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.StructurePiece;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.util.FeatureContext;
import org.slf4j.Logger;
import java.util.function.Predicate;

public class DungeonFeature extends Feature<DefaultFeatureConfig> {
	private static Logger LOGGER;
	private static int MIN_ENTRANCES;
	private static int MAX_ENTRANCES;
	private static EntityType<?>[] MOB_SPAWNER_ENTITIES;
	private static BlockState CAVE_AIR;
	public DungeonFeature(Codec<DefaultFeatureConfig> codec) { throw new UnsupportedOperationException(); }
	public boolean generate(FeatureContext<DefaultFeatureConfig> context) { throw new UnsupportedOperationException(); }
	private EntityType<?> getMobSpawnerEntity(Random random) { throw new UnsupportedOperationException(); }
	public DungeonFeature() {}
}
