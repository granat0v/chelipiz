package net.minecraft.network.packet.s2c.play;

import com.google.common.collect.Sets;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.Identifier;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AdvancementUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, AdvancementUpdateS2CPacket> CODEC;
	private boolean clearCurrent;
	private List<AdvancementEntry> toEarn;
	private Set<Identifier> toRemove;
	private Map<Identifier, AdvancementProgress> toSetProgress;
	private boolean showToast;
	public AdvancementUpdateS2CPacket(boolean clearCurrent, Collection<AdvancementEntry> toEarn, Set<Identifier> toRemove, Map<Identifier, AdvancementProgress> toSetProgress, boolean showToast) { throw new UnsupportedOperationException(); }
	public AdvancementUpdateS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<AdvancementUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public List<AdvancementEntry> getAdvancementsToEarn() { throw new UnsupportedOperationException(); }
	public Set<Identifier> getAdvancementIdsToRemove() { throw new UnsupportedOperationException(); }
	public Map<Identifier, AdvancementProgress> getAdvancementsToProgress() { throw new UnsupportedOperationException(); }
	public boolean shouldClearCurrent() { throw new UnsupportedOperationException(); }
	public boolean shouldShowToast() { throw new UnsupportedOperationException(); }
	public AdvancementUpdateS2CPacket() {}
}
