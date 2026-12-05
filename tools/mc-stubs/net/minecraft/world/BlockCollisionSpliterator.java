package net.minecraft.world;

import com.google.common.collect.AbstractIterator;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.Entity;
import net.minecraft.util.CuboidBlockIterator;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jspecify.annotations.Nullable;
import java.util.function.BiFunction;

public class BlockCollisionSpliterator<T> extends AbstractIterator<T> {
	private static double BOUNDARY_EPSILON;
	private Box box;
	private ShapeContext context;
	private CuboidBlockIterator blockIterator;
	private BlockPos.Mutable pos;
	private VoxelShape boxShape;
	private CollisionView world;
	private boolean forEntity;
	private BlockView chunk;
	private long chunkPos;
	private BiFunction<BlockPos.Mutable, VoxelShape, T> resultFunction;
	public BlockCollisionSpliterator(CollisionView world, Entity entity, Box box, boolean forEntity, BiFunction<BlockPos.Mutable, VoxelShape, T> resultFunction) { throw new UnsupportedOperationException(); }
	public BlockCollisionSpliterator(CollisionView world, ShapeContext context, Box box, boolean forEntity, BiFunction<BlockPos.Mutable, VoxelShape, T> resultFunction) { throw new UnsupportedOperationException(); }
	private BlockView getChunk(int x, int z) { throw new UnsupportedOperationException(); }
	protected T computeNext() { throw new UnsupportedOperationException(); }
	public BlockCollisionSpliterator() {}
}
