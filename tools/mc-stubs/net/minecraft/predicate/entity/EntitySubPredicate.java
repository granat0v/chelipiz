package net.minecraft.predicate.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.function.Function;

public interface EntitySubPredicate {
	public static final Codec<EntitySubPredicate> CODEC = null;
	MapCodec<? extends EntitySubPredicate> getCodec();
	boolean test(Entity entity, ServerWorld world, Vec3d pos);
}
