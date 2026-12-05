package net.minecraft.item;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.function.ValueLists;
import java.util.function.IntFunction;

public enum ItemDisplayContext implements StringIdentifiable {
	NONE, THIRD_PERSON_LEFT_HAND, THIRD_PERSON_RIGHT_HAND, FIRST_PERSON_LEFT_HAND, FIRST_PERSON_RIGHT_HAND, HEAD, GUI, GROUND, FIXED, ON_SHELF;
	ItemDisplayContext() {}
	public static Codec<ItemDisplayContext> CODEC;
	public static IntFunction<ItemDisplayContext> FROM_INDEX;
	private byte index;
	private String name;
	ItemDisplayContext(int index, String name) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	public byte getIndex() { throw new UnsupportedOperationException(); }
	public boolean isFirstPerson() { throw new UnsupportedOperationException(); }
	public boolean isLeftHand() { throw new UnsupportedOperationException(); }
}
