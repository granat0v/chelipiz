package net.minecraft.world.poi;

import net.minecraft.block.BlockState;
import net.minecraft.registry.entry.RegistryEntry;
import java.util.Set;
import java.util.function.Predicate;

public record PointOfInterestType(Set<BlockState> blockStates, int ticketCount, int searchDistance) {
	public static Predicate<RegistryEntry<PointOfInterestType>> NONE;
	public boolean contains(BlockState state) { throw new UnsupportedOperationException(); }
}
