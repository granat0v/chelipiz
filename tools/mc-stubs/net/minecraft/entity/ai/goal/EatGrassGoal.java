package net.minecraft.entity.ai.goal;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.rule.GameRules;
import java.util.EnumSet;
import java.util.function.Predicate;

public class EatGrassGoal extends Goal {
	private static int MAX_TIMER;
	private static int EAT_TICK;
	private static byte EAT_STATUS;
	private static int GRASS_BREAK_EVENT;
	private static int DOOR_BREAK_EVENT;
	private static Predicate<BlockState> EDIBLE_PREDICATE;
	private MobEntity mob;
	private World world;
	private int timer;
	public EatGrassGoal(MobEntity mob) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public int getTimer() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public EatGrassGoal() {}
}
