package net.minecraft.entity.passive;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.brain.Activity;
import net.minecraft.entity.ai.brain.Brain;
import net.minecraft.entity.ai.brain.MemoryModuleState;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.ai.brain.task.*;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class TadpoleBrain {
	private static float FLEE_SPEED;
	private static float STROLL_SPEED;
	private static float TEMPT_SPEED;
	protected static Brain<?> create(Brain<TadpoleEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addCoreActivities(Brain<TadpoleEntity> brain) { throw new UnsupportedOperationException(); }
	private static void addIdleActivities(Brain<TadpoleEntity> brain) { throw new UnsupportedOperationException(); }
	public static void updateActivities(TadpoleEntity tadpole) { throw new UnsupportedOperationException(); }
}
