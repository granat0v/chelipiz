package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import java.util.Map;

public class EntityTheRenameningBlockFix extends EntityRenameFix {
	private static String BRED_PREFIX;
	public static Map<String, String> ENTITIES;
	public static Map<String, String> BLOCKS;
	public static Map<String, String> ITEMS;
	public EntityTheRenameningBlockFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected String rename(String oldName) { throw new UnsupportedOperationException(); }
	public EntityTheRenameningBlockFix() {}
}
