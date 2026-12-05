package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.Function;
import java.util.stream.Stream;

public class PointOfInterestRenameFix extends PointOfInterestFix {
	private Function<String, String> renamer;
	public PointOfInterestRenameFix(Schema outputSchema, String name, Function<String, String> renamer) { throw new UnsupportedOperationException(); }
	protected <T>Stream<Dynamic<T>> update(Stream<Dynamic<T>> dynamics) { throw new UnsupportedOperationException(); }
	public PointOfInterestRenameFix() {}
}
