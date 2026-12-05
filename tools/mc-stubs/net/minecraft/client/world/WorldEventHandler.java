package net.minecraft.client.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.*;
import net.minecraft.block.entity.VaultBlockEntity;
import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.block.spawner.TrialSpawnerLogic;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BoneMealItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.*;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.*;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class WorldEventHandler {
	private MinecraftClient client;
	private ClientWorld world;
	private Map<BlockPos, SoundInstance> playingSongs;
	public WorldEventHandler(MinecraftClient client, ClientWorld world) { throw new UnsupportedOperationException(); }
	public void processGlobalEvent(int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	public void processWorldEvent(int eventId, BlockPos pos, int data) { throw new UnsupportedOperationException(); }
	private void shootParticles(int direction, BlockPos pos, Random random, SimpleParticleType particleType) { throw new UnsupportedOperationException(); }
	private void playJukeboxSong(RegistryEntry<JukeboxSong> song, BlockPos jukeboxPos) { throw new UnsupportedOperationException(); }
	private void stopJukeboxSong(BlockPos jukeboxPos) { throw new UnsupportedOperationException(); }
	private void stopJukeboxSongAndUpdate(BlockPos jukeboxPos) { throw new UnsupportedOperationException(); }
	private void updateEntitiesForSong(World world, BlockPos pos, boolean playing) { throw new UnsupportedOperationException(); }
	public WorldEventHandler() {}
}
