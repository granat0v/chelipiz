package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Objects;
import java.util.function.UnaryOperator;

public class GameEventRenamesFix extends DataFix {
	private String name;
	private TypeReference typeReference;
	private UnaryOperator<String> renamer;
	public GameEventRenamesFix(Schema outputSchema, String name, TypeReference typeReference, UnaryOperator<String> renamer) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public GameEventRenamesFix() {}
}
