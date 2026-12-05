package net.minecraft.network.packet.s2c.play;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;

public enum PositionFlag {
	X, Y, Z, Y_ROT, X_ROT, DELTA_X, DELTA_Y, DELTA_Z, ROTATE_DELTA;
	PositionFlag() {}
	public static Set<PositionFlag> VALUES;
	public static Set<PositionFlag> ROT;
	public static Set<PositionFlag> DELTA;
	public static PacketCodec<ByteBuf, Set<PositionFlag>> PACKET_CODEC;
	private int shift;
	public static Set<PositionFlag> combine(Set<PositionFlag>... sets) { throw new UnsupportedOperationException(); }
	public static Set<PositionFlag> ofRot(boolean yRot, boolean xRot) { throw new UnsupportedOperationException(); }
	public static Set<PositionFlag> ofPos(boolean x, boolean y, boolean z) { throw new UnsupportedOperationException(); }
	public static Set<PositionFlag> ofDeltaPos(boolean x, boolean y, boolean z) { throw new UnsupportedOperationException(); }
	PositionFlag(int shift) { throw new UnsupportedOperationException(); }
	private int getMask() { throw new UnsupportedOperationException(); }
	private boolean isSet(int mask) { throw new UnsupportedOperationException(); }
	public static Set<PositionFlag> getFlags(int mask) { throw new UnsupportedOperationException(); }
	public static int getBitfield(Set<PositionFlag> flags) { throw new UnsupportedOperationException(); }
}
