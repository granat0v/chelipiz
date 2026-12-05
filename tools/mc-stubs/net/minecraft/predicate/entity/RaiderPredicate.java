package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.raid.RaiderEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;

public record RaiderPredicate(boolean hasRaid, boolean isCaptain) implements EntitySubPredicate {
	public static MapCodec<RaiderPredicate> CODEC;
	public static RaiderPredicate CAPTAIN_WITHOUT_RAID;
	public MapCodec<RaiderPredicate> getCodec() { throw new UnsupportedOperationException(); }
	public boolean test(Entity entity, ServerWorld world, Vec3d pos) { throw new UnsupportedOperationException(); }
}
