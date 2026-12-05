package net.minecraft.advancement;

import com.google.common.collect.Sets;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import net.minecraft.network.PacketByteBuf;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public record AdvancementRequirements(List<List<String>> requirements) {
	public static Codec<AdvancementRequirements> CODEC;
	public static AdvancementRequirements EMPTY;
	public void writeRequirements(PacketByteBuf buf) { throw new UnsupportedOperationException(); }
	public static AdvancementRequirements allOf(Collection<String> criteria) { throw new UnsupportedOperationException(); }
	public static AdvancementRequirements anyOf(Collection<String> criteria) { throw new UnsupportedOperationException(); }
	public int getLength() { throw new UnsupportedOperationException(); }
	public boolean matches(Predicate<String> predicate) { throw new UnsupportedOperationException(); }
	public int countMatches(Predicate<String> predicate) { throw new UnsupportedOperationException(); }
	private static boolean anyMatch(List<String> group, Predicate<String> predicate) { throw new UnsupportedOperationException(); }
	public DataResult<AdvancementRequirements> validate(Set<String> criteria) { throw new UnsupportedOperationException(); }
	public boolean isEmpty() { throw new UnsupportedOperationException(); }
	public String toString() { throw new UnsupportedOperationException(); }
	public Set<String> getNames() { throw new UnsupportedOperationException(); }
	public interface CriterionMerger {
		public static final CriterionMerger AND = null;
		public static final CriterionMerger OR = null;
		AdvancementRequirements create(Collection<String> requirements);
	}
}
