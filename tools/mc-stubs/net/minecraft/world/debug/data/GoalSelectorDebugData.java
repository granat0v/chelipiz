package net.minecraft.world.debug.data;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import java.util.List;

public record GoalSelectorDebugData(List<GoalSelectorDebugData.Goal> goals) {
	public static PacketCodec<ByteBuf, GoalSelectorDebugData> PACKET_CODEC;
	public record Goal(int priority, boolean isRunning, String name) {
		public static PacketCodec<ByteBuf, Goal> PACKET_CODEC;
	}
}
