package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import java.util.Objects;

public class EntityHorseSplitFix extends EntityTransformFix {
	public EntityHorseSplitFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) { throw new UnsupportedOperationException(); }
	public EntityHorseSplitFix() {}
}
