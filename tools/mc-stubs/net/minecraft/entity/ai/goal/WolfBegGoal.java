package net.minecraft.entity.ai.goal;

import net.minecraft.entity.ai.TargetPredicate;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class WolfBegGoal extends Goal {
	private static int BEG_TIME_BASE;
	private static int BEG_TIME_JITTER;
	private static float LOOK_ANGLE;
	private WolfEntity wolf;
	private PlayerEntity begFrom;
	private ServerWorld world;
	private float begDistance;
	private int timer;
	private TargetPredicate validPlayerPredicate;
	public WolfBegGoal(WolfEntity wolf, float begDistance) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean isAttractive(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public WolfBegGoal() {}
}
