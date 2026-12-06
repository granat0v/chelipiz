package net.minecraft.datafixer.fix;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.function.Supplier;

public class ThrownPotionSplitFix extends EntityTransformFix {
	private Supplier<ThrownPotionSplitFix.PotionItemFinder> potionItemFinderSupplier;
	public ThrownPotionSplitFix(Schema schema) { throw new UnsupportedOperationException(); }
	protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) { throw new UnsupportedOperationException(); }
	record PotionItemFinder(OpticFinder<?> itemFinder, OpticFinder<Pair<String, String>> itemIdFinder) {
		public String getItemId(Typed<?> typed) { throw new UnsupportedOperationException(); }
	}
	public ThrownPotionSplitFix() {}
}
