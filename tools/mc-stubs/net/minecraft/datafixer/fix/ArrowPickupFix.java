package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.function.Function;

public class ArrowPickupFix extends DataFix {
	public ArrowPickupFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Typed<?> update(Typed<?> typed) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> fixPickup(Dynamic<?> arrowData) { throw new UnsupportedOperationException(); }
	private Typed<?> updateEntity(Typed<?> typed, String choiceName, Function<Dynamic<?>, Dynamic<?>> updater) { throw new UnsupportedOperationException(); }
	public ArrowPickupFix() {}
}
