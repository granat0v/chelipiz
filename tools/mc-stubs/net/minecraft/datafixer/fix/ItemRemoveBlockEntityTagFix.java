package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.util.Util;
import java.util.Optional;
import java.util.Set;

public class ItemRemoveBlockEntityTagFix extends DataFix {
	private Set<String> itemIds;
	public ItemRemoveBlockEntityTagFix(Schema outputSchema, Set<String> itemIds) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Typed<?> removeBlockEntityTag(Typed<?> typed, OpticFinder<?> opticFinder, OpticFinder<String> opticFinder2, String string) { throw new UnsupportedOperationException(); }
	public ItemRemoveBlockEntityTagFix() {}
}
