package net.minecraft.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.crash.CrashReportSection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.util.math.MathHelper;
import java.util.Locale;

public interface WorldProperties {
	WorldProperties.SpawnPoint getSpawnPoint();
	long getTime();
	long getTimeOfDay();
	boolean isThundering();
	boolean isRaining();
	void setRaining(boolean raining);
	boolean isHardcore();
	Difficulty getDifficulty();
	boolean isDifficultyLocked();
	default void populateCrashReport(CrashReportSection reportSection, HeightLimitView world) { throw new UnsupportedOperationException(); }
	public record SpawnPoint(GlobalPos globalPos, float yaw, float pitch) {
		public static WorldProperties.SpawnPoint DEFAULT;
		public static MapCodec<WorldProperties.SpawnPoint> MAP_CODEC;
		public static Codec<WorldProperties.SpawnPoint> CODEC;
		public static PacketCodec<ByteBuf, WorldProperties.SpawnPoint> PACKET_CODEC;
		public static WorldProperties.SpawnPoint create(RegistryKey<World> dimension, BlockPos pos, float yaw, float pitch) { throw new UnsupportedOperationException(); }
		public RegistryKey<World> getDimension() { throw new UnsupportedOperationException(); }
		public BlockPos getPos() { throw new UnsupportedOperationException(); }
	}
}
