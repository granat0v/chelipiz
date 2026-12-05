package net.minecraft.client.network;

import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Portal;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.*;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.input.Input;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.recipebook.ClientRecipeBook;
import net.minecraft.client.sound.*;
import net.minecraft.client.util.ClientPlayerTickable;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.command.permission.LeveledPermissionPredicate;
import net.minecraft.command.permission.PermissionPredicate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttackRangeComponent;
import net.minecraft.component.type.UseEffectsComponent;
import net.minecraft.component.type.WritableBookContentComponent;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.JumpingMount;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.AbstractNautilusEntity;
import net.minecraft.entity.passive.HappyGhastEntity;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.CommandBlockMinecartEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.recipe.NetworkRecipeId;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.StatHandler;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.GameMode;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.StreamSupport;

public class ClientPlayerEntity extends AbstractClientPlayerEntity {
	public static Logger LOGGER;
	private static int POSITION_PACKET_INTERVAL;
	private static int UNDERWATER_VISIBILITY_MAX;
	private static int UNDERWATER_VISIBILITY_RAMP;
	private static float SNEAKING_SPEED_FACTOR;
	private static double SOFT_COLLISION_PUSH_DISTANCE;
	private static double MAX_SOFT_COLLISION_RADIANS;
	private static int XP_BAR_DISPLAY_UNSET;
	private static int XP_BAR_DISPLAY_PENDING;
	public ClientPlayNetworkHandler networkHandler;
	private StatHandler statHandler;
	private ClientRecipeBook recipeBook;
	private Cooldown itemDropCooldown;
	private List<ClientPlayerTickable> tickables;
	private PermissionPredicate permissions;
	private double lastXClient;
	private double lastYClient;
	private double lastZClient;
	private float lastYawClient;
	private float lastPitchClient;
	private boolean lastOnGround;
	private boolean lastHorizontalCollision;
	private boolean inSneakingPose;
	private boolean lastSprinting;
	private int ticksSinceLastPositionPacketSent;
	private boolean healthInitialized;
	public Input input;
	private PlayerInput lastPlayerInput;
	protected MinecraftClient client;
	protected int ticksLeftToDoubleTapSprint;
	public int experienceBarDisplayStartTime;
	public float renderYaw;
	public float renderPitch;
	public float lastRenderYaw;
	public float lastRenderPitch;
	private int mountJumpTicks;
	private float mountJumpStrength;
	public float nauseaIntensity;
	public float lastNauseaIntensity;
	private boolean usingItem;
	private Hand activeHand;
	private boolean riding;
	private boolean autoJumpEnabled;
	private int ticksToNextAutoJump;
	private boolean falling;
	private int underwaterVisibilityTicks;
	private boolean showsDeathScreen;
	private boolean limitedCraftingEnabled;
	public ClientPlayerEntity(MinecraftClient client, ClientWorld world, ClientPlayNetworkHandler networkHandler, StatHandler stats, ClientRecipeBook recipeBook, PlayerInput lastPlayerInput, boolean lastSprinting) { throw new UnsupportedOperationException(); }
	public void heal(float amount) { throw new UnsupportedOperationException(); }
	public boolean startRiding(Entity entity, boolean force, boolean emitEvent) { throw new UnsupportedOperationException(); }
	public void dismountVehicle() { throw new UnsupportedOperationException(); }
	public float getPitch(float tickProgress) { throw new UnsupportedOperationException(); }
	public float getYaw(float tickProgress) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public float getMoodPercentage() { throw new UnsupportedOperationException(); }
	private void sendMovementPackets() { throw new UnsupportedOperationException(); }
	private void sendSprintingPacket() { throw new UnsupportedOperationException(); }
	private void startRidingJump() { throw new UnsupportedOperationException(); }
	public boolean dropSelectedItem(boolean entireStack) { throw new UnsupportedOperationException(); }
	public void swingHand(Hand hand) { throw new UnsupportedOperationException(); }
	public void requestRespawn() { throw new UnsupportedOperationException(); }
	public void closeHandledScreen() { throw new UnsupportedOperationException(); }
	public void closeScreen() { throw new UnsupportedOperationException(); }
	public void updateHealth(float health) { throw new UnsupportedOperationException(); }
	public void sendAbilitiesUpdate() { throw new UnsupportedOperationException(); }
	public void setReducedDebugInfo(boolean reducedDebugInfo) { throw new UnsupportedOperationException(); }
	public boolean isMainPlayer() { throw new UnsupportedOperationException(); }
	public boolean isHoldingOntoLadder() { throw new UnsupportedOperationException(); }
	public boolean shouldSpawnSprintingParticles() { throw new UnsupportedOperationException(); }
	public void openRidingInventory() { throw new UnsupportedOperationException(); }
	public StatHandler getStatHandler() { throw new UnsupportedOperationException(); }
	public ClientRecipeBook getRecipeBook() { throw new UnsupportedOperationException(); }
	public void onRecipeDisplayed(NetworkRecipeId recipeId) { throw new UnsupportedOperationException(); }
	public PermissionPredicate getPermissions() { throw new UnsupportedOperationException(); }
	public void setPermissions(PermissionPredicate permissions) { throw new UnsupportedOperationException(); }
	public void sendMessage(Text message, boolean overlay) { throw new UnsupportedOperationException(); }
	public void setExperience(float progress, int total, int level) { throw new UnsupportedOperationException(); }
	private void pushOutOfBlocks(double x, double z) { throw new UnsupportedOperationException(); }
	private boolean wouldCollideAt(BlockPos pos) { throw new UnsupportedOperationException(); }
	private void updateExperienceBarDisplayStartTime() { throw new UnsupportedOperationException(); }
	public void handleStatus(byte status) { throw new UnsupportedOperationException(); }
	public void setShowsDeathScreen(boolean showsDeathScreen) { throw new UnsupportedOperationException(); }
	public boolean showsDeathScreen() { throw new UnsupportedOperationException(); }
	public void setLimitedCraftingEnabled(boolean limitedCraftingEnabled) { throw new UnsupportedOperationException(); }
	public boolean isLimitedCraftingEnabled() { throw new UnsupportedOperationException(); }
	public void playSound(SoundEvent sound, float volume, float pitch) { throw new UnsupportedOperationException(); }
	public void setCurrentHand(Hand hand) { throw new UnsupportedOperationException(); }
	public boolean isUsingItem() { throw new UnsupportedOperationException(); }
	private boolean isBlockedFromSprinting() { throw new UnsupportedOperationException(); }
	private float getActiveItemSpeedMultiplier() { throw new UnsupportedOperationException(); }
	public void clearActiveItem() { throw new UnsupportedOperationException(); }
	public Hand getActiveHand() { throw new UnsupportedOperationException(); }
	public void onTrackedDataSet(TrackedData<?> data) { throw new UnsupportedOperationException(); }
	public JumpingMount getJumpingMount() { throw new UnsupportedOperationException(); }
	public float getMountJumpStrength() { throw new UnsupportedOperationException(); }
	public boolean shouldFilterText() { throw new UnsupportedOperationException(); }
	public void openEditSignScreen(SignBlockEntity sign, boolean front) { throw new UnsupportedOperationException(); }
	public void openCommandBlockMinecartScreen(CommandBlockMinecartEntity minecart) { throw new UnsupportedOperationException(); }
	public void openCommandBlockScreen(CommandBlockBlockEntity commandBlock) { throw new UnsupportedOperationException(); }
	public void openStructureBlockScreen(StructureBlockBlockEntity structureBlock) { throw new UnsupportedOperationException(); }
	public void openTestBlockScreen(TestBlockEntity testBlock) { throw new UnsupportedOperationException(); }
	public void openTestInstanceBlockScreen(TestInstanceBlockEntity testInstanceBlock) { throw new UnsupportedOperationException(); }
	public void openJigsawScreen(JigsawBlockEntity jigsaw) { throw new UnsupportedOperationException(); }
	public void openDialog(RegistryEntry<Dialog> dialog) { throw new UnsupportedOperationException(); }
	public void useBook(ItemStack book, Hand hand) { throw new UnsupportedOperationException(); }
	public void addCritParticles(Entity target) { throw new UnsupportedOperationException(); }
	public void addEnchantedHitParticles(Entity target) { throw new UnsupportedOperationException(); }
	public boolean isSneaking() { throw new UnsupportedOperationException(); }
	public boolean isInSneakingPose() { throw new UnsupportedOperationException(); }
	public boolean shouldSlowDown() { throw new UnsupportedOperationException(); }
	public void tickMovementInput() { throw new UnsupportedOperationException(); }
	private Vec2f applyMovementSpeedFactors(Vec2f rawInput) { throw new UnsupportedOperationException(); }
	private static Vec2f applyDirectionalMovementSpeedFactors(Vec2f vec) { throw new UnsupportedOperationException(); }
	private static float getDirectionalMovementSpeedMultiplier(Vec2f vec) { throw new UnsupportedOperationException(); }
	protected boolean isCamera() { throw new UnsupportedOperationException(); }
	public void init() { throw new UnsupportedOperationException(); }
	public void tickMovement() { throw new UnsupportedOperationException(); }
	private boolean shouldStopSprinting() { throw new UnsupportedOperationException(); }
	private boolean shouldStopSwimSprinting() { throw new UnsupportedOperationException(); }
	public Portal.Effect getCurrentPortalEffect() { throw new UnsupportedOperationException(); }
	protected void updatePostDeath() { throw new UnsupportedOperationException(); }
	private void tickNausea(boolean fromPortalEffect) { throw new UnsupportedOperationException(); }
	public void tickRiding() { throw new UnsupportedOperationException(); }
	public boolean isRiding() { throw new UnsupportedOperationException(); }
	public void move(MovementType type, Vec3d movement) { throw new UnsupportedOperationException(); }
	public boolean isAutoJumpEnabled() { throw new UnsupportedOperationException(); }
	public boolean shouldRotateWithMinecart() { throw new UnsupportedOperationException(); }
	protected void autoJump(float dx, float dz) { throw new UnsupportedOperationException(); }
	protected boolean hasCollidedSoftly(Vec3d adjustedMovement) { throw new UnsupportedOperationException(); }
	private boolean shouldAutoJump() { throw new UnsupportedOperationException(); }
	private boolean hasMovementInput() { throw new UnsupportedOperationException(); }
	private boolean canSprint(boolean allowTouchingWater) { throw new UnsupportedOperationException(); }
	private boolean canStartSprinting() { throw new UnsupportedOperationException(); }
	private boolean canVehicleSprint(Entity vehicle) { throw new UnsupportedOperationException(); }
	public float getUnderwaterVisibility() { throw new UnsupportedOperationException(); }
	public void onGameModeChanged(GameMode gameMode) { throw new UnsupportedOperationException(); }
	public boolean isSubmergedInWater() { throw new UnsupportedOperationException(); }
	protected boolean updateWaterSubmersionState() { throw new UnsupportedOperationException(); }
	public Vec3d getLeashPos(float tickProgress) { throw new UnsupportedOperationException(); }
	public void onPickupSlotClick(ItemStack cursorStack, ItemStack slotStack, ClickType clickType) { throw new UnsupportedOperationException(); }
	public float getBodyYaw() { throw new UnsupportedOperationException(); }
	public void dropCreativeStack(ItemStack stack) { throw new UnsupportedOperationException(); }
	public boolean canDropItems() { throw new UnsupportedOperationException(); }
	public Cooldown getItemDropCooldown() { throw new UnsupportedOperationException(); }
	public PlayerInput getLastPlayerInput() { throw new UnsupportedOperationException(); }
	public HitResult computeHitResult(float tickDelta, Entity entity) { throw new UnsupportedOperationException(); }
	private static HitResult raycastWithEntityDetection(Entity entity, double blockRange, double entityRange, float tickDelta) { throw new UnsupportedOperationException(); }
	private static HitResult clampHitResultToRange(HitResult hitResult, Vec3d origin, double range) { throw new UnsupportedOperationException(); }
	public ClientPlayerEntity() {}
}
