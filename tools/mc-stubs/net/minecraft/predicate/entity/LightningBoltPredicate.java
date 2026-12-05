package net.minecraft.predicate.entity;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LightningEntity;
import net.minecraft.predicate.NumberRange;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public record LightningBoltPredicate(NumberRange.IntRange blocksSetOnFire, Optional<EntityPredicate> entityStruck) implements EntitySubPredicate {
	public static MapCodec<LightningBoltPredicate> CODEC;
	public static LightningBoltPredicate of(NumberRange.IntRange blocksSetOnFire) { throw new UnsupportedOperationException(); }
	public MapCodec<LightningBoltPredicate> getCodec() { throw new UnsupportedOperationException(); }
	public boolean test(Entity entity, ServerWorld world, Vec3d pos) { throw new UnsupportedOperationException(); }
}
