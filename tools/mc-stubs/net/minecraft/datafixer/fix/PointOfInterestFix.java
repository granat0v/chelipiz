package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Objects;
import java.util.stream.Stream;

public abstract class PointOfInterestFix extends DataFix {
	private String name;
	public PointOfInterestFix(Schema outputSchema, String name) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixSections(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixRecords(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> fixRecord(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	protected abstract <T>Stream<Dynamic<T>> update(Stream<Dynamic<T>> dynamics);
	public PointOfInterestFix() {}
}
