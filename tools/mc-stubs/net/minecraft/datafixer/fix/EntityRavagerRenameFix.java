package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.Objects;

public class EntityRavagerRenameFix extends EntityRenameFix {
	public static Map<String, String> ITEMS;
	public EntityRavagerRenameFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected String rename(String oldName) { throw new UnsupportedOperationException(); }
	public EntityRavagerRenameFix() {}
}
