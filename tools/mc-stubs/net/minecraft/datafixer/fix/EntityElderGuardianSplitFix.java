package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import java.util.Objects;

public class EntityElderGuardianSplitFix extends EntitySimpleTransformFix {
	public EntityElderGuardianSplitFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Pair<String, Dynamic<?>> transform(String choice, Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	public EntityElderGuardianSplitFix() {}
}
