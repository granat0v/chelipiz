package net.minecraft.world.event.listener;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.event.GameEvent;
import org.jspecify.annotations.Nullable;
import java.util.Optional;
import java.util.UUID;

public record Vibration(RegistryEntry<GameEvent> gameEvent, float distance, Vec3d pos, UUID uuid, UUID projectileOwnerUuid, Entity entity) {
	public static Codec<Vibration> CODEC;
	private static UUID getOwnerUuid(Entity entity) { throw new UnsupportedOperationException(); }
	public Optional<Entity> getEntity(ServerWorld world) { throw new UnsupportedOperationException(); }
	public Optional<Entity> getOwner(ServerWorld world) { throw new UnsupportedOperationException(); }
}
