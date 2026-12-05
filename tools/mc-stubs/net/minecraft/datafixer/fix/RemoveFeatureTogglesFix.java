package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveFeatureTogglesFix extends DataFix {
	private String name;
	private Set<String> featureToggleIds;
	public RemoveFeatureTogglesFix(Schema outputSchema, String name, Set<String> featureToggleIds) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private <T>Dynamic<T> removeFeatureToggles(Dynamic<T> dynamic) { throw new UnsupportedOperationException(); }
	public RemoveFeatureTogglesFix() {}
}
