package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import org.jspecify.annotations.Nullable;
import java.util.Optional;

public abstract class ComponentFix extends DataFix {
	private String name;
	private String oldComponentId;
	private String newComponentId;
	public ComponentFix(Schema outputSchema, String name, String componentId) { throw new UnsupportedOperationException(); }
	public ComponentFix(Schema outputSchema, String name, String oldComponentId, String newComponentId) { throw new UnsupportedOperationException(); }
	public final TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	protected abstract <T>Dynamic<T> fixComponent(Dynamic<T> component);
	public ComponentFix() {}
}
