package net.minecraft.datafixer.fix;

import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Map;

public class JigsawRotationFix extends BlockPropertyRenameFix {
	private static Map<String, String> ORIENTATION_UPDATES;
	public JigsawRotationFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected boolean shouldFix(String id) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> fix(String id, Dynamic<T> properties) { throw new UnsupportedOperationException(); }
	public JigsawRotationFix() {}
}
