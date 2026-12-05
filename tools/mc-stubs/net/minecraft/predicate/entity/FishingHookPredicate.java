package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public record FishingHookPredicate(Optional<Boolean> inOpenWater) implements EntitySubPredicate {
	public static FishingHookPredicate ALL;
	public static MapCodec<FishingHookPredicate> CODEC;
	public static FishingHookPredicate of(boolean inOpenWater) { throw new UnsupportedOperationException(); }
	public MapCodec<FishingHookPredicate> getCodec() { throw new UnsupportedOperationException(); }
	public boolean test(Entity entity, ServerWorld world, Vec3d pos) { throw new UnsupportedOperationException(); }
}
