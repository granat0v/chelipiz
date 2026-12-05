package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.datafixer.TypeReferences;
import java.util.Optional;

public class ItemStackEnchantmentFix extends DataFix {
	private static Int2ObjectMap<String> ID_TO_ENCHANTMENTS_MAP;
	public ItemStackEnchantmentFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixEnchantments(Dynamic<?> tagDynamic) { throw new UnsupportedOperationException(); }
	private static Int2ObjectMap<String> buildIdToEnchantmentsMap() { throw new UnsupportedOperationException(); }
	public ItemStackEnchantmentFix() {}
}
