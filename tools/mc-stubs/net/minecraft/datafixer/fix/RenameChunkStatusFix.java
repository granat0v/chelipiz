package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Optional;
import java.util.function.UnaryOperator;

public class RenameChunkStatusFix extends DataFix {
	private String name;
	private UnaryOperator<String> mapper;
	public RenameChunkStatusFix(Schema outputSchema, String name, UnaryOperator<String> mapper) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> updateStatus(Dynamic<T> status) { throw new UnsupportedOperationException(); }
	public RenameChunkStatusFix() {}
}
