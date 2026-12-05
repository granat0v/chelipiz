package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class PointOfInterestRemoveFix extends PointOfInterestFix {
	private Predicate<String> keepPredicate;
	public PointOfInterestRemoveFix(Schema outputSchema, String name, Predicate<String> removePredicate) { throw new UnsupportedOperationException(); }
	protected <T>Stream<Dynamic<T>> update(Stream<Dynamic<T>> dynamics) { throw new UnsupportedOperationException(); }
	private <T>boolean shouldKeepRecord(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public PointOfInterestRemoveFix() {}
}
