package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Objects;
import java.util.function.Function;

public abstract class ItemNameFix extends DataFix {
	private String name;
	public ItemNameFix(Schema outputSchema, String name) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	protected abstract String rename(String input);
	public static DataFix create(Schema outputSchema, String name, Function<String, String> rename) { throw new UnsupportedOperationException(); }
	public ItemNameFix() {}
}
