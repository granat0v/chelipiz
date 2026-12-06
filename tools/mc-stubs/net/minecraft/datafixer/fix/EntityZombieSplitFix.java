package net.minecraft.datafixer.fix;

import com.google.common.base.Suppliers;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.Util;
import java.util.function.Supplier;

public class EntityZombieSplitFix extends EntityTransformFix {
	private static int ZOMBIE_VILLAGER_TYPE_MIN;
	private static int ZOMBIE_VILLAGER_TYPE_MAX;
	private static int HUSK_TYPE;
	private Supplier<Type<?>> zombieVillagerType;
	public EntityZombieSplitFix(Schema outputSchema) { throw new UnsupportedOperationException(); }
	protected Pair<String, Typed<?>> transform(String choice, Typed<?> entityTyped) { throw new UnsupportedOperationException(); }
	private Typed<?> setZombieVillagerProfession(Typed<?> entityTyped, int profession) { throw new UnsupportedOperationException(); }
	public EntityZombieSplitFix() {}
}
