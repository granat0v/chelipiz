package net.minecraft.block;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import net.minecraft.entity.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.*;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.NetherPortal;
import net.minecraft.world.rule.GameRules;
import net.minecraft.world.tick.ScheduledTickView;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Map;
import java.util.Optional;

public class NetherPortalBlock extends Block implements Portal {
	private static Logger LOGGER;
	public static MapCodec<NetherPortalBlock> CODEC;
	public static EnumProperty<Direction.Axis> AXIS;
	private static Map<Direction.Axis, VoxelShape> SHAPES_BY_AXIS;
	public MapCodec<NetherPortalBlock> getCodec() { throw new UnsupportedOperationException(); }
	public NetherPortalBlock(AbstractBlock.Settings settings) { throw new UnsupportedOperationException(); }
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) { throw new UnsupportedOperationException(); }
	protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected BlockState getStateForNeighborUpdate(BlockState state, WorldView world, ScheduledTickView tickView, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, Random random) { throw new UnsupportedOperationException(); }
	protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity, EntityCollisionHandler handler, boolean bl) { throw new UnsupportedOperationException(); }
	public int getPortalDelay(ServerWorld world, Entity entity) { throw new UnsupportedOperationException(); }
	public TeleportTarget createTeleportTarget(ServerWorld world, Entity entity, BlockPos pos) { throw new UnsupportedOperationException(); }
	private TeleportTarget getOrCreateExitPortalTarget(ServerWorld world, Entity entity, BlockPos pos, BlockPos scaledPos, boolean inNether, WorldBorder worldBorder) { throw new UnsupportedOperationException(); }
	private static TeleportTarget getExitPortalTarget(Entity entity, BlockPos pos, BlockLocating.Rectangle exitPortalRectangle, ServerWorld world, TeleportTarget.PostDimensionTransition postDimensionTransition) { throw new UnsupportedOperationException(); }
	private static TeleportTarget getExitPortalTarget(ServerWorld world, BlockLocating.Rectangle exitPortalRectangle, Direction.Axis axis, Vec3d positionInPortal, Entity entity, TeleportTarget.PostDimensionTransition postDimensionTransition) { throw new UnsupportedOperationException(); }
	public Portal.Effect getPortalEffect() { throw new UnsupportedOperationException(); }
	public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
	protected ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state, boolean includeData) { throw new UnsupportedOperationException(); }
	protected BlockState rotate(BlockState state, BlockRotation rotation) { throw new UnsupportedOperationException(); }
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) { throw new UnsupportedOperationException(); }
	public NetherPortalBlock() {}
}
