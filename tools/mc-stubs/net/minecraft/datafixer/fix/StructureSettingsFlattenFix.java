package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;

public class StructureSettingsFlattenFix extends DataFix {
	public StructureSettingsFlattenFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Pair<Dynamic<?>, Dynamic<?>> fixDimensionEntry(Pair<Dynamic<?>, Dynamic<?>> dimensionEntry) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixStructures(Dynamic<?> structureSettingsDynamic) { throw new UnsupportedOperationException(); }
	public StructureSettingsFlattenFix() {}
}
