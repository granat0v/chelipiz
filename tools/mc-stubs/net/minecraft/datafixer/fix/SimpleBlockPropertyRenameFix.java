package net.minecraft.datafixer.fix;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.function.UnaryOperator;

public class SimpleBlockPropertyRenameFix extends BlockPropertyRenameFix {
	private String targetId;
	private String oldPropertyName;
	private String newPropertyName;
	private UnaryOperator<String> valueConverter;
	public SimpleBlockPropertyRenameFix(Schema outputSchema, String name, String targetId, String oldPropertyName, String newPropertyName, UnaryOperator<String> valueConverter) { throw new UnsupportedOperationException(); }
	protected boolean shouldFix(String id) { throw new UnsupportedOperationException(); }
	protected <T>Dynamic<T> fix(String id, Dynamic<T> properties) { throw new UnsupportedOperationException(); }
	public SimpleBlockPropertyRenameFix() {}
}
