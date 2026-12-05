package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.math.MathHelper;

public class GameRuleRegistryFix extends DataFix {
	private static int FIRE_SPREAD_DISABLED;
	private static int FIRE_SPREAD_NEAR_PLAYER;
	private static int FIRE_SPREAD_UNLIMITED;
	public GameRuleRegistryFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private Dynamic<?> migrateGameRules(Dynamic<?> rules) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> clamp(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> clamp(Dynamic<?> dynamic, int min) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> clamp(Dynamic<?> dynamic, int min, int max) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> isTrue(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> isFalse(Dynamic<?> dynamic) { throw new UnsupportedOperationException(); }
	public GameRuleRegistryFix() {}
}
