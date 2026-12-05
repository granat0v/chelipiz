package net.minecraft.predicate.entity;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.predicate.NumberRange;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public record SlimePredicate(NumberRange.IntRange size) implements EntitySubPredicate {
	public static MapCodec<SlimePredicate> CODEC;
	public static SlimePredicate of(NumberRange.IntRange size) { throw new UnsupportedOperationException(); }
	public MapCodec<SlimePredicate> getCodec() { throw new UnsupportedOperationException(); }
	public boolean test(Entity entity, ServerWorld world, Vec3d pos) { throw new UnsupportedOperationException(); }
}
