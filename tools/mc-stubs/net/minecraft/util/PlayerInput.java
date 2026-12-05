package net.minecraft.util;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;

public record PlayerInput(boolean forward, boolean backward, boolean left, boolean right, boolean jump, boolean sneak, boolean sprint) {
	private static byte BIT_FORWARD;
	private static byte BIT_BACKWARD;
	private static byte BIT_LEFT;
	private static byte BIT_RIGHT;
	private static byte BIT_JUMP;
	private static byte BIT_SNEAK;
	private static byte BIT_SPRINT;
	public static PlayerInput DEFAULT;
	public static PacketCodec<PacketByteBuf, PlayerInput> PACKET_CODEC;
}
