package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.HashMap;

public class PointOfInterestReorganizationFix extends DataFix {
	public PointOfInterestReorganizationFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> reorganize(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public PointOfInterestReorganizationFix() {}
}
