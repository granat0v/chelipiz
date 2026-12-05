package net.minecraft.entity.boss.dragon;

import com.google.common.collect.ImmutableList;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.EndSpikeFeature;
import net.minecraft.world.gen.feature.EndSpikeFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import java.util.List;

public enum EnderDragonSpawnState {
	START, PREPARING_TO_SUMMON_PILLARS, SUMMONING_PILLARS, SUMMONING_DRAGON, END;
	private static int BEAM_TARGET_Y;
	private static int WORLD_EVENT_BEAM;
	private static int PREPARING_DURATION;
	private static int TICKS_PER_PILLAR;
	private static int PILLAR_CLEAR_RADIUS;
	private static float PILLAR_EXPLOSION_RADIUS;
	private static int PILLAR_GENERATE_Y;
	private static int DRAGON_SUMMON_DURATION;
	private static int DRAGON_BEAM_START_TICK;
	private static int DRAGON_EARLY_BEAM_END_TICK;
	private static float CRYSTAL_EXPLOSION_RADIUS;
	public void run(ServerWorld world, EnderDragonFight fight, List<EndCrystalEntity> crystals, int tick, BlockPos pos) { throw new UnsupportedOperationException(); }
}
