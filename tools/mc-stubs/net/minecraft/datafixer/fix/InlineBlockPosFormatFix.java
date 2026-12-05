package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.FixUtil;
import net.minecraft.datafixer.TypeReferences;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;

public class InlineBlockPosFormatFix extends DataFix {
	public InlineBlockPosFormatFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private OpticFinder<?> getEntityFinder(String entityId) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixPlayerFields(Dynamic<?> player) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixSleeping(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixVexFields(Dynamic<?> vex) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixPhantomFields(Dynamic<?> phantom) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixTurtleFields(Dynamic<?> turtle) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixDecorationFields(Dynamic<?> decoration) { throw new UnsupportedOperationException(); }
	public InlineBlockPosFormatFix() {}
}
