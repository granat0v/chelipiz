package net.minecraft.world;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Optional;

public interface RegistryWorldView extends EntityView, WorldView, ModifiableTestableWorld {
	default <T extends BlockEntity>Optional<T> getBlockEntity(BlockPos pos, BlockEntityType<T> type) { throw new UnsupportedOperationException(); }
	default List<VoxelShape> getEntityCollisions(Entity entity, Box box) { throw new UnsupportedOperationException(); }
	default boolean doesNotIntersectEntities(Entity except, VoxelShape shape) { throw new UnsupportedOperationException(); }
	default BlockPos getTopPosition(Heightmap.Type heightmap, BlockPos pos) { throw new UnsupportedOperationException(); }
}
