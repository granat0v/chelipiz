package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;

public class AddFieldFix extends DataFix {
	private String description;
	private TypeReference typeReference;
	private String fieldName;
	private String[] copiedFields;
	private Function<Dynamic<?>, Dynamic<?>> defaultValueGetter;
	public AddFieldFix(Schema outputSchema, TypeReference typeReference, String fieldName, Function<Dynamic<?>, Dynamic<?>> defaultValueGetter, String... copiedFields) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fix(Dynamic<?> value, int index) { throw new UnsupportedOperationException(); }
	public AddFieldFix() {}
}
