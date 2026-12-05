package net.minecraft.world.event;

import com.mojang.serialization.Codec;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.event.listener.GameEventListener;
import org.jspecify.annotations.Nullable;

public record GameEvent(int notificationRadius) {
	public static int DEFAULT_RANGE;
	public static RegistryEntry.Reference<GameEvent> BLOCK_ACTIVATE;
	public static RegistryEntry.Reference<GameEvent> BLOCK_ATTACH;
	public static RegistryEntry.Reference<GameEvent> BLOCK_CHANGE;
	public static RegistryEntry.Reference<GameEvent> BLOCK_CLOSE;
	public static RegistryEntry.Reference<GameEvent> BLOCK_DEACTIVATE;
	public static RegistryEntry.Reference<GameEvent> BLOCK_DESTROY;
	public static RegistryEntry.Reference<GameEvent> BLOCK_DETACH;
	public static RegistryEntry.Reference<GameEvent> BLOCK_OPEN;
	public static RegistryEntry.Reference<GameEvent> BLOCK_PLACE;
	public static RegistryEntry.Reference<GameEvent> CONTAINER_CLOSE;
	public static RegistryEntry.Reference<GameEvent> CONTAINER_OPEN;
	public static RegistryEntry.Reference<GameEvent> DRINK;
	public static RegistryEntry.Reference<GameEvent> EAT;
	public static RegistryEntry.Reference<GameEvent> ELYTRA_GLIDE;
	public static RegistryEntry.Reference<GameEvent> ENTITY_DAMAGE;
	public static RegistryEntry.Reference<GameEvent> ENTITY_DIE;
	public static RegistryEntry.Reference<GameEvent> ENTITY_DISMOUNT;
	public static RegistryEntry.Reference<GameEvent> ENTITY_INTERACT;
	public static RegistryEntry.Reference<GameEvent> ENTITY_MOUNT;
	public static RegistryEntry.Reference<GameEvent> ENTITY_PLACE;
	public static RegistryEntry.Reference<GameEvent> ENTITY_ACTION;
	public static RegistryEntry.Reference<GameEvent> EQUIP;
	public static RegistryEntry.Reference<GameEvent> EXPLODE;
	public static RegistryEntry.Reference<GameEvent> FLAP;
	public static RegistryEntry.Reference<GameEvent> FLUID_PICKUP;
	public static RegistryEntry.Reference<GameEvent> FLUID_PLACE;
	public static RegistryEntry.Reference<GameEvent> HIT_GROUND;
	public static RegistryEntry.Reference<GameEvent> INSTRUMENT_PLAY;
	public static RegistryEntry.Reference<GameEvent> ITEM_INTERACT_FINISH;
	public static RegistryEntry.Reference<GameEvent> ITEM_INTERACT_START;
	public static RegistryEntry.Reference<GameEvent> JUKEBOX_PLAY;
	public static RegistryEntry.Reference<GameEvent> JUKEBOX_STOP_PLAY;
	public static RegistryEntry.Reference<GameEvent> LIGHTNING_STRIKE;
	public static RegistryEntry.Reference<GameEvent> NOTE_BLOCK_PLAY;
	public static RegistryEntry.Reference<GameEvent> PRIME_FUSE;
	public static RegistryEntry.Reference<GameEvent> PROJECTILE_LAND;
	public static RegistryEntry.Reference<GameEvent> PROJECTILE_SHOOT;
	public static RegistryEntry.Reference<GameEvent> SCULK_SENSOR_TENDRILS_CLICKING;
	public static RegistryEntry.Reference<GameEvent> SHEAR;
	public static RegistryEntry.Reference<GameEvent> SHRIEK;
	public static RegistryEntry.Reference<GameEvent> SPLASH;
	public static RegistryEntry.Reference<GameEvent> STEP;
	public static RegistryEntry.Reference<GameEvent> SWIM;
	public static RegistryEntry.Reference<GameEvent> TELEPORT;
	public static RegistryEntry.Reference<GameEvent> UNEQUIP;
	public static RegistryEntry.Reference<GameEvent> RESONATE_1;
	public static RegistryEntry.Reference<GameEvent> RESONATE_2;
	public static RegistryEntry.Reference<GameEvent> RESONATE_3;
	public static RegistryEntry.Reference<GameEvent> RESONATE_4;
	public static RegistryEntry.Reference<GameEvent> RESONATE_5;
	public static RegistryEntry.Reference<GameEvent> RESONATE_6;
	public static RegistryEntry.Reference<GameEvent> RESONATE_7;
	public static RegistryEntry.Reference<GameEvent> RESONATE_8;
	public static RegistryEntry.Reference<GameEvent> RESONATE_9;
	public static RegistryEntry.Reference<GameEvent> RESONATE_10;
	public static RegistryEntry.Reference<GameEvent> RESONATE_11;
	public static RegistryEntry.Reference<GameEvent> RESONATE_12;
	public static RegistryEntry.Reference<GameEvent> RESONATE_13;
	public static RegistryEntry.Reference<GameEvent> RESONATE_14;
	public static RegistryEntry.Reference<GameEvent> RESONATE_15;
	public static Codec<RegistryEntry<GameEvent>> CODEC;
	public static RegistryEntry<GameEvent> registerAndGetDefault(Registry<GameEvent> registry) { throw new UnsupportedOperationException(); }
	private static RegistryEntry.Reference<GameEvent> register(String id) { throw new UnsupportedOperationException(); }
	private static RegistryEntry.Reference<GameEvent> register(String id, int range) { throw new UnsupportedOperationException(); }
	public record Emitter(Entity sourceEntity, BlockState affectedState) {
		public static Emitter of(Entity sourceEntity) { throw new UnsupportedOperationException(); }
		public static Emitter of(BlockState affectedState) { throw new UnsupportedOperationException(); }
		public static Emitter of(Entity sourceEntity, BlockState affectedState) { throw new UnsupportedOperationException(); }
	}
	public static final class Message implements Comparable<Message> {
		private RegistryEntry<GameEvent> event;
		private Vec3d emitterPos;
		private Emitter emitter;
		private GameEventListener listener;
		private double distanceTraveled;
		public Message(RegistryEntry<GameEvent> event, Vec3d emitterPos, Emitter emitter, GameEventListener listener, Vec3d listenerPos) { throw new UnsupportedOperationException(); }
		public int compareTo(Message other) { throw new UnsupportedOperationException(); }
		public RegistryEntry<GameEvent> getEvent() { throw new UnsupportedOperationException(); }
		public Vec3d getEmitterPos() { throw new UnsupportedOperationException(); }
		public Emitter getEmitter() { throw new UnsupportedOperationException(); }
		public GameEventListener getListener() { throw new UnsupportedOperationException(); }
		public Message() {}
	}
}
