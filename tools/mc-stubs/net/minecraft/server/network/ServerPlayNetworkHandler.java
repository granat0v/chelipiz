package net.minecraft.server.network;

import com.google.common.collect.Lists;
import com.google.common.primitives.Floats;
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CommandBlock;
import net.minecraft.block.entity.*;
import net.minecraft.command.DefaultPermissions;
import net.minecraft.command.argument.SignedArgumentList;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PiercingWeaponComponent;
import net.minecraft.component.type.WritableBookContentComponent;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.encryption.PlayerPublicKey;
import net.minecraft.network.encryption.PublicPlayerSession;
import net.minecraft.network.encryption.SignatureVerifier;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.listener.TickablePacketListener;
import net.minecraft.network.message.*;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.ClientOptionsC2SPacket;
import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;
import net.minecraft.network.packet.c2s.play.*;
import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.network.state.ConfigurationStates;
import net.minecraft.network.state.PlayStateFactories;
import net.minecraft.recipe.RecipeEntry;
import net.minecraft.recipe.ServerRecipeManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.*;
import net.minecraft.screen.sync.ItemStackHash;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.GameModeCommand;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.filter.FilteredMessage;
import net.minecraft.server.filter.TextStream;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.test.TestInstance;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.CommandBlockExecutor;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.rule.GameRules;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.net.SocketAddress;
import java.util.*;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ServerPlayNetworkHandler extends ServerCommonNetworkHandler implements PlayStateFactories.PacketCodecModifierContext, ServerPlayPacketListener, PlayerAssociatedNetworkHandler, TickablePacketListener {
	static Logger LOGGER;
	private static int DEFAULT_SEQUENCE;
	private static int MAX_PENDING_ACKNOWLEDGMENTS;
	private static int MAX_FLOATING_TICKS;
	private static int MIN_MOVE_PACKETS_PER_TICK;
	public static int LOADING_TICKS_TIMEOUT;
	private static Text CHAT_VALIDATION_FAILED_TEXT;
	private static Text INVALID_COMMAND_SIGNATURE_TEXT;
	private static int MAX_CHAT_MESSAGE_LENGTH;
	public ServerPlayerEntity player;
	public ChunkDataSender chunkDataSender;
	private int ticks;
	private int sequence;
	private Cooldown messageCooldown;
	private Cooldown creativeItemDropCooldown;
	private double lastTickX;
	private double lastTickY;
	private double lastTickZ;
	private double updatedX;
	private double updatedY;
	private double updatedZ;
	private Entity topmostRiddenEntity;
	private double lastTickRiddenX;
	private double lastTickRiddenY;
	private double lastTickRiddenZ;
	private double updatedRiddenX;
	private double updatedRiddenY;
	private double updatedRiddenZ;
	private Vec3d requestedTeleportPos;
	private int requestedTeleportId;
	private int lastTeleportCheckTicks;
	private boolean floating;
	private int floatingTicks;
	private boolean vehicleFloating;
	private int vehicleFloatingTicks;
	private int movePacketsCount;
	private int lastTickMovePacketsCount;
	private boolean movedThisTick;
	private PublicPlayerSession session;
	private MessageChain.Unpacker messageUnpacker;
	private AcknowledgmentValidator acknowledgmentValidator;
	private int globalChatMessageIndex;
	private MessageSignatureStorage signatureStorage;
	private MessageChainTaskQueue messageChainTaskQueue;
	private boolean requestedReconfiguration;
	private boolean dead;
	private int remainingLoadingTicks;
	public ServerPlayNetworkHandler(MinecraftServer server, ClientConnection connection, ServerPlayerEntity player, ConnectedClientData clientData) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private boolean tickMovement() { throw new UnsupportedOperationException(); }
	private int getMaxAllowedFloatingTicks(Entity vehicle) { throw new UnsupportedOperationException(); }
	public void resetFloatingTicks() { throw new UnsupportedOperationException(); }
	public void syncWithPlayerPosition() { throw new UnsupportedOperationException(); }
	public boolean isConnectionOpen() { throw new UnsupportedOperationException(); }
	public boolean accepts(Packet<?> packet) { throw new UnsupportedOperationException(); }
	protected GameProfile getProfile() { throw new UnsupportedOperationException(); }
	private <T, R>CompletableFuture<R> filterText(T text, BiFunction<TextStream, T, CompletableFuture<R>> filterer) { throw new UnsupportedOperationException(); }
	private CompletableFuture<FilteredMessage> filterText(String text) { throw new UnsupportedOperationException(); }
	private CompletableFuture<List<FilteredMessage>> filterTexts(List<String> texts) { throw new UnsupportedOperationException(); }
	public void onPlayerInput(PlayerInputC2SPacket packet) { throw new UnsupportedOperationException(); }
	private static boolean isMovementInvalid(double x, double y, double z, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	private static double clampHorizontal(double d) { throw new UnsupportedOperationException(); }
	private static double clampVertical(double d) { throw new UnsupportedOperationException(); }
	public void onVehicleMove(VehicleMoveC2SPacket packet) { throw new UnsupportedOperationException(); }
	private boolean isEntityOnAir(Entity entity) { throw new UnsupportedOperationException(); }
	public void onTeleportConfirm(TeleportConfirmC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerLoaded(PlayerLoadedC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onRecipeBookData(RecipeBookDataC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onBundleItemSelected(BundleItemSelectedC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onRecipeCategoryOptions(RecipeCategoryOptionsC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onAdvancementTab(AdvancementTabC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onRequestCommandCompletions(RequestCommandCompletionsC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateCommandBlock(UpdateCommandBlockC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateCommandBlockMinecart(UpdateCommandBlockMinecartC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onPickItemFromBlock(PickItemFromBlockC2SPacket packet) { throw new UnsupportedOperationException(); }
	private static void copyBlockDataToStack(BlockState state, ServerWorld world, BlockPos pos, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onPickItemFromEntity(PickItemFromEntityC2SPacket packet) { throw new UnsupportedOperationException(); }
	private void onPickItem(ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onRenameItem(RenameItemC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateBeacon(UpdateBeaconC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateStructureBlock(UpdateStructureBlockC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onSetTestBlock(SetTestBlockC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onTestInstanceBlockAction(TestInstanceBlockActionC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateJigsaw(UpdateJigsawC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onJigsawGenerating(JigsawGeneratingC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onSelectMerchantTrade(SelectMerchantTradeC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onBookUpdate(BookUpdateC2SPacket packet) { throw new UnsupportedOperationException(); }
	private void updateBookContent(List<FilteredMessage> pages, int slotId) { throw new UnsupportedOperationException(); }
	private void addBook(FilteredMessage title, List<FilteredMessage> pages, int slotId) { throw new UnsupportedOperationException(); }
	private RawFilteredPair<String> toRawFilteredPair(FilteredMessage message) { throw new UnsupportedOperationException(); }
	public void onQueryEntityNbt(QueryEntityNbtC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onSlotChangedState(SlotChangedStateC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onQueryBlockNbt(QueryBlockNbtC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerMove(PlayerMoveC2SPacket packet) { throw new UnsupportedOperationException(); }
	private boolean shouldCheckMovement(boolean elytra) { throw new UnsupportedOperationException(); }
	private boolean handlePendingTeleport() { throw new UnsupportedOperationException(); }
	private boolean isEntityNotCollidingWithBlocks(WorldView world, Entity entity, Box box, double newX, double newY, double newZ) { throw new UnsupportedOperationException(); }
	public void requestTeleport(double x, double y, double z, float yaw, float pitch) { throw new UnsupportedOperationException(); }
	public void requestTeleport(EntityPosition pos, Set<PositionFlag> flags) { throw new UnsupportedOperationException(); }
	public void onPlayerAction(PlayerActionC2SPacket packet) { throw new UnsupportedOperationException(); }
	private static boolean canPlace(ServerPlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
	public void onPlayerInteractBlock(PlayerInteractBlockC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerInteractItem(PlayerInteractItemC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onSpectatorTeleport(SpectatorTeleportC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onBoatPaddleState(BoatPaddleStateC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onDisconnected(DisconnectionInfo info) { throw new UnsupportedOperationException(); }
	private void cleanUp() { throw new UnsupportedOperationException(); }
	public void updateSequence(int sequence) { throw new UnsupportedOperationException(); }
	public void onUpdateSelectedSlot(UpdateSelectedSlotC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onChatMessage(ChatMessageC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onCommandExecution(CommandExecutionC2SPacket packet) { throw new UnsupportedOperationException(); }
	private void executeCommand(String command) { throw new UnsupportedOperationException(); }
	public void onChatCommandSigned(ChatCommandSignedC2SPacket packet) { throw new UnsupportedOperationException(); }
	private void handleCommandExecution(ChatCommandSignedC2SPacket packet, LastSeenMessageList lastSeenMessages) { throw new UnsupportedOperationException(); }
	private void handleMessageChainException(MessageChain.MessageChainException exception) { throw new UnsupportedOperationException(); }
	private <S>Map<String, SignedMessage> collectArgumentMessages(ChatCommandSignedC2SPacket packet, SignedArgumentList<S> arguments, LastSeenMessageList lastSeenMessages) throws MessageChain.MessageChainException { throw new UnsupportedOperationException(); }
	private <S>Map<String, SignedMessage> toUnsignedSignatures(List<SignedArgumentList.ParsedArgument<S>> arguments) throws MessageChain.MessageChainException { throw new UnsupportedOperationException(); }
	private static <S>MessageChain.MessageChainException createInvalidCommandSignatureException(String command, List<ArgumentSignatureDataMap.Entry> actual, List<SignedArgumentList.ParsedArgument<S>> expected) { throw new UnsupportedOperationException(); }
	private ParseResults<ServerCommandSource> parse(String command) { throw new UnsupportedOperationException(); }
	private void validateMessage(String message, boolean bl, Runnable runnable) { throw new UnsupportedOperationException(); }
	private Optional<LastSeenMessageList> validateAcknowledgment(LastSeenMessageList.Acknowledgment acknowledgment) { throw new UnsupportedOperationException(); }
	private static boolean hasIllegalCharacter(String message) { throw new UnsupportedOperationException(); }
	private SignedMessage getSignedMessage(ChatMessageC2SPacket packet, LastSeenMessageList lastSeenMessages) throws MessageChain.MessageChainException { throw new UnsupportedOperationException(); }
	private void handleDecoratedMessage(SignedMessage message) { throw new UnsupportedOperationException(); }
	private void checkForSpam() { throw new UnsupportedOperationException(); }
	public void onMessageAcknowledgment(MessageAcknowledgmentC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onHandSwing(HandSwingC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onClientCommand(ClientCommandC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void sendChatMessage(SignedMessage message, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	public void sendProfilelessChatMessage(Text message, MessageType.Parameters params) { throw new UnsupportedOperationException(); }
	public SocketAddress getConnectionAddress() { throw new UnsupportedOperationException(); }
	public void reconfigure() { throw new UnsupportedOperationException(); }
	public void onQueryPing(QueryPingC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerInteractEntity(PlayerInteractEntityC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onClientStatus(ClientStatusC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onCloseHandledScreen(CloseHandledScreenC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onClickSlot(ClickSlotC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onCraftRequest(CraftRequestC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onButtonClick(ButtonClickC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onCreativeInventoryAction(CreativeInventoryActionC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateSign(UpdateSignC2SPacket packet) { throw new UnsupportedOperationException(); }
	private void onSignUpdate(UpdateSignC2SPacket packet, List<FilteredMessage> signText) { throw new UnsupportedOperationException(); }
	public void onUpdatePlayerAbilities(UpdatePlayerAbilitiesC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onClientOptions(ClientOptionsC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateDifficulty(UpdateDifficultyC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onChangeGameMode(ChangeGameModeC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onUpdateDifficultyLock(UpdateDifficultyLockC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onPlayerSession(PlayerSessionC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onAcknowledgeReconfiguration(AcknowledgeReconfigurationC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onAcknowledgeChunks(AcknowledgeChunksC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onDebugSubscriptionRequest(DebugSubscriptionRequestC2SPacket packet) { throw new UnsupportedOperationException(); }
	private void setSession(PublicPlayerSession session) { throw new UnsupportedOperationException(); }
	public void onCustomPayload(CustomPayloadC2SPacket packet) { throw new UnsupportedOperationException(); }
	public void onClientTickEnd(ClientTickEndC2SPacket packet) { throw new UnsupportedOperationException(); }
	private void handleMovement(Vec3d movement) { throw new UnsupportedOperationException(); }
	public boolean isInCreativeMode() { throw new UnsupportedOperationException(); }
	public ServerPlayerEntity getPlayer() { throw new UnsupportedOperationException(); }
	public boolean canInteractWithGame() { throw new UnsupportedOperationException(); }
	public void tickLoading() { throw new UnsupportedOperationException(); }
	private void markLoaded() { throw new UnsupportedOperationException(); }
	public void markAsDead() { throw new UnsupportedOperationException(); }
	private void markRespawned() { throw new UnsupportedOperationException(); }
	interface Interaction {
		ActionResult run(ServerPlayerEntity player, Entity entity, Hand hand);
	}
	public ServerPlayNetworkHandler() {}
}
