package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;
import java.util.Objects;

public class EntityPufferfishRenameFix extends EntityRenameFix {
	public static Map<String, String> RENAMED_FISH;
	public EntityPufferfishRenameFix(Schema outputSchema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected String rename(String oldName) { throw new UnsupportedOperationException(); }
	public EntityPufferfishRenameFix() {}
}
