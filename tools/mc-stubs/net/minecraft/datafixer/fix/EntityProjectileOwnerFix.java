package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Arrays;
import java.util.function.Function;

public class EntityProjectileOwnerFix extends DataFix {
	public EntityProjectileOwnerFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Typed<?> fixEntities(Typed<?> entityTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> moveFlatOwnerMostLeastToArray(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private Dynamic<?> moveNestedOwnerMostLeastToArray(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private Dynamic<?> moveOwnerToArray(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private Dynamic<?> insertOwnerUuidArray(Dynamic<?> entity, long mostBits, long leastBits) { throw new UnsupportedOperationException(); }
	private static int[] makeUuidArray(long mostBits, long leastBits) { throw new UnsupportedOperationException(); }
	private Typed<?> applyFix(Typed<?> entityTyped, String entityId, Function<Dynamic<?>, Dynamic<?>> fixer) { throw new UnsupportedOperationException(); }
	public EntityProjectileOwnerFix() {}
}
