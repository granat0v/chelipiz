package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Either;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.datafixers.util.Unit;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class EquipmentFormatFix extends DataFix {
	public EquipmentFormatFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <ItemStackOld, ItemStackNew>TypeRewriteRule buildEquipmentRewriteRule(Type<ItemStackOld> inputItemType, Type<ItemStackNew> outputItemType, OpticFinder<?> idFinder) { throw new UnsupportedOperationException(); }
	private static boolean areAllSlotsEmpty(Either<?, Unit>... slots) { throw new UnsupportedOperationException(); }
	private static <ItemStack>Either<ItemStack, Unit> getEquipmentSlotItem(int slotIndex, List<ItemStack> items, Predicate<ItemStack> isEmptyItem) { throw new UnsupportedOperationException(); }
	public EquipmentFormatFix() {}
}
