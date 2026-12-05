package net.minecraft.network.packet.s2c.play;

import com.google.common.collect.Lists;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class EntityAttributesS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, EntityAttributesS2CPacket> CODEC;
	private int entityId;
	private List<EntityAttributesS2CPacket.Entry> entries;
	public EntityAttributesS2CPacket(int entityId, Collection<EntityAttributeInstance> attributes) { throw new UnsupportedOperationException(); }
	public EntityAttributesS2CPacket(int entityId, List<EntityAttributesS2CPacket.Entry> attributes) { throw new UnsupportedOperationException(); }
	public PacketType<EntityAttributesS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public List<EntityAttributesS2CPacket.Entry> getEntries() { throw new UnsupportedOperationException(); }
	public record Entry(RegistryEntry<EntityAttribute> attribute, double base, Collection<EntityAttributeModifier> modifiers) {
		public static PacketCodec<ByteBuf, EntityAttributeModifier> MODIFIER_CODEC;
		public static PacketCodec<RegistryByteBuf, EntityAttributesS2CPacket.Entry> CODEC;
	}
	public EntityAttributesS2CPacket() {}
}
