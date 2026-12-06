package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.TaggedChoice.TaggedChoiceType;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.DynamicOps;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import java.util.Locale;
import java.util.function.Function;

public abstract class EntityTransformFix extends DataFix {
	protected String name;
	public EntityTransformFix(String name, Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <A>Typed<A> makeTyped(Object value, DynamicOps<?> dynamicOps, Type<A> type) { throw new UnsupportedOperationException(); }
	protected abstract Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped);
	public EntityTransformFix() {}
}
