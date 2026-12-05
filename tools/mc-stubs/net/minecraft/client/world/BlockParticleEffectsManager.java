package net.minecraft.client.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.BlockParticleEffect;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.collection.Weighting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import java.util.ArrayList;
import java.util.List;

public class BlockParticleEffectsManager {
	private static int MAX_PARTICLES;
	private List<Entry> pool;
	public void scheduleBlockParticles(Vec3d center, float radius, int blockCount, Pool<BlockParticleEffect> particles) { throw new UnsupportedOperationException(); }
	public void tick(ClientWorld world) { throw new UnsupportedOperationException(); }
	private void addEffect(ClientWorld world, Entry entry) { throw new UnsupportedOperationException(); }
	record Entry(Vec3d center, float radius, int blockCount, Pool<BlockParticleEffect> blockParticles) {
	}
}
