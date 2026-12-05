package net.minecraft.stat;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.Nullable;
import java.util.Objects;

public class Stat<T> extends ScoreboardCriterion {
	public static PacketCodec<RegistryByteBuf, Stat<?>> PACKET_CODEC;
	private StatFormatter formatter;
	private T value;
	private StatType<T> type;
	public Stat(StatType<T> type, T value, StatFormatter formatter) { throw new UnsupportedOperationException(); }
	public static <T>String buildName(StatType<T> type, T value) { throw new UnsupportedOperationException(); }
	private static String identifierToName(Identifier id) { throw new UnsupportedOperationException(); }
	public StatType<T> getType() { throw new UnsupportedOperationException(); }
	public T getValue() { throw new UnsupportedOperationException(); }
	public String format(int rawValue) { throw new UnsupportedOperationException(); }
	public boolean equals(Object other) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Stat() {}
}
