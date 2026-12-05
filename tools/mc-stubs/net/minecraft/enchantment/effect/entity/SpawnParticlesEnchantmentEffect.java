package net.minecraft.enchantment.effect.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.enchantment.EnchantmentEffectContext;
import net.minecraft.enchantment.effect.EnchantmentEntityEffect;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.floatprovider.ConstantFloatProvider;
import net.minecraft.util.math.floatprovider.FloatProvider;
import net.minecraft.util.math.random.Random;

public record SpawnParticlesEnchantmentEffect(ParticleEffect particle, PositionSource horizontalPosition, PositionSource verticalPosition, VelocitySource horizontalVelocity, VelocitySource verticalVelocity, FloatProvider speed) implements EnchantmentEntityEffect {
	public static MapCodec<SpawnParticlesEnchantmentEffect> CODEC;
	public static PositionSource entityPosition(float offset) { throw new UnsupportedOperationException(); }
	public static PositionSource withinBoundingBox() { throw new UnsupportedOperationException(); }
	public static VelocitySource scaledVelocity(float movementScale) { throw new UnsupportedOperationException(); }
	public static VelocitySource fixedVelocity(FloatProvider base) { throw new UnsupportedOperationException(); }
	public void apply(ServerWorld world, int level, EnchantmentEffectContext context, Entity user, Vec3d pos) { throw new UnsupportedOperationException(); }
	public MapCodec<SpawnParticlesEnchantmentEffect> getCodec() { throw new UnsupportedOperationException(); }
	public record PositionSource(PositionSourceType type, float offset, float scale) {
		public static MapCodec<PositionSource> CODEC;
		public double getPosition(double entityPosition, double boundingBoxCenter, float boundingBoxSize, Random random) { throw new UnsupportedOperationException(); }
	}
	public enum PositionSourceType implements StringIdentifiable {
		ENTITY_POSITION, BOUNDING_BOX;
		PositionSourceType() {}
		public static Codec<PositionSourceType> CODEC;
		private String id;
		private CoordinateSource coordinateSource;
		PositionSourceType(String id, CoordinateSource coordinateSource) { throw new UnsupportedOperationException(); }
		public double getCoordinate(double entityPosition, double boundingBoxCenter, float boundingBoxSize, Random random) { throw new UnsupportedOperationException(); }
		public String asString() { throw new UnsupportedOperationException(); }
		interface CoordinateSource {
			double getCoordinate(double entityPosition, double boundingBoxCenter, float boundingBoxSize, Random random);
		}
	}
	public record VelocitySource(float movementScale, FloatProvider base) {
		public static MapCodec<VelocitySource> CODEC;
		public double getVelocity(double entityVelocity, Random random) { throw new UnsupportedOperationException(); }
	}
}
