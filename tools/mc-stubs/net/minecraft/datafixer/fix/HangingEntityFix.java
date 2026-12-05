package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class HangingEntityFix extends DataFix {
	private static int[][] DIRECTION_OFFSETS;
	public HangingEntityFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixDecorationPosition(Dynamic<?> entity, boolean isPainting, boolean isItemFrame) { throw new UnsupportedOperationException(); }
	public HangingEntityFix() {}
}
