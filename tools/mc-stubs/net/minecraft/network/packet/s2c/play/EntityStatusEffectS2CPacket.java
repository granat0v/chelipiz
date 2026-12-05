package net.minecraft.network.packet.s2c.play;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.registry.entry.RegistryEntry;

public class EntityStatusEffectS2CPacket implements Packet<ClientPlayPacketListener> {
	public static PacketCodec<RegistryByteBuf, EntityStatusEffectS2CPacket> CODEC;
	private static int AMBIENT_MASK;
	private static int SHOW_PARTICLES_MASK;
	private static int SHOW_ICON_MASK;
	private static int KEEP_FADING_MASK;
	private int entityId;
	private RegistryEntry<StatusEffect> effectId;
	private int amplifier;
	private int duration;
	private byte flags;
	public EntityStatusEffectS2CPacket(int entityId, StatusEffectInstance effect, boolean keepFading) { throw new UnsupportedOperationException(); }
	public EntityStatusEffectS2CPacket(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(RegistryByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<EntityStatusEffectS2CPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ClientPlayPacketListener clientPlayPacketListener) { throw new UnsupportedOperationException(); }
	public int getEntityId() { throw new UnsupportedOperationException(); }
	public RegistryEntry<StatusEffect> getEffectId() { throw new UnsupportedOperationException(); }
	public int getAmplifier() { throw new UnsupportedOperationException(); }
	public int getDuration() { throw new UnsupportedOperationException(); }
	public boolean shouldShowParticles() { throw new UnsupportedOperationException(); }
	public boolean isAmbient() { throw new UnsupportedOperationException(); }
	public boolean shouldShowIcon() { throw new UnsupportedOperationException(); }
	public boolean keepFading() { throw new UnsupportedOperationException(); }
	public EntityStatusEffectS2CPacket() {}
}
