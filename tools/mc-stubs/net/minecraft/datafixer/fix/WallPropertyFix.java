package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.Set;

public class WallPropertyFix extends DataFix {
	private static Set<String> TARGET_BLOCK_IDS;
	public WallPropertyFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static String booleanToWallType(String value) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateWallValueReference(Dynamic<T> propertiesDynamic, String propertyName) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateWallProperties(Dynamic<T> blockStateDynamic) { throw new UnsupportedOperationException(); }
	public WallPropertyFix() {}
}
