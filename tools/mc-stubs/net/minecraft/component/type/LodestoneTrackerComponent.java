package net.minecraft.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.world.poi.PointOfInterestTypes;
import java.util.Optional;

public record LodestoneTrackerComponent(Optional<GlobalPos> target, boolean tracked) {
	public static Codec<LodestoneTrackerComponent> CODEC;
	public static PacketCodec<ByteBuf, LodestoneTrackerComponent> PACKET_CODEC;
	public LodestoneTrackerComponent forWorld(ServerWorld world) { throw new UnsupportedOperationException(); }
}
