package net.minecraft.util.math;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import java.util.Iterator;

public record ImmutableBlockBox(BlockPos min, BlockPos max) implements Iterable<BlockPos> {
	public static PacketCodec<ByteBuf, ImmutableBlockBox> PACKET_CODEC;
	public static ImmutableBlockBox of(BlockPos pos) { throw new UnsupportedOperationException(); }
	public static ImmutableBlockBox of(BlockPos first, BlockPos second) { throw new UnsupportedOperationException(); }
	public ImmutableBlockBox encompass(BlockPos pos) { throw new UnsupportedOperationException(); }
	public boolean isSingleBlock() { throw new UnsupportedOperationException(); }
	public boolean includes(BlockPos pos) { throw new UnsupportedOperationException(); }
	public Box enclosingBox() { throw new UnsupportedOperationException(); }
	public Iterator<BlockPos> iterator() { throw new UnsupportedOperationException(); }
	public int getBlockCountX() { throw new UnsupportedOperationException(); }
	public int getBlockCountY() { throw new UnsupportedOperationException(); }
	public int getBlockCountZ() { throw new UnsupportedOperationException(); }
	public ImmutableBlockBox expand(Direction direction, int offset) { throw new UnsupportedOperationException(); }
	public ImmutableBlockBox move(Direction direction, int offset) { throw new UnsupportedOperationException(); }
	public ImmutableBlockBox move(Vec3i offset) { throw new UnsupportedOperationException(); }
}
