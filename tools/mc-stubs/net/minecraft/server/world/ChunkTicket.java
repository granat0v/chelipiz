package net.minecraft.server.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.Registries;
import net.minecraft.util.Util;
import net.minecraft.util.dynamic.Codecs;

public class ChunkTicket {
	public static MapCodec<ChunkTicket> CODEC;
	private ChunkTicketType type;
	private int level;
	private long ticksLeft;
	public ChunkTicket(ChunkTicketType type, int level) { throw new UnsupportedOperationException(); }
	public ChunkTicket(ChunkTicketType type, int level, long ticksLeft) { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public ChunkTicketType getType() { throw new UnsupportedOperationException(); }
	public int getLevel() { throw new UnsupportedOperationException(); }
	public void refreshExpiry() { throw new UnsupportedOperationException(); }
	public void tick() { throw new UnsupportedOperationException(); }
	public boolean isExpired() { throw new UnsupportedOperationException(); }
	public ChunkTicket() {}
}
