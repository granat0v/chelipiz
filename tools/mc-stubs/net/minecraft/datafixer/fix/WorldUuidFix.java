package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.OpticFinder;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import org.slf4j.Logger;

public class WorldUuidFix extends AbstractUuidFix {
	private static Logger LOGGER;
	public WorldUuidFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixWanderingTraderId(Dynamic<?> levelDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixDragonUuid(Dynamic<?> levelDynamic) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixCustomBossEvents(Dynamic<?> levelDynamic) { throw new UnsupportedOperationException(); }
	public WorldUuidFix() {}
}
