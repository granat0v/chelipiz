package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import java.util.Objects;

public class EntityCatSplitFix extends EntitySimpleTransformFix {
	private static int OCELOT_CAT_TYPE_MIN;
	private static int OCELOT_CAT_TYPE_MAX;
	public EntityCatSplitFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Pair<String, Dynamic<?>> transform(String choice, Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	public EntityCatSplitFix() {}
}
