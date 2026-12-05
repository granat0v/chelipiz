package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.List;

public class AttributeIdPrefixFix extends AttributeRenameFix {
	private static List<String> LEGACY_PREFIXES;
	public AttributeIdPrefixFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	private static String removePrefix(String id) { throw new UnsupportedOperationException(); }
	public AttributeIdPrefixFix() {}
}
