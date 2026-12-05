package net.minecraft.network.packet.c2s.play;

import net.minecraft.block.entity.StructureBlockBlockEntity;
import net.minecraft.block.enums.StructureBlockMode;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.listener.ServerPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.PacketType;
import net.minecraft.network.packet.PlayPackets;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;

public class UpdateStructureBlockC2SPacket implements Packet<ServerPlayPacketListener> {
	public static PacketCodec<PacketByteBuf, UpdateStructureBlockC2SPacket> CODEC;
	private static int IGNORE_ENTITIES_MASK;
	private static int SHOW_AIR_MASK;
	private static int SHOW_BOUNDING_BOX_MASK;
	private static int STRICT_MASK;
	private BlockPos pos;
	private StructureBlockBlockEntity.Action action;
	private StructureBlockMode mode;
	private String templateName;
	private BlockPos offset;
	private Vec3i size;
	private BlockMirror mirror;
	private BlockRotation rotation;
	private String metadata;
	private boolean ignoreEntities;
	private boolean strict;
	private boolean showAir;
	private boolean showBoundingBox;
	private float integrity;
	private long seed;
	public UpdateStructureBlockC2SPacket(BlockPos pos, StructureBlockBlockEntity.Action action, StructureBlockMode mode, String templateName, BlockPos offset, Vec3i size, BlockMirror mirror, BlockRotation rotation, String metadata, boolean ignoreEntities, boolean strict, boolean showAir, boolean showBoundingBox, float integrity, long seed) { throw new UnsupportedOperationException(); }
	public UpdateStructureBlockC2SPacket(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	private void write(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public PacketType<UpdateStructureBlockC2SPacket> getPacketType() { throw new UnsupportedOperationException(); }
	public void apply(ServerPlayPacketListener serverPlayPacketListener) { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public StructureBlockBlockEntity.Action getAction() { throw new UnsupportedOperationException(); }
	public StructureBlockMode getMode() { throw new UnsupportedOperationException(); }
	public String getTemplateName() { throw new UnsupportedOperationException(); }
	public BlockPos getOffset() { throw new UnsupportedOperationException(); }
	public Vec3i getSize() { throw new UnsupportedOperationException(); }
	public BlockMirror getMirror() { throw new UnsupportedOperationException(); }
	public BlockRotation getRotation() { throw new UnsupportedOperationException(); }
	public String getMetadata() { throw new UnsupportedOperationException(); }
	public boolean shouldIgnoreEntities() { throw new UnsupportedOperationException(); }
	public boolean isStrict() { throw new UnsupportedOperationException(); }
	public boolean shouldShowAir() { throw new UnsupportedOperationException(); }
	public boolean shouldShowBoundingBox() { throw new UnsupportedOperationException(); }
	public float getIntegrity() { throw new UnsupportedOperationException(); }
	public long getSeed() { throw new UnsupportedOperationException(); }
	public UpdateStructureBlockC2SPacket() {}
}
