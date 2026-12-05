package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;

public class CauldronRenameFix extends DataFix {
	private static String CAULDRON_ID;
	private static String WATER_CAULDRON_ID;
	private static String EMPTY_LEVEL;
	public CauldronRenameFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> rename(Dynamic<?> cauldronDynamic) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public CauldronRenameFix() {}
}
