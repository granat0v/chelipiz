package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.Iterator;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.Predicate;

public enum AttributeModifierSlot implements StringIdentifiable, Iterable<EquipmentSlot> {
	ANY, MAINHAND, OFFHAND, HAND, FEET, LEGS, CHEST, HEAD, ARMOR, BODY, SADDLE;
	AttributeModifierSlot() {}
	public static IntFunction<AttributeModifierSlot> ID_TO_VALUE;
	public static Codec<AttributeModifierSlot> CODEC;
	public static PacketCodec<ByteBuf, AttributeModifierSlot> PACKET_CODEC;
	private int id;
	private String name;
	private Predicate<EquipmentSlot> slotPredicate;
	private List<EquipmentSlot> slots;
	AttributeModifierSlot(int id, String name, Predicate<EquipmentSlot> slotPredicate) { throw new UnsupportedOperationException(); }
	AttributeModifierSlot(int id, String name, EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public static AttributeModifierSlot forEquipmentSlot(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean matches(EquipmentSlot slot) { throw new UnsupportedOperationException(); }
	public List<EquipmentSlot> getSlots() { throw new UnsupportedOperationException(); }
	public Iterator<EquipmentSlot> iterator() { throw new UnsupportedOperationException(); }
}
