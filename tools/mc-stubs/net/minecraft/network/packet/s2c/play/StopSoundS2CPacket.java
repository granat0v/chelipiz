package net.minecraft.network.packet.s2c.play;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;

public class StopSoundS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, StopSoundS2CPacket> CODEC;
	private static int CATEGORY_MASK;
	private static int SOUND_ID_MASK;
	private Identifier soundId;
	private SoundCategory category;
	public StopSoundS2CPacket(Identifier soundId, SoundCategory category) { throw new UnsupportedOperationException(); }
	public StopSoundS2CPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<StopSoundS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public Identifier getSoundId() { throw new UnsupportedOperationException(); }
	public SoundCategory getCategory() { throw new UnsupportedOperationException(); }
	public StopSoundS2CPacket() {}
}
