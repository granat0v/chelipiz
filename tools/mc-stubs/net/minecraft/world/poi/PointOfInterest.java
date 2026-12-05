package net.minecraft.world.poi;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.entry.RegistryFixedCodec;
import net.minecraft.util.annotation.Debug;
import net.minecraft.util.math.BlockPos;
import java.util.Objects;

public class PointOfInterest {
	private BlockPos pos;
	private RegistryEntry<PointOfInterestType> type;
	private int freeTickets;
	private Runnable updateListener;
	public PointOfInterest(BlockPos pos, RegistryEntry<PointOfInterestType> type, int freeTickets, Runnable updateListener) { throw new UnsupportedOperationException(); }
	public PointOfInterest(BlockPos pos, RegistryEntry<PointOfInterestType> type, Runnable updateListener) { throw new UnsupportedOperationException(); }
	public Serialized toSerialized() { throw new UnsupportedOperationException(); }
	public int getFreeTickets() { throw new UnsupportedOperationException(); }
	protected boolean reserveTicket() { throw new UnsupportedOperationException(); }
	protected boolean releaseTicket() { throw new UnsupportedOperationException(); }
	public boolean hasSpace() { throw new UnsupportedOperationException(); }
	public boolean isOccupied() { throw new UnsupportedOperationException(); }
	public BlockPos getPos() { throw new UnsupportedOperationException(); }
	public RegistryEntry<PointOfInterestType> getType() { throw new UnsupportedOperationException(); }
	public boolean equals(Object o) { throw new UnsupportedOperationException(); }
	public int hashCode() { throw new UnsupportedOperationException(); }
	public record Serialized(BlockPos pos, RegistryEntry<PointOfInterestType> poiType, int freeTickets) {
		public static Codec<Serialized> CODEC;
		public PointOfInterest toPointOfInterest(Runnable updateListener) { throw new UnsupportedOperationException(); }
	}
	public PointOfInterest() {}
}
