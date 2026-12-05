package net.minecraft.datafixer.fix;

import com.mojang.datafixers.*;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.Type;
import com.mojang.datafixers.types.templates.List.ListType;
import com.mojang.serialization.Dynamic;
import net.minecraft.datafixer.TypeReferences;
import net.minecraft.util.math.MathHelper;
import java.util.Optional;

public class VillagerExperienceRebuildFix extends DataFix {
	private static int TRADES_PER_LEVEL;
	private static int[] LEVEL_TO_EXPERIENCE;
	public static int levelToExperience(int level) { throw new UnsupportedOperationException(); }
	public VillagerExperienceRebuildFix(Schema schema, boolean bl) { throw new UnsupportedOperationException(); }
	public TypeRewriteRule makeRule() { throw new UnsupportedOperationException(); }
	private static Typed<?> fixLevel(Typed<?> villagerTyped, int level) { throw new UnsupportedOperationException(); }
	private static Typed<?> fixExperience(Typed<?> villagerTyped, int level) { throw new UnsupportedOperationException(); }
	public VillagerExperienceRebuildFix() {}
}
