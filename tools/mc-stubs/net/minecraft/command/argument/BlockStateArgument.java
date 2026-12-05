package net.minecraft.command.argument;

import com.mojang.logging.LogUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.pattern.CachedBlockPosition;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Property;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Set;
import java.util.function.Predicate;

public class BlockStateArgument implements Predicate<CachedBlockPosition> {
	private static Logger LOGGER;
	private BlockState state;
	private Set<Property<?>> properties;
	private NbtCompound data;
	public BlockStateArgument(BlockState state, Set<Property<?>> properties, NbtCompound data) { throw new UnsupportedOperationException(); }
	public BlockState getBlockState() { throw new UnsupportedOperationException(); }
	public Set<Property<?>> getProperties() { throw new UnsupportedOperationException(); }
	public boolean test(CachedBlockPosition cachedBlockPosition) { throw new UnsupportedOperationException(); }
	public boolean test(ServerWorld world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean setBlockState(ServerWorld world, BlockPos pos, int flags) { throw new UnsupportedOperationException(); }
	private BlockState copyPropertiesTo(BlockState state) { throw new UnsupportedOperationException(); }
	private static <T extends Comparable<T>>BlockState copyProperty(BlockState to, BlockState from, Property<T> property) { throw new UnsupportedOperationException(); }
	public BlockStateArgument() {}
}
