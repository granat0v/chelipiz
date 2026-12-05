package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Map;
import java.util.Map.Entry;

public class RenameEntityNbtKeyFix extends ChoiceFix {
	private Map<String, String> oldToNewKeyNames;
	public RenameEntityNbtKeyFix(Schema outputSchema, String name, String entityId, Map<String, String> oldToNewKeyNames) { throw new UnsupportedOperationException(); }
	public Dynamic<?> fix(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	public RenameEntityNbtKeyFix() {}
}
