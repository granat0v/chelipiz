package net.minecraft.datafixer.fix;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Sets;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.OptionalDynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class StructureFeatureChildrenPoolElementFix extends DataFix {
	private static Pattern ARRAY_INDEX_PATTERN;
	private static Set<String> TARGET_CHILDREN_IDS;
	private static Set<String> TARGET_FEATURES;
	public StructureFeatureChildrenPoolElementFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateStructureFeature(Dynamic<T> structureFeature) { throw new UnsupportedOperationException(); }
	private static <T>Dynamic<T> updateChildren(Dynamic<T> children) { throw new UnsupportedOperationException(); }
	private static Stream<? extends Dynamic<?>> mapChildren(Stream<? extends Dynamic<?>> children) { throw new UnsupportedOperationException(); }
	private static <T>OptionalDynamic<T> findValueAt(Dynamic<T> root, String... pathParts) { throw new UnsupportedOperationException(); }
	protected static Dynamic<?> updatePoolElementFeature(Dynamic<?> feature) { throw new UnsupportedOperationException(); }
	private static Optional<String> updateFeature(String type, String name, String stateProviderType, String stateProviderStateName, String stateProviderFirstEntryName, String foliagePlacerType, String leavesProviderStateName) { throw new UnsupportedOperationException(); }
	public StructureFeatureChildrenPoolElementFix() {}
}
