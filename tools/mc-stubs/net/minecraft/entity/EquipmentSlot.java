package net.minecraft.entity;

import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.List;
import java.util.function.IntFunction;

public enum EquipmentSlot implements StringIdentifiable {
	MAINHAND, OFFHAND, FEET, LEGS, CHEST, HEAD, BODY, SADDLE;
	EquipmentSlot() {}
	public static int NO_MAX_COUNT;
	public static List<EquipmentSlot> VALUES;
	public static IntFunction<EquipmentSlot> FROM_INDEX;
	public static StringIdentifiable.EnumCodec<EquipmentSlot> CODEC;
	public static PacketCodec<ByteBuf, EquipmentSlot> PACKET_CODEC;
	private EquipmentSlot.Type type;
	private int entityId;
	private int maxCount;
	private int index;
	private String name;
	EquipmentSlot(EquipmentSlot.Type type, int entityId, int maxCount, int index, String name) { throw new UnsupportedOperationException(); }
	EquipmentSlot(EquipmentSlot.Type type, int entityId, int index, String name) { throw new UnsupportedOperationException(); }
	public EquipmentSlot.Type getType() { throw new UnsupportedOperationException(); }
	public int getEntitySlotId() { throw new UnsupportedOperationException(); }
	public int getOffsetEntitySlotId(int offset) { throw new UnsupportedOperationException(); }
	public ItemStack split(ItemStack stack) { throw new UnsupportedOperationException(); }
	public int getIndex() { throw new UnsupportedOperationException(); }
	public int getOffsetIndex(int offset) { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public boolean isArmorSlot() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public boolean increasesDroppedExperience() { throw new UnsupportedOperationException(); }
	public static EquipmentSlot byName(String name) { throw new UnsupportedOperationException(); }
	public enum Type {
		HAND, HUMANOID_ARMOR, ANIMAL_ARMOR, SADDLE;
	}
}
