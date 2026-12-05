package net.minecraft.entity.player;

import com.mojang.serialization.Codec;
import net.minecraft.text.Text;
import net.minecraft.util.StringIdentifiable;

public enum PlayerModelPart implements StringIdentifiable {
	CAPE, JACKET, LEFT_SLEEVE, RIGHT_SLEEVE, LEFT_PANTS_LEG, RIGHT_PANTS_LEG, HAT;
	PlayerModelPart() {}
	public static Codec<PlayerModelPart> CODEC;
	private int id;
	private int bitFlag;
	private String name;
	private Text optionName;
	PlayerModelPart(int id, String name) { throw new UnsupportedOperationException(); }
	public int getBitFlag() { throw new UnsupportedOperationException(); }
	public int getId() { throw new UnsupportedOperationException(); }
	public String getName() { throw new UnsupportedOperationException(); }
	public Text getOptionName() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
