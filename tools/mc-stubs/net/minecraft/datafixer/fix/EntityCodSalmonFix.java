package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;

public class EntityCodSalmonFix extends EntityRenameFix {
	public static Map<String, String> ENTITIES;
	public static Map<String, String> SPAWN_EGGS;
	public EntityCodSalmonFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected String rename(String oldName) { throw new UnsupportedOperationException(); }
	public EntityCodSalmonFix() {}
}
