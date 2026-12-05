package net.minecraft.client.network;

import com.google.common.collect.Lists;
import com.google.common.primitives.Shorts;
import com.google.common.primitives.SignedBytes;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.SharedConstants;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.OperatorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.recipebook.ClientRecipeBook;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.type.PiercingWeaponComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.RideableInventory;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.*;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.screen.sync.ItemStackHash;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.stat.StatHandler;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import org.apache.commons.lang3.mutable.MutableObject;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.List;
import java.util.Objects;

public class ClientPlayerInteractionManager {
	private static Logger LOGGER;
	private static int CREATIVE_BREAK_COOLDOWN;
	private static float BREAK_PROGRESS_COMPLETE;
	private static float BREAK_PROGRESS_SCALE;
	private static float SOUND_COOLDOWN_INTERVAL;
	private MinecraftClient client;
	private ClientPlayNetworkHandler networkHandler;
	private BlockPos currentBreakingPos;
	private ItemStack selectedStack;
	private float currentBreakingProgress;
	private float blockBreakingSoundCooldown;
	private int blockBreakingCooldown;
	private boolean breakingBlock;
	private GameMode gameMode;
	private GameMode previousGameMode;
	private int lastSelectedSlot;
	public ClientPlayerInteractionManager(MinecraftClient client, ClientPlayNetworkHandler networkHandler) { throw new UnsupportedOperationException(); }
	public void copyAbilities(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void setGameModes(GameMode gameMode, GameMode previousGameMode) { throw new UnsupportedOperationException(); }
	public void setGameMode(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public boolean hasStatusBars() { throw new UnsupportedOperationException(); }
	public boolean breakBlock(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean attackBlock(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public void cancelBlockBreaking() { throw new UnsupportedOperationException(); }
	public boolean updateBlockBreakingProgress(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	public final void sendSequencedPacket(ClientWorld world, SequencedPacketCreator packetCreator) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public final void syncSelectedSlot() { throw new UnsupportedOperationException(); }
	public ActionResult interactBlock(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public ActionResult interactItem(PlayerEntity player, Hand hand) { throw new UnsupportedOperationException(); }
	public ClientPlayerEntity createPlayer(ClientWorld world, StatHandler statHandler, ClientRecipeBook recipeBook) { throw new UnsupportedOperationException(); }
	public ClientPlayerEntity createPlayer(ClientWorld world, StatHandler statHandler, ClientRecipeBook recipeBook, PlayerInput lastPlayerInput, boolean lastSprinting) { throw new UnsupportedOperationException(); }
	public void attackEntity(PlayerEntity player, Entity target) { throw new UnsupportedOperationException(); }
	public ActionResult interactEntity(PlayerEntity player, Entity entity, Hand hand) { throw new UnsupportedOperationException(); }
	public ActionResult interactEntityAtLocation(PlayerEntity player, Entity entity, EntityHitResult hitResult, Hand hand) { throw new UnsupportedOperationException(); }
	public void clickSlot(int syncId, int slotId, int button, SlotActionType actionType, PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void clickRecipe(int syncId, NetworkRecipeId recipeId, boolean craftAll) { throw new UnsupportedOperationException(); }
	public void clickButton(int syncId, int buttonId) { throw new UnsupportedOperationException(); }
	public void clickCreativeStack(ItemStack stack, int slotId) { throw new UnsupportedOperationException(); }
	public void dropCreativeStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void stopUsingItem(PlayerEntity player) { throw new UnsupportedOperationException(); }
	public void attackWithPiercingWeapon(PiercingWeaponComponent piercingWeaponComponent) { throw new UnsupportedOperationException(); }
	public boolean hasExperienceBar() { throw new UnsupportedOperationException(); }
	public boolean hasLimitedAttackSpeed() { throw new UnsupportedOperationException(); }
	public boolean hasRidingInventory() { throw new UnsupportedOperationException(); }
	public boolean isFlyingLocked() { throw new UnsupportedOperationException(); }
	public GameMode getPreviousGameMode() { throw new UnsupportedOperationException(); }
	public GameMode getCurrentGameMode() { throw new UnsupportedOperationException(); }
	public boolean isBreakingBlock() { throw new UnsupportedOperationException(); }
	public int getBlockBreakingProgress() { throw new UnsupportedOperationException(); }
	public void pickItemFromBlock(BlockPos pos, boolean includeData) { throw new UnsupportedOperationException(); }
	public void pickItemFromEntity(Entity entity, boolean includeData) { throw new UnsupportedOperationException(); }
	public void slotChangedState(int slot, int screenHandlerId, boolean newState) { throw new UnsupportedOperationException(); }
	private boolean isCurrentlyBreaking(BlockPos pos) { throw new UnsupportedOperationException(); }
	private ActionResult interactBlockInternal(ClientPlayerEntity player, Hand hand, BlockHitResult hitResult) { throw new UnsupportedOperationException(); }
	public interface SequencedPacketCreator {
		Packet<ServerPlayPacketListener> predict(int sequence);
	}
	public ClientPlayerInteractionManager() {}
}
