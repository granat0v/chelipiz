package net.minecraft.network.packet.s2c.play;

import com.google.common.collect.Lists;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import java.util.List;

public class EntityEquipmentUpdateS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, EntityEquipmentUpdateS2CPacket> CODEC;
	private static byte MORE_ENTRIES_FLAG;
	private int entityId;
	private List<Pair<EquipmentSlot, ItemStack>> equipmentList;
	public EntityEquipmentUpdateS2CPacket(int entityId, List<Pair<EquipmentSlot, ItemStack>> equipmentList) { throw new UnsupportedOperationException(); }
	public EntityEquipmentUpdateS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntityEquipmentUpdateS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public List<Pair<EquipmentSlot, ItemStack>> getEquipmentList() { throw new UnsupportedOperationException(); }
	public EntityEquipmentUpdateS2CPacket() {}
}
