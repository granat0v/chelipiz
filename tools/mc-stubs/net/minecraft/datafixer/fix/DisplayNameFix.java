package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DSL.TypeReference;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.datafixer.TypeReferences;

public class DisplayNameFix extends DataFix {
	private String name;
	private TypeReference typeReference;
	public DisplayNameFix(Schema outputSchema, String name, TypeReference typeReference) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public DisplayNameFix() {}
}
