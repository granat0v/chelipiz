package net.minecraft.component.type;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import java.util.Collection;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;

public record AttackRangeComponent(float minRange, float maxRange, float minCreativeRange, float maxCreativeRange, float hitboxMargin, float mobFactor) {
	public static Codec<AttackRangeComponent> CODEC;
	public static PacketCodec<ByteBuf, AttackRangeComponent> PACKET_CODEC;
	public static AttackRangeComponent defaultForEntity(LivingEntity entity) { throw new UnsupportedOperationException(); }
	public HitResult getHitResult(Entity entity, float tickProgress, Predicate<Entity> hitPredicate) { throw new UnsupportedOperationException(); }
	public float getEffectiveMinRange(Entity entity) { throw new UnsupportedOperationException(); }
	public float getEffectiveMaxRange(Entity entity) { throw new UnsupportedOperationException(); }
	public boolean isWithinRange(LivingEntity entity, Vec3d pos) { throw new UnsupportedOperationException(); }
	public boolean isWithinRange(LivingEntity entity, Box box, double extraHitboxMargin) { throw new UnsupportedOperationException(); }
	private boolean isWithinRange(LivingEntity entity, ToDoubleFunction<Vec3d> squaredDistanceFunction, double extraHitboxMargin) { throw new UnsupportedOperationException(); }
}
