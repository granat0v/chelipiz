package net.minecraft.util;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.dynamic.Codecs;
import net.minecraft.util.function.ValueLists;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.DirectionTransformation;
import net.minecraft.util.math.random.Random;
import java.util.List;
import java.util.function.IntFunction;

public enum BlockRotation implements StringIdentifiable {
	NONE, CLOCKWISE_90, CLOCKWISE_180, COUNTERCLOCKWISE_90;
	BlockRotation() {}
	public static IntFunction<BlockRotation> INDEX_MAPPER;
	public static Codec<BlockRotation> CODEC;
	public static PacketCodec<ByteBuf, BlockRotation> PACKET_CODEC;
	public static Codec<BlockRotation> ENUM_NAME_CODEC;
	private int index;
	private String id;
	private DirectionTransformation directionTransformation;
	BlockRotation(int index, String id, DirectionTransformation directionTransformation) { throw new UnsupportedOperationException(); }
	public BlockRotation rotate(BlockRotation rotation) { throw new UnsupportedOperationException(); }
	public DirectionTransformation getDirectionTransformation() { throw new UnsupportedOperationException(); }
	public Direction rotate(Direction direction) { throw new UnsupportedOperationException(); }
	public int rotate(int rotation, int fullTurn) { throw new UnsupportedOperationException(); }
	public static BlockRotation random(Random random) { throw new UnsupportedOperationException(); }
	public static List<BlockRotation> randomRotationOrder(Random random) { throw new UnsupportedOperationException(); }
	public String asString() { throw new UnsupportedOperationException(); }
	private int getIndex() { throw new UnsupportedOperationException(); }
}
