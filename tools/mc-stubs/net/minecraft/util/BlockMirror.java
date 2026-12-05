package net.minecraft.util;

import com.mojang.serialization.Codec;
import net.minecraft.text.Text;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.DirectionTransformation;

public enum BlockMirror implements StringIdentifiable {
	NONE, LEFT_RIGHT, FRONT_BACK;
	BlockMirror() {}
	public static Codec<BlockMirror> CODEC;
	public static Codec<BlockMirror> ENUM_NAME_CODEC;
	private String id;
	private Text name;
	private DirectionTransformation directionTransformation;
	BlockMirror(String id, DirectionTransformation directionTransformation) { throw new UnsupportedOperationException(); }
	public int mirror(int rotation, int fullTurn) { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation(Direction direction) { throw new UnsupportedOperationException(); }
	public Direction apply(Direction direction) { throw new UnsupportedOperationException(); }
	public DirectionTransformation getDirectionTransformation() { throw new UnsupportedOperationException(); }
	public Text getName() { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
}
