package net.minecraft.world;

import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import java.util.function.Supplier;

public interface StructureWorldAccess extends ServerWorldAccess {
	long getSeed();
	default boolean isValidForSetBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	default void setCurrentlyGeneratingStructureName(Supplier<String> structureName) { throw new UnsupportedOperationException(); }
}
