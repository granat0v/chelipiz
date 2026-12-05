package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.datafixer.schema.IdentifierNormalizingSchema;
import net.minecraft.util.Util;
import java.util.Optional;
import java.util.Set;

public class BlockEntityCustomNameToTextFix extends DataFix {
	private static Set<String> NAMEABLE_BLOCK_ENTITY_IDS;
	public BlockEntityCustomNameToTextFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public static <T>Dynamic<T> fixCustomName(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public BlockEntityCustomNameToTextFix() {}
}
