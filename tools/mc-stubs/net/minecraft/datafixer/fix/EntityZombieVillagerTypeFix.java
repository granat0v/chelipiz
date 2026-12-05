package net.minecraft.datafixer.fix;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.math.random.Random;

public class EntityZombieVillagerTypeFix extends ChoiceFix {
	private static int TYPE_COUNT;
	private static int INVALID_TYPE;
	public EntityZombieVillagerTypeFix(Schema schema, boolean changesType) { throw new UnsupportedOperationException(); }
	protected Typed<?> transform(Typed<?> inputTyped) { throw new UnsupportedOperationException(); }
	private Dynamic<?> fixZombieType(Dynamic<?> zombie) { throw new UnsupportedOperationException(); }
	private int clampType(int type) { throw new UnsupportedOperationException(); }
	public EntityZombieVillagerTypeFix() {}
}
