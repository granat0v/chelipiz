package net.minecraft.client.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.state.WeatherRenderState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.fluid.FluidState;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import java.util.List;

public class WeatherRendering {
	private static float RAIN_PARTICLE_DENSITY_FACTOR;
	private static int SOUND_HEIGHT_RANGE;
	private static Identifier RAIN_TEXTURE;
	private static Identifier SNOW_TEXTURE;
	private static int PRECIPITATION_GRID_SIZE;
	private static int PRECIPITATION_GRID_HALF;
	private static int RAIN_TICK_MASK;
	private static int SNOW_TICK_MASK;
	private static float RAIN_V_DIVISOR;
	private static float SNOW_V_DIVISOR;
	private int soundChance;
	private float[] normalLineDx;
	private float[] normalLineDz;
	public WeatherRendering() { throw new UnsupportedOperationException(); }
	public void buildPrecipitationPieces(World world, int ticks, float tickProgress, Vec3d cameraPos, WeatherRenderState state) { throw new UnsupportedOperationException(); }
	public void renderPrecipitation(VertexConsumerProvider vertexConsumers, Vec3d pos, WeatherRenderState state) { throw new UnsupportedOperationException(); }
	private WeatherRendering.Piece createRainPiece(Random random, int ticks, int x, int yMin, int yMax, int z, int light, float tickProgress) { throw new UnsupportedOperationException(); }
	private WeatherRendering.Piece createSnowPiece(Random random, int ticks, int x, int yMin, int yMax, int z, int light, float tickProgress) { throw new UnsupportedOperationException(); }
	private void renderPieces(VertexConsumer vertexConsumer, List<WeatherRendering.Piece> pieces, Vec3d pos, float intensity, int range, float gradient) { throw new UnsupportedOperationException(); }
	public void addParticlesAndSound(ClientWorld world, Camera camera, int ticks, ParticlesMode particlesMode, int weatherRadius) { throw new UnsupportedOperationException(); }
	private Biome.Precipitation getPrecipitationAt(World world, BlockPos pos) { throw new UnsupportedOperationException(); }
	public record Piece(int x, int z, int bottomY, int topY, float uOffset, float vOffset, int lightCoords) {
	}
}
