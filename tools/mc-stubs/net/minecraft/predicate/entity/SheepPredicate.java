package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public record SheepPredicate(Optional<Boolean> sheared) implements EntitySubPredicate {
	public static MapCodec<SheepPredicate> CODEC;
	public static SheepPredicate unsheared() { throw new UnsupportedOperationException(); }
	public MapCodec<SheepPredicate> getCodec() { throw new UnsupportedOperationException(); }
	public boolean test(Entity entity, ServerWorld world, Vec3d pos) { throw new UnsupportedOperationException(); }
}
