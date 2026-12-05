package net.minecraft.block;

import net.minecraft.entity.Entity;
import net.minecraft.loot.LootTables;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import java.util.function.ToIntFunction;

public interface CaveVines {
	public static final VoxelShape SHAPE = null;
	public static final BooleanProperty BERRIES = null;
	static ActionResult pickBerries(Entity picker, BlockState state, World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	static boolean hasBerries(BlockState state) { throw new UnsupportedOperationException(); }
	static ToIntFunction<BlockState> getLuminanceSupplier(int luminance) { throw new UnsupportedOperationException(); }
}
