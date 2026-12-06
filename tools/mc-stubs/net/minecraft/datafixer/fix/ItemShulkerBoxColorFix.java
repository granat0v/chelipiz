package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import java.util.Objects;
import java.util.Optional;

public class ItemShulkerBoxColorFix extends DataFix {
	public static String[] COLORED_SHULKER_BOX_IDS;
	public ItemShulkerBoxColorFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public ItemShulkerBoxColorFix() {}
}
