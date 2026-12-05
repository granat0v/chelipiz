package net.minecraft.server.network;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.projectile.ExplosiveProjectileEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.map.MapState;
import net.minecraft.network.handler.PacketBundleHandler;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class EntityTrackerEntry {
	private static Logger LOGGER;
	private static int MIN_ROTATION_DELTA;
	private static double VELOCITY_PRECISION;
	public static int FORCED_TELEPORT_INTERVAL;
	private static int VEHICLE_UPDATES_BEFORE_TELEPORT;
	private ServerWorld world;
	private Entity entity;
	private int tickInterval;
	private boolean alwaysUpdateVelocity;
	private EntityTrackerEntry.TrackerPacketSender packetSender;
	private TrackedPosition trackedPos;
	private byte lastYaw;
	private byte lastPitch;
	private byte lastHeadYaw;
	private Vec3d velocity;
	private int trackingTick;
	private int updatesWithoutVehicle;
	private List<Entity> lastPassengers;
	private boolean hadVehicle;
	private boolean lastOnGround;
	private List<DataTracker.SerializedEntry<?>> changedEntries;
	public EntityTrackerEntry(ServerWorld world, Entity entity, int tickInterval, boolean alwaysUpdateVelocity, EntityTrackerEntry.TrackerPacketSender packetSender) { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	private void tickExperimentalMinecart(ExperimentalMinecartController controller, byte yaw, byte pitch, boolean changedAngles) { throw new UnsupportedOperationException(); }
	public void stopTracking(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void startTracking(ServerPlayerEntity player) { throw new UnsupportedOperationException(); }
	public void sendPackets(ServerPlayerEntity player, Consumer<Packet<ClientPlayPacketListener>> sender) { throw new UnsupportedOperationException(); }
	public Vec3d getPos() { throw new UnsupportedOperationException(); }
	public Vec3d getVelocity() { throw new UnsupportedOperationException(); }
	public float getPitch() { throw new UnsupportedOperationException(); }
	public float getYaw() { throw new UnsupportedOperationException(); }
	public float getHeadYaw() { throw new UnsupportedOperationException(); }
	private static void sendInBundles(ServerPlayerEntity player, List<Packet<? super ClientPlayPacketListener>> packets) { throw new UnsupportedOperationException(); }
	private void syncEntityData() { throw new UnsupportedOperationException(); }
	public interface TrackerPacketSender {
		void sendToListeners(Packet<? super ClientPlayPacketListener> packet);
		void sendToSelfAndListeners(Packet<? super ClientPlayPacketListener> packet);
		void sendToListenersIf(Packet<? super ClientPlayPacketListener> packet, Predicate<ServerPlayerEntity> predicate);
	}
	public EntityTrackerEntry() {}
}
