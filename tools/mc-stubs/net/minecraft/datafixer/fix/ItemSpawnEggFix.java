package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import org.jspecify.annotations.Nullable;
import java.util.Objects;
import java.util.Optional;

public class ItemSpawnEggFix extends DataFix {
	private static String[] DAMAGE_TO_ENTITY_IDS;
	public ItemSpawnEggFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static String[] buildDamageToEntityIds() { throw new UnsupportedOperationException(); }
	public ItemSpawnEggFix() {}
}
