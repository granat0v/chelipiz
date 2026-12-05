package net.minecraft.datafixer.fix;

import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;

public class BlockEntityUuidFix extends AbstractUuidFix {
	public BlockEntityUuidFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> updateSkull(Dynamic<?> skullDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> updateConduit(Dynamic<?> conduitDynamic) { throw new UnsupportedOperationException(); }
	public BlockEntityUuidFix() {}
}
