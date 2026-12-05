package net.minecraft.world.block;

import com.google.common.annotations.VisibleForTesting;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Util;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.random.Random;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class WireOrientation {
	public static PacketCodec<ByteBuf, WireOrientation> PACKET_CODEC;
	private static WireOrientation[] VALUES;
	private Direction up;
	private Direction front;
	private Direction right;
	private WireOrientation.SideBias sideBias;
	private int ordinal;
	private List<Direction> directionsByPriority;
	private List<Direction> horizontalDirections;
	private List<Direction> verticalDirections;
	private Map<Direction, WireOrientation> siblingsByFront;
	private Map<Direction, WireOrientation> siblingsByUp;
	private Map<WireOrientation.SideBias, WireOrientation> siblingsBySideBias;
	public WireOrientation(Direction up, Direction front, WireOrientation.SideBias sideBias) { throw new UnsupportedOperationException(); }
	public static WireOrientation of(Direction up, Direction front, WireOrientation.SideBias sideBias) { throw new UnsupportedOperationException(); }
	public WireOrientation withUp(Direction direction) { throw new UnsupportedOperationException(); }
	public WireOrientation withFront(Direction direction) { throw new UnsupportedOperationException(); }
	public WireOrientation withFrontIfNotUp(Direction direction) { throw new UnsupportedOperationException(); }
	public WireOrientation withFrontAndSideBias(Direction direction) { throw new UnsupportedOperationException(); }
	public WireOrientation withSideBias(WireOrientation.SideBias sideBias) { throw new UnsupportedOperationException(); }
	public WireOrientation withOppositeSideBias() { throw new UnsupportedOperationException(); }
	public Direction getFront() { throw new UnsupportedOperationException(); }
	public Direction getUp() { throw new UnsupportedOperationException(); }
	public Direction getRight() { throw new UnsupportedOperationException(); }
	public WireOrientation.SideBias getSideBias() { throw new UnsupportedOperationException(); }
	public List<Direction> getDirectionsByPriority() { throw new UnsupportedOperationException(); }
	public List<Direction> getHorizontalDirections() { throw new UnsupportedOperationException(); }
	public List<Direction> getVerticalDirections() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public int ordinal() { throw new UnsupportedOperationException(); }
	public static WireOrientation fromOrdinal(int ordinal) { throw new UnsupportedOperationException(); }
	public static WireOrientation random(Random random) { throw new UnsupportedOperationException(); }
	private static WireOrientation initializeValuesArray(WireOrientation prime, WireOrientation[] valuesOut) { throw new UnsupportedOperationException(); }
	protected static int ordinalFromComponents(Direction up, Direction front, WireOrientation.SideBias sideBias) { throw new UnsupportedOperationException(); }
	public enum SideBias {
		LEFT, RIGHT;
		SideBias() {}
		private String name;
		SideBias(String name) { throw new UnsupportedOperationException(); }
		public WireOrientation.SideBias opposite() { throw new UnsupportedOperationException(); }
		public String toString() { throw new UnsupportedOperationException(); }
	}
	public WireOrientation() {}
}
