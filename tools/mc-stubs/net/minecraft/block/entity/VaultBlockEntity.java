package net.minecraft.block.entity;

import com.google.common.annotations.VisibleForTesting;
import net.minecraft.block.BlockState;
import net.minecraft.block.VaultBlock;
import net.minecraft.block.enums.VaultState;
import net.minecraft.block.vault.VaultClientData;
import net.minecraft.block.vault.VaultConfig;
import net.minecraft.block.vault.VaultServerData;
import net.minecraft.block.vault.VaultSharedData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.loot.context.LootWorldContext;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Set;
import java.util.UUID;

public class VaultBlockEntity extends BlockEntity {
	private VaultServerData serverData;
	private VaultSharedData sharedData;
	private VaultClientData clientData;
	private VaultConfig config;
	public VaultBlockEntity(BlockPos pos, BlockState state) { throw new UnsupportedOperationException(); }
	public Packet<ClientPlayPacketListener> toUpdatePacket() { throw new UnsupportedOperationException(); }
	public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registries) { throw new UnsupportedOperationException(); }
	protected void writeData(WriteView view) { throw new UnsupportedOperationException(); }
	protected void readData(ReadView view) { throw new UnsupportedOperationException(); }
	public VaultServerData getServerData() { throw new UnsupportedOperationException(); }
	public VaultSharedData getSharedData() { throw new UnsupportedOperationException(); }
	public VaultClientData getClientData() { throw new UnsupportedOperationException(); }
	public VaultConfig getConfig() { throw new UnsupportedOperationException(); }
	public void setConfig(VaultConfig config) { throw new UnsupportedOperationException(); }
	public static final class Client {
		private static int PARTICLE_SPAWN_INTERVAL_TICKS;
		private static float AMBIENT_PARTICLE_CHANCE;
		private static float CONNECTED_PARTICLE_SPEED;
		private static int AMBIENT_SOUND_INTERVAL_TICKS;
		private static int DISPLAY_ROTATION_INTERVAL_TICKS;
		public static void tick(World world, BlockPos pos, BlockState state, VaultClientData clientData, VaultSharedData sharedData) { throw new UnsupportedOperationException(); }
		public static void spawnActivateParticles(World world, BlockPos pos, BlockState state, VaultSharedData sharedData, ParticleEffect particle) { throw new UnsupportedOperationException(); }
		public static void spawnDeactivateParticles(World world, BlockPos pos, ParticleEffect particle) { throw new UnsupportedOperationException(); }
		private static void spawnAmbientParticles(World world, BlockPos pos, VaultSharedData sharedData, ParticleEffect particle) { throw new UnsupportedOperationException(); }
		private static void spawnConnectedParticlesFor(World world, Vec3d pos, PlayerEntity player) { throw new UnsupportedOperationException(); }
		private static void spawnConnectedParticles(World world, BlockPos pos, BlockState state, VaultSharedData sharedData) { throw new UnsupportedOperationException(); }
		private static boolean isPlayerWithinConnectedParticlesRange(BlockPos pos, VaultSharedData sharedData, PlayerEntity player) { throw new UnsupportedOperationException(); }
		private static void playAmbientSound(World world, BlockPos pos, VaultSharedData sharedData) { throw new UnsupportedOperationException(); }
		public static boolean hasDisplayItem(VaultSharedData sharedData) { throw new UnsupportedOperationException(); }
		private static Vec3d getDeactivateParticlesPos(BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
		private static Vec3d getRegularParticlesPos(BlockPos pos, Random random) { throw new UnsupportedOperationException(); }
		private static Vec3d getConnectedParticlesOrigin(BlockPos pos, Direction direction) { throw new UnsupportedOperationException(); }
	}
	public static final class Server {
		private static int UNLOCK_TIME;
		private static int DISPLAY_UPDATE_INTERVAL;
		private static int FAILED_UNLOCK_COOLDOWN;
		public static void tick(ServerWorld world, BlockPos pos, BlockState state, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData) { throw new UnsupportedOperationException(); }
		public static void tryUnlock(ServerWorld world, BlockPos pos, BlockState state, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, PlayerEntity player, ItemStack stack) { throw new UnsupportedOperationException(); }
		static void changeVaultState(ServerWorld world, BlockPos pos, BlockState oldState, BlockState newState, VaultConfig config, VaultSharedData sharedData) { throw new UnsupportedOperationException(); }
		public static void updateDisplayItem(ServerWorld world, VaultState state, VaultConfig config, VaultSharedData sharedData, BlockPos pos) { throw new UnsupportedOperationException(); }
		private static ItemStack generateDisplayItem(ServerWorld world, BlockPos pos, RegistryKey<LootTable> lootTable) { throw new UnsupportedOperationException(); }
		private static void unlock(ServerWorld world, BlockState state, BlockPos pos, VaultConfig config, VaultServerData serverData, VaultSharedData sharedData, List<ItemStack> itemsToEject) { throw new UnsupportedOperationException(); }
		private static List<ItemStack> generateLoot(ServerWorld world, VaultConfig config, BlockPos pos, PlayerEntity player, ItemStack key) { throw new UnsupportedOperationException(); }
		private static boolean canBeUnlocked(VaultConfig config, VaultState state) { throw new UnsupportedOperationException(); }
		private static boolean isValidKey(VaultConfig config, ItemStack stack) { throw new UnsupportedOperationException(); }
		private static boolean shouldUpdateDisplayItem(long time, VaultState state) { throw new UnsupportedOperationException(); }
		private static void playFailedUnlockSound(ServerWorld world, VaultServerData serverData, BlockPos pos, SoundEvent sound) { throw new UnsupportedOperationException(); }
	}
	public VaultBlockEntity() {}
}
