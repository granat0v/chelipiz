package net.minecraft.world;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.Vec3d;
import java.util.function.Predicate;

public class BlockStateRaycastContext {
	private Vec3d start;
	private Vec3d end;
	private Predicate<BlockState> statePredicate;
	public BlockStateRaycastContext(Vec3d start, Vec3d end, Predicate<BlockState> statePredicate) { throw new UnsupportedOperationException(); }
	public Vec3d getStart() { throw new UnsupportedOperationException(); }
	public Vec3d getEnd() { throw new UnsupportedOperationException(); }
	public Predicate<BlockState> getStatePredicate() { throw new UnsupportedOperationException(); }
	public BlockStateRaycastContext() {}
}
