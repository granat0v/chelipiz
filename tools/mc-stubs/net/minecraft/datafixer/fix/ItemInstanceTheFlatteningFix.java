package net.minecraft.datafixer.fix;

import com.google.common.collect.Sets;
import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import org.jspecify.annotations.Nullable;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class ItemInstanceTheFlatteningFix extends DataFix {
	private static Map<String, String> FLATTENING_MAP;
	private static Set<String> ORIGINAL_ITEM_NAMES;
	private static Set<String> DAMAGEABLE_ITEMS;
	public ItemInstanceTheFlatteningFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public static String getItem(String originalName, int damage) { throw new UnsupportedOperationException(); }
	public ItemInstanceTheFlatteningFix() {}
}
