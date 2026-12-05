package net.minecraft.entity.ai.goal;

import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.NoPenaltyTargeting;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.jspecify.annotations.Nullable;
import java.util.EnumSet;
import java.util.function.Function;

public class EscapeDangerGoal extends Goal {
	public static int RANGE_Y;
	protected PathAwareEntity mob;
	protected double speed;
	protected double targetX;
	protected double targetY;
	protected double targetZ;
	protected boolean active;
	private Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes;
	public EscapeDangerGoal(PathAwareEntity mob, double speed) { throw new UnsupportedOperationException(); }
	public EscapeDangerGoal(PathAwareEntity mob, double speed, TagKey<DamageType> dangerousDamageTypes) { throw new UnsupportedOperationException(); }
	public EscapeDangerGoal(PathAwareEntity mob, double speed, Function<PathAwareEntity, TagKey<DamageType>> entityToDangerousDamageTypes) { throw new UnsupportedOperationException(); }
	public boolean canStart() { throw new UnsupportedOperationException(); }
	protected boolean isInDanger() { throw new UnsupportedOperationException(); }
	protected boolean findTarget() { throw new UnsupportedOperationException(); }
	public boolean isActive() { throw new UnsupportedOperationException(); }
	public void start() { throw new UnsupportedOperationException(); }
	public void stop() { throw new UnsupportedOperationException(); }
	public boolean shouldContinue() { throw new UnsupportedOperationException(); }
	protected BlockPos locateClosestWater(BlockView world, Entity entity, int rangeX) { throw new UnsupportedOperationException(); }
	public EscapeDangerGoal() {}
}
