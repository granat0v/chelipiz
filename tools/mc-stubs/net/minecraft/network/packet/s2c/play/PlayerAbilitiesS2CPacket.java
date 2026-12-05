package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;

public class PlayerAbilitiesS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, PlayerAbilitiesS2CPacket> CODEC;
	private static int INVULNERABLE_MASK;
	private static int FLYING_MASK;
	private static int ALLOW_FLYING_MASK;
	private static int CREATIVE_MODE_MASK;
	private boolean invulnerable;
	private boolean flying;
	private boolean allowFlying;
	private boolean creativeMode;
	private float flySpeed;
	private float walkSpeed;
	public PlayerAbilitiesS2CPacket(PlayerAbilities abilities) { throw new UnsupportedOperationException(); }
	public PlayerAbilitiesS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<PlayerAbilitiesS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public boolean isInvulnerable() { throw new UnsupportedOperationException(); }
	public boolean isFlying() { throw new UnsupportedOperationException(); }
	public boolean allowFlying() { throw new UnsupportedOperationException(); }
	public boolean isCreativeMode() { throw new UnsupportedOperationException(); }
	public float getFlySpeed() { throw new UnsupportedOperationException(); }
	public float getWalkSpeed() { throw new UnsupportedOperationException(); }
	public PlayerAbilitiesS2CPacket() {}
}
