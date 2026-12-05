package net.minecraft.datafixer.fix;

import com.google.common.collect.Sets;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import org.slf4j.Logger;
import java.util.Optional;
import java.util.Set;

public class EntityUuidFix extends AbstractUuidFix {
	private static Logger LOGGER;
	private static Set<String> RIDEABLE_TAMEABLES;
	private static Set<String> TAMEABLE_PETS;
	private static Set<String> BREEDABLES;
	private static Set<String> LEASHABLES;
	private static Set<String> OTHER_LIVINGS;
	private static Set<String> PROJECTILES;
	public EntityUuidFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	public static Dynamic<?> updateSelfUuid(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	public static Dynamic<?> updateLiving(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateTameable(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateBreedable(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateLeashable(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateProjectile(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateZombifiedPiglin(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateFox(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateItemEntity(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateShulkerBullet(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateAreaEffectCloud(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateZombieVillager(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateEvokerFangs(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	private static Dynamic<?> updateAngryAtMemory(Dynamic<?> entity) { throw new UnsupportedOperationException(); }
	public EntityUuidFix() {}
}
