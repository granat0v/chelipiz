package net.minecraft.screen;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public interface ScreenHandlerContext {
	public static final ScreenHandlerContext EMPTY = null;
	static ScreenHandlerContext create(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	<T>Optional<T> get(BiFunction<World, BlockPos, T> getter);
	default <T>T get(BiFunction<World, BlockPos, T> getter, T defaultValue) { throw new UnsupportedOperationException(); }
	default void run(BiConsumer<World, BlockPos> function) { throw new UnsupportedOperationException(); }
}
