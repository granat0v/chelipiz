package net.minecraft.network.packet.c2s.play;

import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jspecify.annotations.Nullable;
import java.util.function.Function;

public class PlayerInteractEntityC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, PlayerInteractEntityC2SPacket> CODEC;
	private int entityId;
	private PlayerInteractEntityC2SPacket.InteractTypeHandler type;
	private boolean playerSneaking;
	static PlayerInteractEntityC2SPacket.InteractTypeHandler ATTACK;
	public PlayerInteractEntityC2SPacket(int entityId, boolean playerSneaking, PlayerInteractEntityC2SPacket.InteractTypeHandler type) { throw new UnsupportedOperationException(); }
	public static PlayerInteractEntityC2SPacket attack(Entity entity, boolean playerSneaking) { throw new UnsupportedOperationException(); }
	public static PlayerInteractEntityC2SPacket interact(Entity entity, boolean playerSneaking, Hand hand) { throw new UnsupportedOperationException(); }
	public static PlayerInteractEntityC2SPacket interactAt(Entity entity, boolean playerSneaking, Hand hand, Vec3d pos) { throw new UnsupportedOperationException(); }
	public PlayerInteractEntityC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<PlayerInteractEntityC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Entity getEntity(ServerWorld world) { throw new UnsupportedOperationException(); }
	public boolean isPlayerSneaking() { throw new UnsupportedOperationException(); }
	public boolean canInteractWithEntityIn(ServerPlayerEntity player, Box box, double additionalRange) { throw new UnsupportedOperationException(); }
	public void handle(PlayerInteractEntityC2SPacket.Handler handler) { throw new UnsupportedOperationException(); }
	public interface Handler {
		void interact(Hand hand);
		void interactAt(Hand hand, Vec3d pos);
		void attack();
	}
	static class InteractAtHandler implements PlayerInteractEntityC2SPacket.InteractTypeHandler {
		private Hand hand;
		private Vec3d pos;
		public InteractAtHandler(Hand hand, Vec3d pos) { throw new UnsupportedOperationException(); }
		public InteractAtHandler(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PlayerInteractEntityC2SPacket.InteractType getType() { throw new UnsupportedOperationException(); }
		public void handle(PlayerInteractEntityC2SPacket.Handler handler) { throw new UnsupportedOperationException(); }
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public InteractAtHandler() {}
	}
	static class InteractHandler implements PlayerInteractEntityC2SPacket.InteractTypeHandler {
		private Hand hand;
		public InteractHandler(Hand hand) { throw new UnsupportedOperationException(); }
		public InteractHandler(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public PlayerInteractEntityC2SPacket.InteractType getType() { throw new UnsupportedOperationException(); }
		public void handle(PlayerInteractEntityC2SPacket.Handler handler) { throw new UnsupportedOperationException(); }
		public void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
		public InteractHandler() {}
	}
	enum InteractType {
		INTERACT, ATTACK, INTERACT_AT;
		InteractType() {}
		public Function<PacketByteBuf, PlayerInteractEntityC2SPacket.InteractTypeHandler> handlerGetter;
		InteractType(Function<PacketByteBuf, PlayerInteractEntityC2SPacket.InteractTypeHandler> handlerGetter) { throw new UnsupportedOperationException(); }
	}
	interface InteractTypeHandler {
		PlayerInteractEntityC2SPacket.InteractType getType();
		void handle(PlayerInteractEntityC2SPacket.Handler handler);
		void write(PacketByteBuf buf);
	}
	public PlayerInteractEntityC2SPacket() {}
}
