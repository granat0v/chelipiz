package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Objects;

public class BlockNameFlatteningFix extends DataFix {
	public BlockNameFlatteningFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public BlockNameFlatteningFix() {}
}
