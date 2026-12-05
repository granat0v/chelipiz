package net.minecraft.world;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.EntityShapeContext;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.rule.GameRules;
import java.util.function.Predicate;

public class RaycastContext {
	private Vec3d start;
	private Vec3d end;
	private ShapeType shapeType;
	private FluidHandling fluid;
	private ShapeContext shapeContext;
	public RaycastContext(Vec3d start, Vec3d end, ShapeType shapeType, FluidHandling fluidHandling, ShapeContext shapeContext) { throw new UnsupportedOperationException(); }
	public RaycastContext(Vec3d start, Vec3d end, ShapeType shapeType, FluidHandling fluidHandling, Entity entity) { throw new UnsupportedOperationException(); }
	public Vec3d getStart() { throw new UnsupportedOperationException(); }
	public Vec3d getEnd() { throw new UnsupportedOperationException(); }
	public VoxelShape getBlockShape(BlockState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public VoxelShape getFluidShape(FluidState state, BlockView world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public enum FluidHandling {
		NONE, SOURCE_ONLY, ANY, WATER;
		FluidHandling() {}
		private Predicate<FluidState> predicate;
		FluidHandling(Predicate<FluidState> predicate) { throw new UnsupportedOperationException(); }
		public boolean handled(FluidState state) { throw new UnsupportedOperationException(); }
	}
	public interface ShapeProvider {
		VoxelShape get(BlockState state, BlockView world, BlockPos pos, ShapeContext context);
	}
	public enum ShapeType implements ShapeProvider {
		COLLIDER, OUTLINE, VISUAL, FALLDAMAGE_RESETTING;
		ShapeType() {}
		private ShapeProvider provider;
		ShapeType(ShapeProvider provider) { throw new UnsupportedOperationException(); }
		public VoxelShape get(BlockState blockState, BlockView blockView, BlockPos blockPos, ShapeContext shapeContext) { throw new UnsupportedOperationException(); }
	}
	public RaycastContext() {}
}
