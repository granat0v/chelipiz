package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class IglooMetadataRemovalFix extends DataFix {
	public IglooMetadataRemovalFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> removeMetadata(Dynamic<T> structureFeature) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> removeIgloos(Dynamic<T> children) { throw new UnsupportedOperationException(); }
	private static boolean isIgloo(Dynamic<?> child) { throw new UnsupportedOperationException(); }
	public IglooMetadataRemovalFix() {}
}
