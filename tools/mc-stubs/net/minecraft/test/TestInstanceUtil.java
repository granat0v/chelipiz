package net.minecraft.test;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.entity.TestInstanceBlockEntity;
import net.minecraft.command.argument.BlockStateArgument;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestTypes;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class TestInstanceUtil {
	public static int DEFAULT_TIMEOUT_TICKS;
	public static String TEST_STRUCTURES_DIRECTORY_NAME;
	public static Path testStructuresDirectoryName;
	public static BlockRotation getRotation(int steps) { throw new UnsupportedOperationException(); }
	public static int getRotationSteps(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public static TestInstanceBlockEntity createTestInstanceBlockEntity(Identifier testInstanceId, BlockPos pos, Vec3i size, BlockRotation rotation, ServerWorld world) { throw new UnsupportedOperationException(); }
	public static void clearArea(BlockBox area, ServerWorld world) { throw new UnsupportedOperationException(); }
	public static BlockPos getTestInstanceBlockBoxCornerPos(BlockPos pos, Vec3i size, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public static BlockBox getTestInstanceBlockBox(BlockPos pos, Vec3i relativePos, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public static Optional<BlockPos> findContainingTestInstanceBlock(BlockPos pos, int radius, ServerWorld world) { throw new UnsupportedOperationException(); }
	public static Optional<BlockPos> findNearestTestInstanceBlock(BlockPos pos, int radius, ServerWorld world) { throw new UnsupportedOperationException(); }
	public static Stream<BlockPos> findTestInstanceBlocks(BlockPos pos, int radius, ServerWorld world) { throw new UnsupportedOperationException(); }
	public static Stream<BlockPos> findTargetedTestInstanceBlock(BlockPos pos, Entity entity, ServerWorld world) { throw new UnsupportedOperationException(); }
	private static void resetBlock(int altitude, BlockPos pos, ServerWorld world) { throw new UnsupportedOperationException(); }
	private static boolean isInBounds(BlockPos testInstanceBlockPos, BlockPos pos, ServerWorld world) { throw new UnsupportedOperationException(); }
}
