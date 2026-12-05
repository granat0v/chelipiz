package net.minecraft.entity.ai.goal;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;

public class EscapeSunlightGoal extends Goal {
	private static int SHADE_SEARCH_ATTEMPTS;
	private static int SHADE_HORIZONTAL_RANGE;
	private static int SHADE_VERTICAL_RANGE;
	protected PathAwareEntity mob;
	private double targetX;
	private double targetY;
	private double targetZ;
	private double speed;
	private World world;
	public EscapeSunlightGoal(PathAwareEntity mob, double speed) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	protected boolean targetShadedPos() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	protected Vec3d locateShadedPos() { throw new UnsupportedOperationException(); }
	public EscapeSunlightGoal() {}
}
