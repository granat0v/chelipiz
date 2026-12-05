package net.minecraft.network.packet.s2c.play;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class GameStateChangeS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, GameStateChangeS2CPacket> CODEC;
	public static GameStateChangeS2CPacket.Reason NO_RESPAWN_BLOCK;
	public static GameStateChangeS2CPacket.Reason RAIN_STARTED;
	public static GameStateChangeS2CPacket.Reason RAIN_STOPPED;
	public static GameStateChangeS2CPacket.Reason GAME_MODE_CHANGED;
	public static GameStateChangeS2CPacket.Reason GAME_WON;
	public static GameStateChangeS2CPacket.Reason DEMO_MESSAGE_SHOWN;
	public static GameStateChangeS2CPacket.Reason PROJECTILE_HIT_PLAYER;
	public static GameStateChangeS2CPacket.Reason RAIN_GRADIENT_CHANGED;
	public static GameStateChangeS2CPacket.Reason THUNDER_GRADIENT_CHANGED;
	public static GameStateChangeS2CPacket.Reason PUFFERFISH_STING;
	public static GameStateChangeS2CPacket.Reason ELDER_GUARDIAN_EFFECT;
	public static GameStateChangeS2CPacket.Reason IMMEDIATE_RESPAWN;
	public static GameStateChangeS2CPacket.Reason LIMITED_CRAFTING_TOGGLED;
	public static GameStateChangeS2CPacket.Reason INITIAL_CHUNKS_COMING;
	public static int DEMO_OPEN_SCREEN;
	public static int DEMO_MOVEMENT_HELP;
	public static int DEMO_JUMP_HELP;
	public static int DEMO_INVENTORY_HELP;
	public static int DEMO_EXPIRY_NOTICE;
	private GameStateChangeS2CPacket.Reason reason;
	private float value;
	public GameStateChangeS2CPacket(GameStateChangeS2CPacket.Reason reason, float value) { throw new UnsupportedOperationException(); }
	public GameStateChangeS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<GameStateChangeS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public GameStateChangeS2CPacket.Reason getReason() { throw new UnsupportedOperationException(); }
	public float getValue() { throw new UnsupportedOperationException(); }
	public static class Reason {
		static Int2ObjectMap<GameStateChangeS2CPacket.Reason> REASONS;
		public int id;
		public Reason(int id) { throw new UnsupportedOperationException(); }
		public Reason() {}
	}
	public GameStateChangeS2CPacket() {}
}
