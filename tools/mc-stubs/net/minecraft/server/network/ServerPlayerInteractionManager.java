package net.minecraft.server.network;

import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.OperatorBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Objects;

public class ServerPlayerInteractionManager {
	private static double REACH_DISTANCE_BONUS;
	private static Logger LOGGER;
	protected ServerWorld world;
	protected ServerPlayerEntity player;
	private GameMode gameMode;
	private GameMode previousGameMode;
	private boolean mining;
	private int startMiningTime;
	private BlockPos miningPos;
	private int tickCounter;
	private boolean failedToMine;
	private BlockPos failedMiningPos;
	private int failedStartMiningTime;
	private int blockBreakingProgress;
	public ServerPlayerInteractionManager(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public boolean changeGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	protected void setGameMode(GameMode gameMode, GameMode previousGameMode) { throw new UnsupportedOperationException(); }
	private boolean isHoveringOnGround() { throw new UnsupportedOperationException(); }
	public GameMode getGameMode() { throw new UnsupportedOperationException(); }
	public GameMode getPreviousGameMode() { throw new UnsupportedOperationException(); }
	public boolean isSurvivalLike() { throw new UnsupportedOperationException(); }
	public boolean isCreative() { throw new UnsupportedOperationException(); }
	public void update() { throw new UnsupportedOperationException(); }
	private float continueMining(BlockState state, BlockPos pos, int failedStartMiningTime) { throw new UnsupportedOperationException(); }
	private void onBlockBreakingAction(BlockPos pos, boolean success, int sequence, String reason) { throw new UnsupportedOperationException(); }
	public void processBlockBreakingAction(BlockPos pos, PlayerActionC2SPacket.Action action, Direction direction, int worldHeight, int sequence) { throw new UnsupportedOperationException(); }
	public void finishMining(BlockPos pos, int sequence, String reason) { throw new UnsupportedOperationException(); }
	public boolean tryBreakBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	public ActionResult interactItem(ServerPlayerEntity player, World world, ItemStack stack, Hand hand) { throw new UnsupportedOperationException(); }
	public ActionResult interactBlock(ServerPlayerEntity player, World world, ItemStack stack, Hand hand, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public void setWorld(ServerWorld world) { throw new UnsupportedOperationException(); }
	public ServerPlayerInteractionManager() {}
}
