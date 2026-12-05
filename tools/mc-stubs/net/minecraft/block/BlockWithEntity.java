package net.minecraft.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;

public abstract class BlockWithEntity extends Block implements BlockEntityProvider {
	public BlockWithEntity(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected abstract MapCodec<? extends BlockWithEntity> getCodec();
	protected boolean onSyncedBlockEvent(BlockState state, World world, BlockPos pos, int type, int data) { throw new UnsupportedOperationException(); }
	protected NamedScreenHandlerFactory createScreenHandlerFactory(BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	protected static <E extends BlockEntity, A extends BlockEntity>BlockEntityTicker<A> validateTicker(BlockEntityType<A> givenType, BlockEntityType<E> expectedType, BlockEntityTicker<? super E> ticker) { throw new UnsupportedOperationException(); }
	public BlockWithEntity() {}
}
